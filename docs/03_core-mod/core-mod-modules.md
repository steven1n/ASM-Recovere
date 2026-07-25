# CoreMod 模块 — ASM字节码注入深度精读

> 精读来源：coreMod全部8个文件（ASMClassTransformer, ASMFMLLoadingPlugin,
> EntityAttackEventVisitor, HooksKtVisitor, PlayerInstanceHookVisitor,
> PlayerManagerHookVisitor, TextureMapHookVisitor, TypesKt）。
> 之前一直是P0最高优先级但延后的模块，现已完整精读。

---

## 1. 总体架构：Visitor链模式

```kotlin
ASMClassTransformer.transform(name, transformedName, basicClass): ByteArray {
    var6 = EntityAttackEventVisitor(cw)             // 总是应用（内部按方法签名判断是否生效）
    if transformedName == "PlayerManager$PlayerInstance": var6 = PlayerInstanceHookVisitor(var6)
    if transformedName == PlayerManager类名:           var6 = PlayerManagerHookVisitor(var6)
    if transformedName == HooksKt类名:                 var6 = HooksKtVisitor(var6)
    if transformedName == TextureMap类名:              var6 = TextureMapHookVisitor(var6)
    ClassReader(basicClass).accept(var6, 0)            // 执行转换链
}
```
标准ASM Visitor链：每个Visitor包装前一个，`ClassReader.accept`触发整条链依次处理字节码。
这是每个被Forge加载的类都会经过的转换入口（`ASMFMLLoadingPlugin`注册此transformer）。

## 2. 逐个Patch详解

### 2.1 EntityAttackEventVisitor — 全局实体受击事件钩子

**目标方法**：`Entity.attackEntityFrom(DamageSource, float): boolean`（所有实体的
受击判定，几乎每个原版方法都会被扫描但只有签名匹配的才真正patch）。

**注入逻辑**（在方法体最前插入）：
```java
if (EntityAttackEventKt.fireLivingAttackEvent(this, damageSource, damage)) {
    return false;   // 事件被取消，攻击直接判定无效
}
// ...原方法体继续...
```
给**所有实体**的受击判定加了可取消的自定义事件钩子。用途推测：CIWS/近防炮拦截、
电子对抗干扰等需要"取消本次伤害判定"的场景，通过这个钩子实现（对应`hooks`包的
`EntityAttackEventKt`）。

### 2.2 TextureMapHookVisitor — 纹理图集注册事件钩子

**目标方法**：`TextureMap`的图标注册方法（无参、void返回）。

**注入逻辑**（在RETURN指令前插入）：
```java
TextureMapKt.fireRegisterIconsEvent(this);
```
在原版注册完图标后，让mod能补充注册自定义纹理/图标（可能与`FireParticleIIconManager`
相关）。

### 2.3+2.4 PlayerInstanceHookVisitor + PlayerManagerHookVisitor —— 联手实现
"查询正在加载某区块的玩家列表"（**重大发现**）

这两个Visitor**配合工作**，共同给原版打了一个"不存在的公开API"补丁：

```
PlayerManagerHookVisitor：
  给 PlayerManager 新增方法 getLoadingPlayersHookMethodName(x,z): List<EntityPlayerMP>
  实现：调用原版 getOrCreateChunkWatcher(x,z,false) 拿PlayerInstance
        为null返回空List，否则委托给PlayerInstance的同名新方法

PlayerInstanceHookVisitor：
  给 PlayerInstance 新增同名方法，返回其私有字段 playersWatchingChunk
  同时hook了 addPlayer(EntityPlayerMP)：
    在原方法体最前插入 PlayerLoadChunkEventKt.playerInstanceAddPlayer(chunkLocation, player)
    （触发mod自己的"玩家加载区块"事件）
```

**这就是CD的`updateEntity`第一步`sendToLoadingPlayers`的底层实现基础！** 原版
`PlayerManager`/`PlayerInstance`私有维护"谁在观察哪个区块"，**没有公开查询API**。
原作者用ASM直接给这两个类**新增公开方法**，把私有字段`playersWatchingChunk`
包装暴露，使mod能精确知道"该给哪些玩家发送这个方块的更新包"而非广播全服——
**这是专门为网络性能优化设计的底层黑科技**，避免不必要的带宽浪费。

## 3. 与Access Transformer的配套关系

AT配置（`_at.cfg`）负责把原版类的私有字段/方法访问权限改成public（编译期可直接
引用），ASM Visitor负责在**运行时**注入新方法把这些字段包装成公开API。两者协作
完成"给原版类打补丁"：AT解决"能不能访问"，ASM Visitor解决"怎么用得顺手（新增
封装方法）"。

**待办**：需要完整的`AegisSystemMod_at.cfg`内容逐条核对，确认具体改了哪些
`PlayerManager`/`PlayerInstance`字段的访问权限，与这里的Visitor逻辑交叉验证。

## 4. 技术水准评价

这4个Visitor都是**精确、克制的字节码补丁**——每个只做一件明确的事：
- 不修改原有逻辑，只在方法开头/结尾插入调用
- 每个patch都有配套的Kotlin事件处理函数（`hooks`包），ASM只负责"触发"，
  业务逻辑仍在正常Kotlin代码里实现
- `System.out.println`调试输出（"transformed XXX"）会在每次类加载时打印，
  是原作者调试用的日志，重建/发布时可考虑移除或改为Logger

**完成度**：这个模块看起来是完整且稳定的实现，没有发现占位或未完成的迹象
（与enums模块几个占位导弹型号形成对比）。coreMod属于"基础设施代码"，
原作者显然优先把它做扎实了。

## 5. 待办
- [ ] 对照完整的`AegisSystemMod_at.cfg`逐条核对
- [ ] 确认`hooks`包里`EntityAttackEventKt.fireLivingAttackEvent`、
  `TextureMapKt.fireRegisterIconsEvent`、`PlayerLoadChunkEventKt.playerInstanceAddPlayer`
  的具体实现（这几个是事件的"消费端"，本模块只看到"触发端"）
- [ ] 确认`sendToLoadingPlayers`（CD中使用）是否确实调用了这里新增的
  `getLoadingPlayersHookMethodName`