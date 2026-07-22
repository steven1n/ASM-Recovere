# 精读材料: ASMFMLLoadingPlugin
> 源文件: asm/coreMod/ASMFMLLoadingPlugin.kt  总行数: 47

## 类声明
```
public class ASMFMLLoadingPlugin : IFMLLoadingPlugin {
@JvmStatic
private boolean isSrgName;
@JvmStatic
public ASMFMLLoadingPlugin.Companion Companion = ASMFMLLoadingPlugin.Companion(null);

```

## 算法密集方法（0个，建议逐行精读）

## 简单方法（6个，getter/setter/短方法，折叠）
- `public ASMFMLLoadingPlugin.Companion Companion = ASMFMLLoadingPlugin.Companion(null);` (行14)
- `public open fun getASMTransformerClass(): Array<String> {` (行20)
- `public open fun getSetupClass(): String? {` (行24)
- `public open fun injectData(data: MutableMap<String, Any>) {` (行28)
- `public open fun getAccessTransformerClass(): String? {` (行37)
- `public fun getSrgOrMcpName(mcp: String, srg: String): String {` (行42)
