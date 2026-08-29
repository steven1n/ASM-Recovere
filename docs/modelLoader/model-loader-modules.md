# modelLoader 模块 — 渲染机制与数据结构精读（第一批：5个类）

> 精读来源：Vertex, TextureCoordinate, Face, GroupObject, ModelCustom。
> CustomModelLoader/MqoModelLoader/三个ParallelLoad基类此前已精读（见02_anchor-reading-list
> 阶段的骨架分析），本次补齐渲染实现和数据结构部分。

---

## 1.【重要修正】GroupObject.render() — 已使用OpenGL Display List缓存，非immediate mode

```kotlin
class GroupObject {
    glId: Int by lazy { ... }        // 懒加载编译好的display list(默认光照)
    glIds: MutableMap<Int, Int>       // 按"光照等级"缓存不同的display list！

    fun render(light: Int):
        if glIds==null: renderInternal(light)   // 简单情况直接立即渲染
        else:
            id = glIds[light]
            if id==null:
                if glIds.size()==5:   // 缓存上限5个光照变体
                    删除所有已缓存display list，本帧退化立即渲染; return
                id = glGenLists(1); glNewList(id, GL_COMPILE); renderInternal(light); glEndList()
                glIds[light] = id
            glCallList(id)   // 复用已编译好的display list！
}
```

**修正此前对"mqo模型渲染性能"的担忧**——原作者已经用OpenGL Display List优化了
模型渲染，不是每帧重新提交顶点。因Minecraft方块光照等级会变化(0-15)，一个
物体编译好的display list在光照变化时需要重新烘焙，原作者用**"按光照等级
缓存最多5个display list变体"**方案平衡"复用编译好的渲染列表"与"光照变化需要
不同顶点颜色"这对矛盾需求——常见光照变化不大时大部分能复用；真遇到超过5种
不同光照同时出现（边界情况），清空缓存退化为当帧立即渲染。

**此前的性能担忧("每帧重新提交几千顶点给GPU")主要适用于`GLTool.drawCircle`
这类简单GUI绘制，不适用于真正的3D模型(SPY-1D/雷达/武器)渲染路径——那些确实
用了Display List优化。这是需要更正的认知，以防误导重写决策。**

## 2. Face.addFaceForRender — 纹理接缝防护技巧

```kotlin
// 把每个顶点UV坐标朝"面的平均UV中心"轻微收缩(textureOffset像素)
if (顶点UV.u > 平均U): 该顶点U方向收缩(负向偏移)
if (顶点UV.v > 平均V): 该顶点V方向收缩(负向偏移)
```
经典的**"纹理接缝/渗色防护"**技巧——纹理图集边界处UV精确贴边可能因像素采样
出现相邻贴图"渗色"瑕疵，UV朝中心轻微收缩能避免这个视觉瑕疵。专业级渲染细节。

已知反编译artifact再次出现（`for(var22 in this.vertices.length..var20)`，
var20=0），同一Vineflower循环resugar缺陷模式，无需单独verification。

## 3. Vertex / TextureCoordinate / ModelCustom — 标准3D模型数据结构

```kotlin
Vertex(x,y,z) { normalize(); add(v) }         // 标准3D顶点，支持归一化和向量加法
TextureCoordinate(u,v,w)                       // 标准UV坐标
ModelCustom { checkMinMax(v); checkMinMaxFinal() }  // 计算整个模型包围盒(min/max/size)
```
标准3D模型数据结构和包围盒计算工具，无特殊架构信息，用于模型居中/缩放/
碰撞箱计算等场景。

## 4. 待续
- MetasequoiaObject(mqo格式解析器本体，42KB，最大文件)

---

# MetasequoiaObject 精读 — mqo文本解析器本体（modelLoader模块100%完成）

## 5.【确认】MetasequoiaObject确实是真正的mqo文本解析器（非OBJ）

```kotlin
fun isValidGroupObjectLine(line): Boolean =
    分词后 tokens[0]=="Object" && tokens[1]以双引号开头   // mqo语法: Object "名字" {

fun isValidVertexLine(line): Boolean =
    分词后 tokens[0]=="vertex"    // mqo语法: vertex N { ... }
```

**核对token确认这确实在解析mqo文本格式**（`Object "名字"`、`vertex`都是
Metasequoia mqo格式的专属语法标记）——内部方法命名较随意
(`loadObjModel`/`parseFace`/`parseGroupObject`容易让人误以为解析Wavefront
OBJ格式，但实际检查的token是mqo专属语法，类名与实际功能一致，只是方法命名
是历史遗留/通用命名习惯)。

**核心方法**：
- `parseGroupObject`/`parseFace` — 从mqo文本行解析出GroupObject/Face对象
- `calcVerticesNormal`/`getVerticesNormalFromFace` — 计算顶点法线（光照渲染
  表面法线插值，`shading`/`facet`参数支持"平滑着色"和"面切角度阈值"等真实
  3D建模概念）
- `renderOnly`/`renderAllExcept`/`renderAllLine` — 按名字选择性渲染部分模型
  组件（常用于"损毁状态显示不同部件"或UI分部件展示）

## 6.【确认】mqo性能优化建议依然成立（渲染层已优化，解析层仍是文本解析）

**此前讨论的"mqo应该做预烘焙优化"建议依然成立**——这确实是运行时文本解析器，
解析mqo需要正则分词、逐token字符串匹配，这个开销在重写时值得用"构建时转换成
二进制格式"的方案消除。**唯一需要修正的是渲染层面**（GroupObject已用Display
List缓存，不需要额外优化），**解析层面（MetasequoiaObject的文本解析开销）
的优化建议保持不变**。

## 7. modelLoader 模块精读 100% 完成总结

**全部11个类精读完毕**（含此前骨架分析的CustomModelLoader/MqoModelLoader/
三个ParallelLoad基类 + 本次的Vertex/TextureCoordinate/Face/GroupObject/
ModelCustom/MetasequoiaObject）。

**核心贡献**：
1. **重要修正**：GroupObject渲染已用OpenGL Display List缓存（按光照等级
   缓存最多5个变体），纠正了此前"每帧重提交顶点"的性能担忧——该担忧只适用
   于GUI简单绘制(GLTool.drawCircle)，不适用于真正的模型渲染路径
2. **确认**：MetasequoiaObject确实解析真正的mqo文本语法，mqo解析层面的
   预烘焙优化建议依然有效，不受渲染层修正的影响
3. Face.addFaceForRender的纹理接缝防护技巧（UV朝中心收缩）
4. 标准的3D模型数据结构(Vertex/TextureCoordinate)和包围盒计算(ModelCustom)

**重写时的性能优化建议汇总**：
- 保留GroupObject式的Display List缓存机制（已验证有效，无需改进）
- mqo解析层可考虑构建时预转换为二进制格式，消除运行时文本解析开销
  （canister类重复率高的模型是最佳优化对象，此前weapon.vls精读已确认）