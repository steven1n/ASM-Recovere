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
package com.gitlab.minecraft_defense_force.asm.network.gunLi;

import com.gitlab.minecraft_defense_force.asm.Logger;
import com.gitlab.minecraft_defense_force.asm.machineI.uyk43.GunLIController;
import com.gitlab.minecraft_defense_force.asm.machineI.uyk43.TileUYK43_CD;
import com.gitlab.minecraft_defense_force.asm.network.KotlinUtilKt;
import com.gitlab.minecraft_defense_force.asm.network.TileEntityMessage;
import com.gitlab.minecraft_defense_force.asm.network.gunLi.GunLaunchingItemDataNewMessage;
import com.gitlab.minecraft_defense_force.asm.toolStruct.GunLaunchingItem;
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

@Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=1, d1={"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB\u0007\b\u0017\u00a2\u0006\u0002\u0010\u0002B\u001d\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u00a2\u0006\u0002\u0010\bJ\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0014J\u0010\u0010\r\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0014R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082.\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000f"}, d2={"Lcom/gitlab/minecraft_defense_force/asm/network/gunLi/GunLaunchingItemDataNewMessage;", "Lcom/gitlab/minecraft_defense_force/asm/network/TileEntityMessage;", "()V", "tileSC", "Lcom/gitlab/minecraft_defense_force/asm/machineI/uyk43/TileUYK43_CD;", "liList", "", "Lcom/gitlab/minecraft_defense_force/asm/toolStruct/GunLaunchingItem;", "(Lcom/gitlab/minecraft_defense_force/asm/machineI/uyk43/TileUYK43_CD;Ljava/util/Collection;)V", "read", "", "buf", "Lio/netty/buffer/ByteBuf;", "write", "Companion", "ASM-[1.7.10]"})
public final class GunLaunchingItemDataNewMessage
extends TileEntityMessage {
    private Collection<GunLaunchingItem> liList;
    private static final org.apache.logging.log4j.Logger logger;
    public static final Companion Companion;

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * WARNING - void declaration
     */
    @Override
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

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * WARNING - void declaration
     */
    @Override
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

    @Deprecated(message="", level=DeprecationLevel.HIDDEN)
    public /* synthetic */ GunLaunchingItemDataNewMessage() {
    }

    public GunLaunchingItemDataNewMessage(@NotNull TileUYK43_CD tileSC, @NotNull Collection<GunLaunchingItem> liList) {
        Intrinsics.checkParameterIsNotNull((Object)tileSC, (String)"tileSC");
        Intrinsics.checkParameterIsNotNull(liList, (String)"liList");
        super(tileSC);
        this.liList = liList;
        logger.trace("send new: [" + CollectionsKt.joinToString$default((Iterable)liList, null, null, null, (int)0, null, (Function1)1.INSTANCE /* FIXME: 匿名类名被混淆成数字，需人工确认实际类型 */, (int)31, null) + ']');
    }

    static {
        Companion = new Companion(null);
        logger = Logger.get();
    }

    public static final /* synthetic */ TileEntity access$getTileEntity(GunLaunchingItemDataNewMessage $this, MessageContext ctx) {
        return $this.getTileEntity(ctx);
    }

    public static final /* synthetic */ Vec3I access$getPos$p(GunLaunchingItemDataNewMessage $this) {
        return $this.getPos();
    }

    public static final /* synthetic */ void access$setPos$p(GunLaunchingItemDataNewMessage $this, Vec3I vec3I) {
        $this.setPos(vec3I);
    }

    public static final /* synthetic */ org.apache.logging.log4j.Logger access$getLogger$cp() {
        return logger;
    }

    public static final /* synthetic */ Collection access$getLiList$p(GunLaunchingItemDataNewMessage $this) {
        Collection<GunLaunchingItem> collection = $this.liList;
        if (collection == null) {
            /* removed Intrinsics.throwUninitializedPropertyAccessException */;
        }
        return collection;
    }

    public static final /* synthetic */ void access$setLiList$p(GunLaunchingItemDataNewMessage $this, Collection collection) {
        $this.liList = collection;
    }

    @Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=1, d1={"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0004J\u001a\u0010\u0007\u001a\u0004\u0018\u00010\u00032\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\nH\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000b"}, d2={"Lcom/gitlab/minecraft_defense_force/asm/network/gunLi/GunLaunchingItemDataNewMessage$Companion;", "Lcpw/mods/fml/common/network/simpleimpl/IMessageHandler;", "Lcom/gitlab/minecraft_defense_force/asm/network/gunLi/GunLaunchingItemDataNewMessage;", "Lcpw/mods/fml/common/network/simpleimpl/IMessage;", "()V", "logger", "Lorg/apache/logging/log4j/Logger;", "onMessage", "message", "ctx", "Lcpw/mods/fml/common/network/simpleimpl/MessageContext;", "ASM-[1.7.10]"})
    public static final class Companion
    implements IMessageHandler<GunLaunchingItemDataNewMessage, IMessage> {
        @Nullable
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

        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}
