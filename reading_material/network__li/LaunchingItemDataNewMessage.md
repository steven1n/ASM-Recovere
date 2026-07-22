# 精读材料: LaunchingItemDataNewMessage
> 源文件: asm/network/li/LaunchingItemDataNewMessage.kt  总行数: 248

## 类声明
```
public final class LaunchingItemDataNewMessage
```

## 算法密集方法（3个，建议逐行精读）

### `protected void write(@NotNull ByteBuf buf) {`  (行 81-116, 36行)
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
            Collection<? extends MissileLaunchingItem> collection = this.liList;
            if (collection == null) {
                /* removed Intrinsics.throwUninitializedPropertyAccessException */;
            }
            Collection<? extends MissileLaunchingItem> list$iv = collection;
            boolean $i$f$writeCollection = false;
            $this$writeCollection$iv.writeInt(list$iv.size());
            CallSite callSite = list$iv.iterator();
            while (((Object)callSite).hasNext() != false) {
                void li;
                CallSite element$iv = ((Object)callSite).next();
                MissileLaunchingItem missileLaunchingItem = (MissileLaunchingItem)((Object)element$iv);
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

### `protected void read(@NotNull ByteBuf buf) {`  (行 123-168, 46行)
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
            LaunchingItemDataNewMessage launchingItemDataNewMessage = this;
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
                CallSite callSite3 = MissileLaunchingItem.Companion.readData($this$readCollectionTo);
                list.add(callSite3);
            }
            launchingItemDataNewMessage.liList = list = collection$iv;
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

### `public IMessage onMessage(@NotNull LaunchingItemDataNewMessage message, @NotNull MessageContext ctx) {`  (行 219-238, 20行)
```kotlin
        public IMessage onMessage(@NotNull LaunchingItemDataNewMessage message, @NotNull MessageContext ctx) {
            /* removed Intrinsics.checkParameterIsNotNull */;
            /* removed Intrinsics.checkParameterIsNotNull */;
            CallSite callSite = LaunchingItemDataNewMessage.access$getTileEntity(message, ctx);
            if (!(callSite instanceof TileUYK43_CD)) {
                callSite = null;
            }
            TileUYK43_CD tileUYK43_CD = (TileUYK43_CD)((Object)callSite);
            if (tileUYK43_CD == null) {
                IMessageHandler iMessageHandler = this;
                CallSite message$iv = ((Object)((Object)new StringBuilder().append(LaunchingItemDataNewMessage.access$getPos$p(message))).append(" is not UYK43_CD")).toString();
                boolean $i$f$packetErrorLog = false;
                Logger.error(((Object)((Object)((Object)((Object)new StringBuilder().append(((Object)Reflection.getOrCreateKotlinClass(LaunchingItemDataNewMessage.class).getSimpleName()))).append(": ")).append(((Object)message$iv))).toString()));
                return null;
            }
            TileUYK43_CD uyk43 = tileUYK43_CD;
            LaunchingItemDataNewMessage.access$getLogger$cp().trace(((Object)((Object)((Object)((Object)new StringBuilder().append("receive new: [")).append(((Object)CollectionsKt.joinToString$default(((Iterable)((Object)LaunchingItemDataNewMessage.access$getLiList$p(message))), null, null, null, 0, null, onMessage.1.INSTANCE, 31, null)))).append(']')).toString()));
            uyk43.setListLunchingItem(new ArrayList(LaunchingItemDataNewMessage.access$getLiList$p(message)));
            return null;
        }
```

## 简单方法（10个，getter/setter/短方法，折叠）
- `public /* synthetic */ LaunchingItemDataNewMessage() {` (行171)
- `public LaunchingItemDataNewMessage(@NotNull TileUYK43_CD tileSC, @NotNull Collection<? extends MissileLaunchingItem> liList) {` (行174)
- `public static final /* synthetic */ TileEntity access$getTileEntity(LaunchingItemDataNewMessage $this, MessageContext ctx) {` (行187)
- `public static final /* synthetic */ Vec3I access$getPos$p(LaunchingItemDataNewMessage $this) {` (行191)
- `public static final /* synthetic */ void access$setPos$p(LaunchingItemDataNewMessage $this, Vec3I vec3I) {` (行195)
- `public static final /* synthetic */ org.apache.logging.log4j.Logger access$getLogger$cp() {` (行199)
- `public static final /* synthetic */ Collection access$getLiList$p(LaunchingItemDataNewMessage $this) {` (行203)
- `public static final /* synthetic */ void access$setLiList$p(LaunchingItemDataNewMessage $this, Collection collection) {` (行211)
- `private Companion() {` (行240)
- `public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {` (行243)
