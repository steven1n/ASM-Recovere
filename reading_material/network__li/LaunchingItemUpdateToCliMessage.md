# 精读材料: LaunchingItemUpdateToCliMessage
> 源文件: asm/network/li/LaunchingItemUpdateToCliMessage.kt  总行数: 312

## 类声明
```
public final class LaunchingItemUpdateToCliMessage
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
            List<? extends MissileLaunchingItem> list = this.liList;
            if (list == null) {
                /* removed Intrinsics.throwUninitializedPropertyAccessException */;
            }
            List<? extends MissileLaunchingItem> list$iv = list;
            boolean $i$f$writeList = false;
            void $this$writeCollection$iv$iv = $this$writeList$iv;
            boolean $i$f$writeCollection = false;
            $this$writeCollection$iv$iv.writeInt(list$iv.size());
            CallSite callSite = list$iv.iterator();
            while (((Object)callSite).hasNext() != false) {
                void li;
                CallSite element$iv$iv = ((Object)callSite).next();
                MissileLaunchingItem missileLaunchingItem = (MissileLaunchingItem)((Object)element$iv$iv);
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
            LaunchingItemUpdateToCliMessage launchingItemUpdateToCliMessage = this;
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
                CallSite callSite3 = MissileLaunchingItem.Companion.readData($this$readList);
                collection.add(callSite3);
            }
            launchingItemUpdateToCliMessage.liList = collection = (List)collection$iv$iv;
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

### `public IMessage onMessage(@NotNull LaunchingItemUpdateToCliMessage message, @NotNull MessageContext ctx) {`  (行 249-302, 54行)
```kotlin
        public IMessage onMessage(@NotNull LaunchingItemUpdateToCliMessage message, @NotNull MessageContext ctx) {
            Collection collection;
            void $this$mapTo$iv$iv;
            void $this$map$iv;
            /* removed Intrinsics.checkParameterIsNotNull */;
            /* removed Intrinsics.checkParameterIsNotNull */;
            Logger.trace(((Object)((Object)((Object)((Object)new StringBuilder().append("receive update: [")).append(((Object)CollectionsKt.joinToString$default(((Iterable)((Object)LaunchingItemUpdateToCliMessage.access$getLiList$p(message))), null, null, null, 0, null, onMessage.1.INSTANCE, 31, null)))).append(']')).toString()));
            CallSite callSite = LaunchingItemUpdateToCliMessage.access$getTileEntity(message, ctx);
            if (!(callSite instanceof TileUYK43_CD)) {
                callSite = null;
            }
            TileUYK43_CD tileUYK43_CD = (TileUYK43_CD)((Object)callSite);
            if (tileUYK43_CD == null) {
                IMessageHandler iMessageHandler = this;
                CallSite message$iv = ((Object)((Object)new StringBuilder().append(LaunchingItemUpdateToCliMessage.access$getPos$p(message))).append(" is not UYK43_CD")).toString();
                boolean $i$f$packetErrorLog = false;
                Logger.error(((Object)((Object)((Object)((Object)new StringBuilder().append(((Object)Reflection.getOrCreateKotlinClass(LaunchingItemUpdateToCliMessage.class).getSimpleName()))).append(": ")).append(((Object)message$iv))).toString()));
                return null;
            }
            TileUYK43_CD tileSC = tileUYK43_CD;
            Iterable $this$packetErrorLog$iv = (Iterable)((Object)LaunchingItemUpdateToCliMessage.access$getLiList$p(message));
            LaunchingItemUpdateToCliMessage launchingItemUpdateToCliMessage = message;
            boolean $i$f$map = false;
            void $i$f$packetErrorLog = $this$map$iv;
            Collection destination$iv$iv = new ArrayList((int)CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            boolean $i$f$mapTo = false;
            CallSite callSite2 = $this$mapTo$iv$iv.iterator();
            while (((Object)callSite2).hasNext() != false) {
                void it;
                CallSite item$iv$iv = ((Object)callSite2).next();
                MissileLaunchingItem missileLaunchingItem = (MissileLaunchingItem)((Object)item$iv$iv);
                collection = destination$iv$iv;
                boolean bl = false;
                CallSite callSite3 = it.setWorldSwap(tileSC);
                collection.add(callSite3);
            }
            collection = (List)destination$iv$iv;
            LaunchingItemUpdateToCliMessage.access$setLiList$p(launchingItemUpdateToCliMessage, collection);
            switch (LaunchingItemUpdateToCliMessage$Companion$WhenMappings.$EnumSwitchMapping$0[((Object)LaunchingItemUpdateToCliMessage.access$getMode$p(message)).ordinal()]) {
                case 1: {
                    tileSC.addLaunchingItem(((Object)LaunchingItemUpdateToCliMessage.access$getLiList$p(message)));
                    break;
                }
                case 2: {
                    tileSC.deleteLaunchingItem(((Object)LaunchingItemUpdateToCliMessage.access$getLiList$p(message)));
                    break;
                }
                case 3: {
                    tileSC.updateLaunchingItem(((Object)LaunchingItemUpdateToCliMessage.access$getLiList$p(message)));
                    break;
                }
            }
            return null;
        }
```

## 简单方法（11个，getter/setter/短方法，折叠）
- `public /* synthetic */ LaunchingItemUpdateToCliMessage() {` (行183)
- `public LaunchingItemUpdateToCliMessage(@NotNull TileUYK43_CD tileSC, @NotNull List<? extends MissileLaunchingItem> LIL, @NotNull MissileLaunchSyncAuto mode) {` (行186)
- `public static final /* synthetic */ List access$getLiList$p(LaunchingItemUpdateToCliMessage $this) {` (行206)
- `public static final /* synthetic */ void access$setLiList$p(LaunchingItemUpdateToCliMessage $this, List list) {` (行214)
- `public static final /* synthetic */ TileEntity access$getTileEntity(LaunchingItemUpdateToCliMessage $this, MessageContext ctx) {` (行218)
- `public static final /* synthetic */ Vec3I access$getPos$p(LaunchingItemUpdateToCliMessage $this) {` (行222)
- `public static final /* synthetic */ void access$setPos$p(LaunchingItemUpdateToCliMessage $this, Vec3I vec3I) {` (行226)
- `public static final /* synthetic */ MissileLaunchSyncAuto access$getMode$p(LaunchingItemUpdateToCliMessage $this) {` (行230)
- `public static final /* synthetic */ void access$setMode$p(LaunchingItemUpdateToCliMessage $this, MissileLaunchSyncAuto missileLaunchSyncAuto) {` (行238)
- `private Companion() {` (行304)
- `public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {` (行307)
