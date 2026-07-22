# Aegis System Mod 1.5.7a Source Recovery

> Reverse Engineering Project
>
> Target: ASM-[1.7.10]-1.5.7a-single-obfuscated.jar

---

# Project Goal

本项目目标不是简单反编译，而是尽可能恢复作者原始的 Forge 1.7.10 Kotlin 工程。
# Aegis System Mod Reverse Engineering

> Reverse engineering and full source reconstruction of Aegis System Mod 1.5.7a (Minecraft Forge 1.7.10)

---

# Goal

本项目目标：

> **恢复作者原始工程结构，并最终重新编译整个 Mod。**

最终目标包括：

- 100% Source Recovery
- Restore Kotlin Source Style
- Remove InvokeDynamic Obfuscation
- Build Successfully
- Produce Readable Source Code

---

# Current Progress

## Stage 1 - Extract

- [x] Extract JAR
- [x] Obtain all .class files
- [x] Batch decompile
- [x] Build reverse engineering project

---

## Stage 2 - Analysis

- [x] Find @Mod Entry
- [x] Analyze project directory
- [ ] Draw initialization flow
- [ ] Analyze registration system

---

## Stage 3 - Recovery

- [ ] Remove CallSite_ASM
- [ ] Restore Kotlin syntax
- [ ] Fix compiler errors
- [ ] Successful build

---

# Statistics

Classes

```
4015
```

Assets

```
assets/
└── aegissystemmod/
    ├── models/
    ├── textures/
    ├── sounds/
    ├── lang/
    └── logo.png
```

---

# Mod Information

```
Mod Name
Aegis System Mod

Version
1.5.7a

Minecraft
1.7.10

Forge
1.7.10

Language
Java + Kotlin

Java
Java 8

Kotlin
1.1.x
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
│
├── Radar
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
├── Observer
├── Particle
├── Recipe
└── CoreMod
```

---

# Initialization Flow

```
Minecraft
    │
    ▼
Forge Loader
    │
    ▼
ModAegisSystem
    │
    ├── preInit()
    │
    ├── init()
    │
    ├── serverLoad()
    │
    ├── worldLoad()
    │
    ├── worldUnload()
    │
    └── missingMappings()
```

---

## preInit()

目前已发现：

```
preInit()

│
├── Config
├── Logger
├── PacketHandlerASM.init()
├── ASMDebug.init()

├── Proxy.preInit()

├── Client
│      ├── CustomModelLoader.init()
│      ├── FireParticleIIconManager
│      └── Renderer Registration
│
├── ForgeChunkManager
│
└── EventBus Register
```

---

## init()

```
init()

│
├── Proxy.init()
├── Recipes
├── GUI
├── Entity Register
├── Block Register
└── Network Register
```

---

# Reverse Engineering Roadmap

## Phase 1

- [x] Main Entry
- [ ] Initialization Flow
- [ ] Registration System

---

## Phase 2

基础数学库

- [ ] Vector
- [ ] Matrix

---

## Phase 3

基础系统

- [ ] ModelLoader
- [ ] Observer
- [ ] Cable

---

## Phase 4

通信系统

- [ ] PacketHandlerASM
- [ ] Network
- [ ] DataLink
- [ ] Link11

---

## Phase 5

雷达系统

- [ ] Radar
- [ ] Radar Entity
- [ ] SPY-1D
- [ ] OPS28
- [ ] SPS49

---

## Phase 6

武器系统

- [ ] Missile
- [ ] MK41
- [ ] SM-2
- [ ] SM-3
- [ ] CIWS
- [ ] OTO127

---

## Phase 7

客户端

- [ ] GUI
- [ ] Renderer
- [ ] Particle
- [ ] Sound

---

## Phase 8

Recovery

- [ ] Remove InvokeDynamic
- [ ] Restore Kotlin
- [ ] Compile Successfully

---

# Technologies

- Minecraft Forge 1.7.10
- Java 8
- Kotlin 1.1
- ASM CoreMod
- InvokeDynamic
- Kotlin Lazy Delegate
- Custom Renderer
- Custom Model Loader
- Custom Packet System
- Custom Cable System

---

# Current Findings

## Kotlin

确认使用 Kotlin 编写。

目前发现：

- object
- data class
- Companion
- Lazy
- Extension Function
- Operator Overload

---

## InvokeDynamic

整个工程存在自定义 InvokeDynamic 混淆。

```
CallSite_ASM
```

需要恢复：

```
CallSite_ASM

↓

普通 Java 方法调用
```

---

# Analysis Order

为了恢复整个工程，采用以下分析顺序：

```
Main
    ↓
Initialization
    ↓
PacketHandlerASM
    ↓
Proxy
    ↓
ModelLoader
    ↓
Network
    ↓
Cable
    ↓
Radar
    ↓
Weapon
    ↓
GUI
    ↓
Renderer
```

---

# Final Goal

```
ASM.jar

        ↓

全部反编译

        ↓

恢复 Kotlin

        ↓

恢复工程结构

        ↓

成功编译

        ↓

得到作者原始源码
```