# 精读材料: DemoEntity
> 源文件: asm/block/DemoEntity.kt  总行数: 192

## 类声明
```
public class DemoEntity : Entity, IChunkLoadHandler {
private final var chunkTicket: Ticket?
private final var loadChunkX: Int
private final var loadChunkZ: Int

```

## 算法密集方法（3个，建议逐行精读）

### `fun func_70071_h_() {`  (行 31-58, 28行)
```kotlin
   fun func_70071_h_() {
      this.field_70159_w = -5.0
      this.field_70179_y = -2.0
      this.func_70091_d(this.field_70159_w, 0.0, this.field_70179_y)
      super.func_70071_h_()
      if (this.field_70165_t < 0 || this.field_70161_v < 0) {
         this.func_70107_b(10000.0, 1000.0, 10000.0)
      }

      val nX: Int = MathHelper.func_76128_c(this.field_70165_t)
      val nZ: Int = MathHelper.func_76128_c(this.field_70161_v)
      val newX: Int = nX shr 4
      val newZ: Int = nZ shr 4
      if (this.loadChunkX != newX || this.loadChunkZ != nZ shr 4) {
         if (!this.field_70170_p.func_72873_a(nX, 0, nZ, 0)) {
            val var10000: World = this.field_70170_p
            var10000.func_72863_F().func_73158_c(newX, newZ)
         }

         if (this.chunkTicket != null) {
            ForgeChunkManager.unforceChunk(this.chunkTicket, ChunkCoordIntPair(this.loadChunkX, this.loadChunkZ))
            ForgeChunkManager.forceChunk(this.chunkTicket, ChunkCoordIntPair(newX, newZ))
         }

         this.loadChunkX = newX
         this.loadChunkZ = newZ
      }
   }
```

### `public override fun chunkLoaderInit(ticket: Ticket?) {`  (行 86-108, 23行)
```kotlin
   public override fun chunkLoaderInit(ticket: Ticket?) {
      if (!this.field_70170_p.field_72995_K && ticket != null) {
         if (this.chunkTicket == null) {
            this.chunkTicket = ticket
            if (this.chunkTicket == null) {
               Intrinsics.throwNpe()
            }

            this.chunkTicket.bindEntity(this)
            if (this.chunkTicket == null) {
               Intrinsics.throwNpe()
            }

            this.chunkTicket.getModData()
         }

         ForgeChunkManager.forceChunk(this.chunkTicket, ChunkCoordIntPair(this.loadChunkX, this.loadChunkZ))
         if (!this.field_70170_p.func_72873_a(this.loadChunkX, 0, this.loadChunkZ, 0)) {
            val var10000: World = this.field_70170_p
            var10000.func_72863_F().func_73158_c(this.loadChunkX, this.loadChunkZ)
         }
      }
   }
```

### `public fun addDemoEntity(world: World, entity: DemoEntity) {`  (行 142-156, 15行)
```kotlin
      public fun addDemoEntity(world: World, entity: DemoEntity) {
         val actsPos: Vec3I = KotlinUtil.getVec(world as ActsWorld.getTileACTS())
         val `$this$getOrPut$iv`: java.util.Map = DemoEntity.access$getListDemoEntity$cp()
         val `value$iv`: Any = `$this$getOrPut$iv`.get(actsPos)
         val var10000: Any
         if (`value$iv` == null) {
            val var8: Any = LinkedList()
            `$this$getOrPut$iv`.put(actsPos, var8)
            var10000 = var8
         } else {
            var10000 = `value$iv`
         }

         var10000 as LinkedList.add(entity)
      }
```

## 简单方法（13个，getter/setter/短方法，折叠）
- `fun func_70088_a() {` (行28)
- `fun func_70106_y() {` (行60)
- `public fun setDead_WithOutRemoveList() {` (行74)
- `fun func_70067_L(): Boolean {` (行82)
- `fun func_70097_a(p_70097_1_: DamageSource, p_70097_2_: Float): Boolean {` (行110)
- `fun func_70037_a(p_70037_1_: NBTTagCompound) {` (行115)
- `fun func_70014_b(p_70014_1_: NBTTagCompound) {` (行118)
- `public constructor(world: World) : Intrinsics.checkParameterIsNotNull(world, "world") {` (行121)
- `public constructor(world: World, x: Double, y: Double, z: Double) : Intrinsics.checkParameterIsNotNull(world, "world") {` (行126)
- `public fun removeDemoEntity(world: World, entity: DemoEntity) {` (行158)
- `public fun removeAllDemoEntities(actsPos: Vec3I) {` (行169)
- `public fun getDemoEntityCount(actsPos: Vec3I): Int {` (行182)
- `public fun resetList() {` (行187)
