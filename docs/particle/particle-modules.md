# particle 模块 — 完整精读（12/12文件）

> 精读来源：CustomEntityAuraFX, CustomParticle, CustomParticleBase,
> CustomParticleDarkSmoke, CustomParticleFire, CustomParticleFlueGas,
> CustomParticleMissileFire, CustomParticleSmoke, CustomParticleSplashWater,
> CustomParticleWhiteExplode, FireParticleIIconManager, ParticleType。
> 这是weapon/missile.entity模块多次调用spawnParticle但从未读过实现的模块。

---

## 1.【核心机制】CustomParticle.spawnParticle — 统一粒子工厂+三层过滤

```kotlin
object CustomParticle {
    fun spawnParticle(world, type, x,y,z, vx,vy,vz, PY):
        if (world是ActsWorld): 直接跳过！

        细节等级 = 游戏"粒子效果"图形设置(All/Decreased/Minimal)
        if (Decreased && 随机数%3==0): 降级处理

        距玩家²<=150² && 细节等级未设最低 && type非空:
            按type分发到9种具体粒子实体类

        (整个流程try-catch，出错生成详细CrashReport崩溃报告)
}
```

**相当完善的粒子生成"总闸"，三层过滤**：
1. **ACTS训练世界直接跳过所有粒子**——符合ActsWorld"轻量级仿真"定位，训练
   场景不浪费资源渲染视觉特效
2. **响应玩家"粒子效果"图形设置**——Decreased档位随机跳过约1/3粒子生成，
   尊重玩家性能偏好的标准Minecraft做法
3. **150格视距剔除**——只有离渲染视角150格以内才真正生成，远处爆炸/尾焰
   不白白消耗资源

**崩溃报告集成**：出错时生成含粒子类型/坐标的CrashReport，即使粒子系统出问题
也留下足够诊断信息，而非缺乏上下文的整体崩溃。

## 2. 9种具体粒子类型 — 各自独立的物理运动规律

```
CustomParticleFire         — 火焰(向上加速衰减，颜色随机偏橙红)
CustomParticleFlueGas      — 烟气(呼应weapon.vls的"排烟口")
CustomParticleMissileFire  — 导弹尾焰(专属三阶段图标切换)
CustomParticleSmoke        — 普通烟雾
CustomParticleDarkSmoke    — 黑烟(更暗着色，可能用于损毁/故障效果)
CustomParticleSplashWater  — 水花(呼应TileNavalGun的"冷却水粒子")
CustomParticleWhiteExplode — 白色爆炸(两个变体，构造函数末尾Boolean参数区分)
CustomEntityAuraFX         — "光环"特效(推测用于电力/激活状态环绕光效)
```

**CustomParticleMissileFire的三阶段图标切换**：
```kotlin
if (存活时间*3 < 总寿命*2): 图标0
else if (存活时间*4 < 总寿命*3): 图标1
else: 图标2
```
尾焰粒子随时间演变外观（明亮→暗淡三阶段渐变），配合此前EntitySM2看到的
"尾焰强度三阶段"设计（计时120-140强度最大、140-440递减），两者共同构成完整
的视觉时间轴。

`CustomParticleBase`（共享基类，控制scale随生命周期变化）、
`FireParticleIIconManager`（图标管理器，getCustomIcon按索引取图标）、
`ParticleType`（9值枚举本身，纯声明无逻辑）。

## 3. particle 模块精读 100% 完成总结

**全部12个文件精读完毕**。核心贡献：
1. 揭示了粒子系统的三层性能过滤（ACTS跳过/图形设置响应/视距剔除）
2. 确认了各类粒子的独立物理运动规律（火焰/烟雾/水花/尾焰各有不同衰减曲线）
3. 崩溃报告集成，即使粒子出错也有诊断信息
4. 尾焰粒子的多阶段视觉演变与EntitySM2的尾焰强度设计相互印证，构成完整的
   视觉时间轴设计