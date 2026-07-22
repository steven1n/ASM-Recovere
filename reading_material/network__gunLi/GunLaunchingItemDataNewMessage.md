# 精读材料: GunLaunchingItemDataNewMessage
> 源文件: asm/network/gunLi/GunLaunchingItemDataNewMessage.kt  总行数: 249

## 类声明
```
public final class GunLaunchingItemDataNewMessage
```

## 算法密集方法（3个，建议逐行精读）

### `protected void write(@NotNull ByteBuf buf) {`  (行 82-117, 36行)
```kotlin
    protected void write(@NotNull ByteBuf buf) {
        /* removed Intrinsics.checkParameterIsNotNull */;
        Closeable closeable = (Closeable)((Object)KotlinUtilKt.forData(((OutputStream)((Object)KotlinUtilKt.gzip$default(((Object)KotlinUtilKt.outputStream(buf)), 0, false, 3, null)))));
        boolean bl = false;
        Throwable throwable = null;
        try {
            void $this$writeCollection$iv;
            DataOutputStream it = (DataOutputStream)closeable;
            boolean bl2 = false;
            DataOutput dataOutput = it;
            Collection<GunLaunchingItem> collection = this.liList;
            if (collection == null) {
                /* removed Intrinsics.throwUninitializedPropertyAccessException */;
            }
            Collection<GunLaunchingItem> list$iv = collection;
            boolean $i$f$writeCollection = false;
            $this$writeCollection$iv.writeInt(list$iv.size());
            CallSite callSite = list$iv.iterator();
            while (((Object)callSite).hasNext() != false) {
                void li;
                CallSite element$iv = ((Object)callSite).next();
                GunLaunchingItem gunLaunchingItem = (GunLaunchingItem)((Object)element$iv);
                void $this$writeCollection = $this$writeCollection$iv;
                boolean bl3 = false;
                li.writeData($this$writeCollection);
            }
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

### `protected void read(@NotNull ByteBuf buf) {`  (行 124-169, 46行)
```kotlin
    protected void read(@NotNull ByteBuf buf) {
        /* removed Intrinsics.checkParameterIsNotNull */;
        CallSite callSite = buf.readBytes(buf.readableBytes()).array();
        /* removed Intrinsics.checkExpressionValueIsNotNull */;
        Object object = callSite;
        boolean bl = false;
        object = (Closeable)((Object)KotlinUtilKt.toData(((InputStream)((Object)KotlinUtilKt.gunzip$default(new ByteArrayInputStream((byte[])object), 0, 1, null)))));
        bl = false;
        Throwable throwable = null;
        try {
            void collection$iv;
            void $this$readCollectionTo$iv;
            DataInputStream it = (DataInputStream)object;
            boolean bl2 = false;
            DataInput dataInput = it;
            GunLaunchingItemDataNewMessage gunLaunchingItemDataNewMessage = this;
            boolean bl3 = false;
            List list = new ArrayList();
            Collection collection = list;
            boolean $i$f$readCollectionTo = false;
            CallSite size$iv = $this$readCollectionTo$iv.readInt();
            boolean bl4 = false;
            int n = 0;
            n = 0;
            CallSite callSite2 = size$iv;
            while (n < callSite2) {
                void $this$readCollectionTo;
                int it$iv = n++;
                boolean bl5 = false;
                void var18_21 = $this$readCollectionTo$iv;
                list = collection$iv;
                boolean bl6 = false;
                CallSite callSite3 = GunLaunchingItem.Companion.readData($this$readCollectionTo);
                list.add(callSite3);
            }
            gunLaunchingItemDataNewMessage.liList = list = collection$iv;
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

### `public IMessage onMessage(@NotNull GunLaunchingItemDataNewMessage message, @NotNull MessageContext ctx) {`  (行 220-239, 20行)
```kotlin
        public IMessage onMessage(@NotNull GunLaunchingItemDataNewMessage message, @NotNull MessageContext ctx) {
            /* removed Intrinsics.checkParameterIsNotNull */;
            /* removed Intrinsics.checkParameterIsNotNull */;
            CallSite callSite = GunLaunchingItemDataNewMessage.access$getTileEntity(message, ctx);
            if (!(callSite instanceof TileUYK43_CD)) {
                callSite = null;
            }
            TileUYK43_CD tileUYK43_CD = (TileUYK43_CD)((Object)callSite);
            if (tileUYK43_CD == null) {
                IMessageHandler iMessageHandler = this;
                CallSite message$iv = ((Object)((Object)new StringBuilder().append(GunLaunchingItemDataNewMessage.access$getPos$p(message))).append(" is not UYK43_CD")).toString();
                boolean $i$f$packetErrorLog = false;
                Logger.error(((Object)((Object)((Object)((Object)new StringBuilder().append(((Object)Reflection.getOrCreateKotlinClass(GunLaunchingItemDataNewMessage.class).getSimpleName()))).append(": ")).append(((Object)message$iv))).toString()));
                return null;
            }
            TileUYK43_CD uyk43 = tileUYK43_CD;
            GunLaunchingItemDataNewMessage.access$getLogger$cp().trace(((Object)((Object)((Object)((Object)new StringBuilder().append("receive new: [")).append(((Object)CollectionsKt.joinToString$default(((Iterable)((Object)GunLaunchingItemDataNewMessage.access$getLiList$p(message))), null, null, null, 0, null, onMessage.1.INSTANCE, 31, null)))).append(']')).toString()));
            ((Object)uyk43.getGunLI()).setList(new ArrayList(GunLaunchingItemDataNewMessage.access$getLiList$p(message)));
            return null;
        }
```

## 简单方法（10个，getter/setter/短方法，折叠）
- `public /* synthetic */ GunLaunchingItemDataNewMessage() {` (行172)
- `public GunLaunchingItemDataNewMessage(@NotNull TileUYK43_CD tileSC, @NotNull Collection<GunLaunchingItem> liList) {` (行175)
- `public static final /* synthetic */ TileEntity access$getTileEntity(GunLaunchingItemDataNewMessage $this, MessageContext ctx) {` (行188)
- `public static final /* synthetic */ Vec3I access$getPos$p(GunLaunchingItemDataNewMessage $this) {` (行192)
- `public static final /* synthetic */ void access$setPos$p(GunLaunchingItemDataNewMessage $this, Vec3I vec3I) {` (行196)
- `public static final /* synthetic */ org.apache.logging.log4j.Logger access$getLogger$cp() {` (行200)
- `public static final /* synthetic */ Collection access$getLiList$p(GunLaunchingItemDataNewMessage $this) {` (行204)
- `public static final /* synthetic */ void access$setLiList$p(GunLaunchingItemDataNewMessage $this, Collection collection) {` (行212)
- `private Companion() {` (行241)
- `public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {` (行244)
