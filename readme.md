# Aegis System Mod 1.5.7a Source Recovery

> Reverse Engineering Project
>
> Target: ASM-[1.7.10]-1.5.7a-single-obfuscated.jar

---

# Project Goal

本项目目标不是简单反编译，而是尽可能恢复作者原始的 Forge 1.7.10 Kotlin 工程。

最终目标：

- 恢复完整工程结构
- 恢复源码可读性
- 去除 CallSite_ASM 混淆
- 恢复 Kotlin Data Class / Object / Companion
- 恢复模块初始化关系
- 最终重新编译运行

---

# Current Status

Version

```
ASM 1.5.7a
Minecraft Forge 1.7.10
```

Current Progress

- [x] 提取 JAR
- [x] 获得全部 Class
- [x] 批量反编译
- [ ] 建立 Forge Workspace
- [ ] 去除 CallSite_ASM
- [ ] 恢复 Kotlin 特性
- [ ] 修复全部编译错误
- [ ] 成功重新编译

---

# Statistics

Classes

```
4015
```

Assets

```
assets/
    aegissystemmod/
```

---

# Project Architecture

```
Aegis System Mod
│
├── Main
│
├── Block
│   ├── Cable
│   ├── Seat
│   └── HitBox
│
├── GUI
│   ├── NewGui
│   ├── RadarGui
│   └── ToastAlert
│
├── Network
│   ├── Radar
│   ├── Missile
│   ├── TileSync
│   ├── Link11
│   ├── GunLi
│   ├── Li
│   └── Other
│
├── Cable System
│   ├── MasterPort
│   ├── SlavePort
│   ├── InfinitySlavePorts
│   └── Serializer
│
├── Radar
│   ├── SPY-1D V5
│   ├── SPY-1D V6
│   ├── OPS20
│   ├── OPS24B
│   ├── OPS28
│   ├── SPS49
│   └── LSD
│
├── Radar Entity
│
├── Datalink
│
├── Missile
│
├── Weapon
│   ├── MK41
│   ├── MK158
│   ├── MK159
│   ├── MK141
│   ├── MK137
│   ├── MK45
│   ├── OTO127
│   └── CIWS Block1B
│
├── MachineI
├── MachineO
│
├── ModelLoader
├── Vector
├── Matrix
├── Particle
├── Observer
├── Recipe
└── CoreMod
```

---

# Reverse Engineering Progress

## Phase 1

- [ ] Main Mod
- [ ] Initialization Flow
- [ ] Registration System

## Phase 2

- [ ] Vector
- [ ] Matrix
- [ ] ModelLoader

## Phase 3

- [ ] Network
- [ ] Cable

## Phase 4

- [ ] Radar
- [ ] RadarEntity

## Phase 5

- [ ] Weapon
- [ ] Missile

## Phase 6

- [ ] GUI
- [ ] Renderer

## Phase 7

- [ ] Compile Successfully

---

# Known Technologies

- Minecraft Forge 1.7.10
- Kotlin 1.1.x
- Java 8
- ASM CoreMod
- Custom Network System
- Custom Cable System
- Custom Model Loader
- Lazy Delegates
- Invokedynamic / CallSite

---

# Current Findings

## Kotlin

目前确认大量类由 Kotlin 编写，包括：

- data class
- object
- Companion
- Lazy
- Extension Functions

---

## Obfuscation

存在自定义 InvokeDynamic 混淆：

```
CallSite_ASM
```

后续需要恢复为普通 Java/Kotlin 调用。

---

# TODO

下一步：

1. 找到 @Mod 主入口
2. 绘制初始化流程
3. 分析所有 register()
4. 建立调用关系图
5. 开始恢复源码