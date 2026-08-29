# hooks 模块 — CoreMod注入点的消费端（7/7文件，与CoreMod彻底闭环）

> 精读来源：EntityAttackEvent, EntityAttackEventKt, HooksKt, PlayerLoadChunkEvent,
> PlayerLoadChunkEventKt, RegisterIconsEvent, TextureMapKt。
> 这是03_core-mod模块（ASM字节码注入）的"消费端"——注入点触发后具体执行什么逻辑。

---

## 1.【重要发现】fireLivingAttackEvent — WeakHashMap实现的"同帧去重"机制

```kotlin
events: WeakHashMap<Entity, WeakHashMap<DamageSource, MutableSet<Float>>>

fun fireLivingAttackEvent(entity, source, amount): Boolean {
    entitySet = events.getOrPut(entity) { WeakHashMap() }
    sourceSet = entitySet.getOrPut(source) { LinkedHashSet() }
    return !sourceSet.add(amount)
        && MinecraftForge.EVENT_BUS.post(EntityAttackEvent(entity, source, amount))
}
```

**不是简单的"每次受击都触发一次事件"，而是"同一实体+同一伤害来源+同一伤害值
只处理一次"的去重机制。** `Set.add()`元素已存在返回false，配合`!`取反——
**第一次遇到某个精确(entity,source,amount)组合时add返回true取反为false不触发；
第二次遇到完全相同组合时add返回false取反为true才触发并post事件。** 即：这个
函数设计成"当同一次攻击被调用了不止一次时，才认为需要拦截/广播"。

**推测原因**：`attackEntityFrom`这个原版方法在某些情况下可能被同一次攻击调用
多次（Minecraft原版机制存在此类重复调用路径，如无敌帧判断前后）。原作者需要
区分"这是真的第二次独立攻击，还是同一次攻击的重复调用"，用`WeakHashMap`
（不造成内存泄漏，entity/source被GC后自动清理）+`Set`去重解决。**相当精巧、
体现原作者对Minecraft底层机制深入理解的设计**——不是粗暴拦截所有攻击，而是
精确处理"重复调用"这个边缘情况。

## 2.【线索闭环】HooksKt.getLoadingPlayersAt — CoreMod注入方法的实际实现

```kotlin
private fun PlayerManager._getLoadingPlayersAt(chunkX, chunkZ): List<EntityPlayerMP>?
public fun PlayerManager.getLoadingPlayersAt(chunkX, chunkZ): List<EntityPlayerMP>
```
这是`coreMod`(`PlayerManagerHookVisitor`)注入进原版`PlayerManager`类的方法的
**Kotlin扩展函数实现**——底层调用私有的`_getLoadingPlayersAt`(对应ASM注入的
桥接方法)，对外暴露非空的公开版本(内部对null做空列表兜底)。**这条线现在从
"字节码怎么注入"到"注入方法具体调用什么Kotlin逻辑"完全闭环。**

## 3. RegisterIconsEvent / TextureMapKt.fireRegisterIconsEvent — 简单的纹理钩子

```kotlin
class RegisterIconsEvent(textureType, register: IIconRegister) : Event {
    fun registerIcon(textureName) = register.func_94245_a(textureName)  // 委托原版注册器
}
fun fireRegisterIconsEvent(register: TextureMap) { EVENT_BUS.post(RegisterIconsEvent(...)) }
```
比fireLivingAttackEvent简单得多——标准Forge事件广播模式，纹理图集注册完成后
触发，让mod自己的图标注册逻辑挂入。纹理注册本身不太可能重复调用，无需去重
防护。

## 4. PlayerLoadChunkEvent / playerInstanceAddPlayer — 简单的事件广播

```kotlin
class PlayerLoadChunkEvent(playerMP, chunk) : PlayerEvent
fun playerInstanceAddPlayer(chunk, player) { EVENT_BUS.post(PlayerLoadChunkEvent(player, chunk)) }
```
同样标准事件广播，coreMod的PlayerInstanceHookVisitor注入到addPlayer方法的
钩子，将"玩家开始观察某区块"广播成Forge事件，无特殊逻辑。

## 5. hooks 模块精读 100% 完成总结

**全部7个文件精读完毕。核心贡献**：让`03_core-mod`模块的字节码注入从"注入了
什么"补全为"注入后具体执行什么逻辑"，形成完整闭环：

```
CoreMod注入点                    hooks消费端实现
EntityAttackEventVisitor    →   fireLivingAttackEvent(WeakHashMap去重机制)
PlayerManagerHookVisitor    →   HooksKt.getLoadingPlayersAt(桥接实现)
PlayerInstanceHookVisitor   →   playerInstanceAddPlayer(简单事件广播)
TextureMapHookVisitor       →   fireRegisterIconsEvent(简单事件广播)
```

**技术亮点**：`fireLivingAttackEvent`的WeakHashMap去重设计是本模块唯一有
实质复杂度的逻辑，体现了对Minecraft原版事件触发时序的深入理解，其余三处
均为标准Forge事件广播模式。