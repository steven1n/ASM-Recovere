# exception 模块 — 完整精读（1/1文件，全项目体量最小的模块）

> 精读来源：PowerCantChangeException。

---

## 1. 全部内容

```kotlin
public class PowerCantChangeException(reason: String?) : Exception(reason)
```

**这确认了全项目唯一的自定义异常类**——就是我们在toolStruct（IPowerControlledByUser
接口相关）和weapon.TileNavalGun（连接火控雷达前置检查）精读时反复见到的
`PowerCantChangeException`。一个极简的标准异常子类，只携带一句原因文本，
无任何额外字段或逻辑。

**用途回顾**：在`TileNavalGun.power`的setter里，若尝试通电但未连接火控雷达
（`isConnectedGunFCS()`为false），会抛出此异常并附带具体原因（如
"请连接FCS2!"）；在`network.tileSync/PowerMessage`的容错处理里，此异常被
捕获后转化为`PowerCantChangeMessage`网络反馈给发起请求的玩家。

## 2. exception 模块精读 100% 完成总结

**全部1个文件、4行代码精读完毕**。这再次印证了整个mod"只做真正需要的最小
集合"的开发取舍——和`recipe`模块（全项目仅一种合成配方——电缆）是同一种
克制的工程风格。原作者没有为不同的"电源无法切换"场景设计一整套异常层级，
就用一个通用异常类+具体的原因文本区分不同情况，简单实用。