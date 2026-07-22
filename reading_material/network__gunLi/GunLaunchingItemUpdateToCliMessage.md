# 精读材料: GunLaunchingItemUpdateToCliMessage
> 源文件: asm/network/gunLi/GunLaunchingItemUpdateToCliMessage.kt  总行数: 279

## 类声明
```
public final class GunLaunchingItemUpdateToCliMessage
```

## 算法密集方法（3个，建议逐行精读）

### `public void write(@NotNull ByteBuf buf) {`  (行 84-126, 43行)
```kotlin
    public void write(@NotNull ByteBuf buf) {
        /* removed Intrinsics.checkParameterIsNotNull */;
        Closeable closeable = (Closeable)((Object)KotlinUtilKt.forData(((OutputStream)((Object)KotlinUtilKt.gzip$default(((Object)KotlinUtilKt.outputStream(buf)), 0, false, 3, null)))));
        boolean bl = false;
        Throwable throwable = null;
        try {
            void $this$writeList$iv;
            DataOutputStream it = (DataOutputStream)closeable;
            boolean bl2 = false;
            DataOutput dataOutput = it;
            List<GunLaunchingItem> list = this.liList;
            if (list == null) {
                /* removed Intrinsics.throwUninitializedPropertyAccessException */;
            }
            List<GunLaunchingItem> list$iv = list;
            boolean $i$f$writeList = false;
            void $this$writeCollection$iv$iv = $this$writeList$iv;
            boolean $i$f$writeCollection = false;
            $this$writeCollection$iv$iv.writeInt(list$iv.size());
            CallSite callSite = list$iv.iterator();
            while (((Object)callSite).hasNext() != false) {
                void li;
                CallSite element$iv$iv = ((Object)callSite).next();
                GunLaunchingItem gunLaunchingItem = (GunLaunchingItem)((Object)element$iv$iv);
                void $this$writeList = $this$writeCollection$iv$iv;
                boolean bl3 = false;
                li.writeData($this$writeList);
            }
            MissileLaunchSyncAuto missileLaunchSyncAuto = this.mode;
            if (missileLaunchSyncAuto == null) {
                /* removed Intrinsics.throwUninitializedPropertyAccessException */;
            }
            it.writeInt(missileLaunchSyncAuto.getMemberID());
            Unit unit = Unit.INSTANCE;
        }
        catch (Throwable throwable2) {
            throwable = throwable2;
            throw throwable2;
        }
        finally {
            CloseableKt.closeFinally(closeable, throwable);
        }
    }
```

### `public void read(@NotNull ByteBuf buf) {`  (行 133-180, 48行)
```kotlin
    public void read(@NotNull ByteBuf buf) {
        /* removed Intrinsics.checkParameterIsNotNull */;
        CallSite callSite = buf.readBytes(buf.readableBytes()).array();
        /* removed Intrinsics.checkExpressionValueIsNotNull */;
        Object object = callSite;
        boolean bl = false;
        object = (Closeable)((Object)KotlinUtilKt.toData(((InputStream)((Object)KotlinUtilKt.gunzip$default(new ByteArrayInputStream((byte[])object), 0, 1, null)))));
        bl = false;
        Throwable throwable = null;
        try {
            Collection collection;
            void $this$readCollectionTo$iv$iv;
            void $this$readList$iv;
            DataInputStream it = (DataInputStream)object;
            boolean bl2 = false;
            DataInput dataInput = it;
            GunLaunchingItemUpdateToCliMessage gunLaunchingItemUpdateToCliMessage = this;
            boolean $i$f$readList = false;
            void var10_12 = $this$readList$iv;
            Collection collection$iv$iv = new ArrayList();
            boolean $i$f$readCollectionTo = false;
            CallSite size$iv$iv = $this$readCollectionTo$iv$iv.readInt();
            boolean bl3 = false;
            int n = 0;
            n = 0;
            CallSite callSite2 = size$iv$iv;
            while (n < callSite2) {
                void $this$readList;
                int it$iv$iv = n++;
                boolean bl4 = false;
                void var19_21 = $this$readCollectionTo$iv$iv;
                collection = collection$iv$iv;
                boolean bl5 = false;
                CallSite callSite3 = GunLaunchingItem.Companion.readData($this$readList);
                collection.add(callSite3);
            }
            gunLaunchingItemUpdateToCliMessage.liList = collection = (List)collection$iv$iv;
            this.mode = MissileLaunchSyncAuto.Companion.getMode(it.readInt());
            Unit unit = Unit.INSTANCE;
        }
        catch (Throwable throwable2) {
            throwable = throwable2;
            throw throwable2;
        }
        finally {
            CloseableKt.closeFinally(object, throwable);
        }
    }
```

