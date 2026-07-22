// ===== 本文件由CFR反编译（Vineflower Kotlin插件对此类崩溃）=====
// 语法为Java而非Kotlin，逻辑完整。精读时注意与其余.kt文件的语法差异。

/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  cpw.mods.fml.common.network.simpleimpl.IMessage
 *  cpw.mods.fml.common.network.simpleimpl.IMessageHandler
 *  cpw.mods.fml.common.network.simpleimpl.MessageContext
 *  io.netty.buffer.ByteBuf
 *  kotlin.Deprecated
 *  kotlin.DeprecationLevel
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.io.CloseableKt
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Reflection
 *  kotlin.reflect.KClass
 *  net.minecraft.tileentity.TileEntity
 *  org.apache.logging.log4j.Logger
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.gitlab.minecraft_defense_force.asm.network.li;

import com.gitlab.minecraft_defense_force.asm.Logger;
import com.gitlab.minecraft_defense_force.asm.enums.MissileLaunchSyncAuto;
import com.gitlab.minecraft_defense_force.asm.machineI.uyk43.TileUYK43_CD;
import com.gitlab.minecraft_defense_force.asm.network.KotlinUtilKt;
import com.gitlab.minecraft_defense_force.asm.network.TileEntityMessage;
import com.gitlab.minecraft_defense_force.asm.network.li.LaunchingItemUpdateToCliMessage;
import com.gitlab.minecraft_defense_force.asm.network.li.LaunchingItemUpdateToCliMessage$Companion$WhenMappings;
import com.gitlab.minecraft_defense_force.asm.toolStruct.MissileLaunchingItem;
import com.gitlab.minecraft_defense_force.asm.vector.Vec3I;
import cpw.mods.fml.common.network.simpleimpl.IMessage;
import cpw.mods.fml.common.network.simpleimpl.IMessageHandler;
import cpw.mods.fml.common.network.simpleimpl.MessageContext;
import io.netty.buffer.ByteBuf;
import java.io.ByteArrayInputStream;
import java.io.Closeable;
import java.io.DataInput;
import java.io.DataInputStream;
import java.io.DataOutput;
import java.io.DataOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.lang.invoke.CallSite;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import net.minecraft.tileentity.TileEntity;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=1, d1={"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u0007\b\u0017\u00a2\u0006\u0002\u0010\u0002B%\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\b\u001a\u00020\t\u00a2\u0006\u0002\u0010\nJ\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u0010\u0010\u0010\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082.\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0012"}, d2={"Lcom/gitlab/minecraft_defense_force/asm/network/li/LaunchingItemUpdateToCliMessage;", "Lcom/gitlab/minecraft_defense_force/asm/network/TileEntityMessage;", "()V", "tileSC", "Lcom/gitlab/minecraft_defense_force/asm/machineI/uyk43/TileUYK43_CD;", "LIL", "", "Lcom/gitlab/minecraft_defense_force/asm/toolStruct/MissileLaunchingItem;", "mode", "Lcom/gitlab/minecraft_defense_force/asm/enums/MissileLaunchSyncAuto;", "(Lcom/gitlab/minecraft_defense_force/asm/machineI/uyk43/TileUYK43_CD;Ljava/util/List;Lcom/gitlab/minecraft_defense_force/asm/enums/MissileLaunchSyncAuto;)V", "liList", "read", "", "buf", "Lio/netty/buffer/ByteBuf;", "write", "Companion", "ASM-[1.7.10]"})
public final class LaunchingItemUpdateToCliMessage
extends TileEntityMessage {
    private List<? extends MissileLaunchingItem> liList;
    private MissileLaunchSyncAuto mode;
    private static final org.apache.logging.log4j.Logger logger;
    public static final Companion Companion;

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * WARNING - void declaration
     */
    @Override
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

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * WARNING - void declaration
     */
    @Override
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

    @Deprecated(message="", level=DeprecationLevel.HIDDEN)
    public /* synthetic */ LaunchingItemUpdateToCliMessage() {
    }

    public LaunchingItemUpdateToCliMessage(@NotNull TileUYK43_CD tileSC, @NotNull List<? extends MissileLaunchingItem> LIL, @NotNull MissileLaunchSyncAuto mode) {
        Intrinsics.checkParameterIsNotNull((Object)tileSC, (String)"tileSC");
        Intrinsics.checkParameterIsNotNull(LIL, (String)"LIL");
        Intrinsics.checkParameterIsNotNull((Object)((Object)mode), (String)"mode");
        super(tileSC);
        this.liList = LIL;
        this.mode = mode;
        StringBuilder stringBuilder = new StringBuilder().append("send ").append((Object)mode).append(": [");
        List<? extends MissileLaunchingItem> list = this.liList;
        if (list == null) {
            Intrinsics.throwUninitializedPropertyAccessException((String)"liList");
        }
        logger.trace(stringBuilder.append(CollectionsKt.joinToString$default((Iterable)list, null, null, null, (int)0, null, (Function1)1.INSTANCE /* FIXME: 匿名类名被混淆成数字，需人工确认实际类型 */, (int)31, null)).append(']').toString());
    }

    static {
        Companion = new Companion(null);
        logger = Logger.get();
    }

    public static final /* synthetic */ List access$getLiList$p(LaunchingItemUpdateToCliMessage $this) {
        List<? extends MissileLaunchingItem> list = $this.liList;
        if (list == null) {
            /* removed Intrinsics.throwUninitializedPropertyAccessException */;
        }
        return list;
    }

    public static final /* synthetic */ void access$setLiList$p(LaunchingItemUpdateToCliMessage $this, List list) {
        $this.liList = list;
    }

    public static final /* synthetic */ TileEntity access$getTileEntity(LaunchingItemUpdateToCliMessage $this, MessageContext ctx) {
        return $this.getTileEntity(ctx);
    }

    public static final /* synthetic */ Vec3I access$getPos$p(LaunchingItemUpdateToCliMessage $this) {
        return $this.getPos();
    }

    public static final /* synthetic */ void access$setPos$p(LaunchingItemUpdateToCliMessage $this, Vec3I vec3I) {
        $this.setPos(vec3I);
    }

    public static final /* synthetic */ MissileLaunchSyncAuto access$getMode$p(LaunchingItemUpdateToCliMessage $this) {
        MissileLaunchSyncAuto missileLaunchSyncAuto = $this.mode;
        if (missileLaunchSyncAuto == null) {
            /* removed Intrinsics.throwUninitializedPropertyAccessException */;
        }
        return missileLaunchSyncAuto;
    }

    public static final /* synthetic */ void access$setMode$p(LaunchingItemUpdateToCliMessage $this, MissileLaunchSyncAuto missileLaunchSyncAuto) {
        $this.mode = missileLaunchSyncAuto;
    }

    @Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=1, d1={"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0004J\u001a\u0010\u0007\u001a\u0004\u0018\u00010\u00032\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\nH\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000b"}, d2={"Lcom/gitlab/minecraft_defense_force/asm/network/li/LaunchingItemUpdateToCliMessage$Companion;", "Lcpw/mods/fml/common/network/simpleimpl/IMessageHandler;", "Lcom/gitlab/minecraft_defense_force/asm/network/li/LaunchingItemUpdateToCliMessage;", "Lcpw/mods/fml/common/network/simpleimpl/IMessage;", "()V", "logger", "Lorg/apache/logging/log4j/Logger;", "onMessage", "message", "ctx", "Lcpw/mods/fml/common/network/simpleimpl/MessageContext;", "ASM-[1.7.10]"})
    public static final class Companion
    implements IMessageHandler<LaunchingItemUpdateToCliMessage, IMessage> {
        /*
         * WARNING - void declaration
         */
        @Nullable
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

        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}
