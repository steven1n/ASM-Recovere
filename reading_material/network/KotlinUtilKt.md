# 精读材料: KotlinUtilKt
> 源文件: asm/network/KotlinUtilKt.kt  总行数: 154

## 算法密集方法（2个，建议逐行精读）

### `public fun PacketHandlerASM.sendPacketPlayersLoadingTheBlock(message: IMessage, block: TileEntity) {`  (行 109-138, 30行)
```kotlin
public fun PacketHandlerASM.sendPacketPlayersLoadingTheBlock(message: IMessage, block: TileEntity) {
   var var10000: World = block.func_145831_w()
   if (var10000 !is WorldServer) {
      var10000 = null
   }

   var world: WorldServer = var10000 as WorldServer
   if (var10000 as WorldServer == null
      && block.func_145831_w() is ActsWorld
      && !block.func_145831_w().field_72995_K) {
      var10000 = block.func_145831_w()
      if (var10000 == null) {
         throw TypeCastException("null cannot be cast to non-null type com.gitlab.minecraft_defense_force.asm.acts.ActsWorld")
      }

      var10000 = var10000 as ActsWorld.getTileACTS().func_145831_w()
      if (var10000 !is WorldServer) {
         var10000 = null
      }

      world = var10000 as WorldServer
   }

   if (world == null) {
      Logger.error(StringBuilder().append("sendPacketPlayersLoadingTheBlock called for client world with ").append(message).append(" for ").append(KotlinUtil.getVec(block)).toString())
   } else {
      val var10002: PlayerManager = world.func_73040_p()
      KotlinUtilKt.sendPacketPlayers(`$this$sendPacketPlayersLoadingTheBlock`, message, HooksKt.getLoadingPlayersAt(var10002, block.field_145851_c / 16, block.field_145849_e / 16))
   }
}
```

### `public fun PacketHandlerASM.sendPacketPlayersLoadingThePos(message: IMessage, worldObj: World, posX: Double, posZ: Double) {`  (行 140-153, 14行)
```kotlin
public fun PacketHandlerASM.sendPacketPlayersLoadingThePos(message: IMessage, worldObj: World, posX: Double, posZ: Double) {
   var var10000: World = worldObj
   if (worldObj !is WorldServer) {
      var10000 = null
   }

   val var20: WorldServer = var10000 as WorldServer
   if (var10000 as WorldServer != null) {
      val var10002: PlayerManager = var20.func_73040_p()
      KotlinUtilKt.sendPacketPlayers(`$this$sendPacketPlayersLoadingThePos`, message, HooksKt.getLoadingPlayersAt(var10002, (int)Math.floor(posX) / 16, (int)Math.floor(posZ) / 16))
   } else {
      Logger.error(StringBuilder().append("sendPacketPlayersLoadingTheBlock called for client world with ").append(message).append(" for (").append(posX).append(", ").append(posZ).append(')').toString())
   }
}
```

## 简单方法（12个，getter/setter/短方法，折叠）
- `public fun OutputStream.gzip(size: Int = 512, syncFlush: Boolean = false): GZIPOutputStream {` (行29)
- `public fun InputStream.gunzip(size: Int = 512): GZIPInputStream {` (行33)
- `public fun OutputStream.forData(): DataOutputStream {` (行37)
- `public fun InputStream.toData(): DataInputStream {` (行41)
- `public inline fun <T> DataInput.readList(block: (DataInput) -> T): List<T> {` (行45)
- `public inline fun <T> DataOutput.writeList(list: List<T>, block: (DataOutput, T) -> Unit) {` (行58)
- `public inline fun <T, C : MutableCollection<T>> DataInput.readCollectionTo(collection: C, block: (DataInput) -> T): C {` (行68)
- `public inline fun <T> DataOutput.writeCollection(list: Collection<T>, block: (DataOutput, T) -> Unit) {` (行79)
- `public inline fun ByteBuf.readUTF8String(): String {` (行88)
- `public inline fun ByteBuf.writeUTF8String(string: String) {` (行93)
- `public fun ByteBuf.outputStream(): OutputStream {` (行97)
- `public fun PacketHandlerASM.sendPacketPlayers(message: IMessage, players: Iterable<EntityPlayerMP>) {` (行101)