### `public IMessage onMessage(@NotNull GunLaunchingItemUpdateToCliMessage message, @NotNull MessageContext ctx) {`  (行 250-269, 20行)
```kotlin
        public IMessage onMessage(@NotNull GunLaunchingItemUpdateToCliMessage message, @NotNull MessageContext ctx) {
            /* removed Intrinsics.checkParameterIsNotNull */;
            /* removed Intrinsics.checkParameterIsNotNull */;
            GunLaunchingItemUpdateToCliMessage.access$getLogger$cp().trace(((Object)((Object)((Object)((Object)new StringBuilder().append("receive update: [")).append(((Object)CollectionsKt.joinToString$default(((Iterable)((Object)GunLaunchingItemUpdateToCliMessage.access$getLiList$p(message))), null, null, null, 0, null, onMessage.1.INSTANCE, 31, null)))).append(']')).toString()));
            CallSite callSite = GunLaunchingItemUpdateToCliMessage.access$getTileEntity(message, ctx);
            if (!(callSite instanceof TileUYK43_CD)) {
                callSite = null;
            }
            TileUYK43_CD tileUYK43_CD = (TileUYK43_CD)((Object)callSite);
            if (tileUYK43_CD == null) {
                IMessageHandler iMessageHandler = this;
                CallSite message$iv = ((Object)((Object)new StringBuilder().append(GunLaunchingItemUpdateToCliMessage.access$getPos$p(message))).append(" is not UYK43_CD")).toString();
                boolean $i$f$packetErrorLog = false;
                Logger.error(((Object)((Object)((Object)((Object)new StringBuilder().append(((Object)Reflection.getOrCreateKotlinClass(GunLaunchingItemUpdateToCliMessage.class).getSimpleName()))).append(": ")).append(((Object)message$iv))).toString()));
                return null;
            }
            TileUYK43_CD tileSC = tileUYK43_CD;
            ((Object)tileSC.getGunLI()).update(((Object)GunLaunchingItemUpdateToCliMessage.access$getMode$p(message)), ((Object)GunLaunchingItemUpdateToCliMessage.access$getLiList$p(message)));
            return null;
        }
```

## 简单方法（12个，getter/setter/短方法，折叠）
- `public /* synthetic */ GunLaunchingItemUpdateToCliMessage() {` (行183)
- `public GunLaunchingItemUpdateToCliMessage(@NotNull TileUYK43_CD tileSC, @NotNull List<GunLaunchingItem> LIL, @NotNull MissileLaunchSyncAuto mode) {` (行186)
- `public static final /* synthetic */ org.apache.logging.log4j.Logger access$getLogger$cp() {` (行206)
- `public static final /* synthetic */ List access$getLiList$p(GunLaunchingItemUpdateToCliMessage $this) {` (行210)
- `public static final /* synthetic */ void access$setLiList$p(GunLaunchingItemUpdateToCliMessage $this, List list) {` (行218)
- `public static final /* synthetic */ TileEntity access$getTileEntity(GunLaunchingItemUpdateToCliMessage $this, MessageContext ctx) {` (行222)
- `public static final /* synthetic */ Vec3I access$getPos$p(GunLaunchingItemUpdateToCliMessage $this) {` (行226)
- `public static final /* synthetic */ void access$setPos$p(GunLaunchingItemUpdateToCliMessage $this, Vec3I vec3I) {` (行230)
- `public static final /* synthetic */ MissileLaunchSyncAuto access$getMode$p(GunLaunchingItemUpdateToCliMessage $this) {` (行234)
- `public static final /* synthetic */ void access$setMode$p(GunLaunchingItemUpdateToCliMessage $this, MissileLaunchSyncAuto missileLaunchSyncAuto) {` (行242)
- `private Companion() {` (行271)
- `public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {` (行274)
