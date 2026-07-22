package com.gitlab.minecraft_defense_force.asm.cable

import com.gitlab.minecraft_defense_force.asm.block.cable.TileCable
import com.gitlab.minecraft_defense_force.asm.observer.Observable
import com.gitlab.minecraft_defense_force.asm.observer.Observer
import com.gitlab.minecraft_defense_force.asm.observer.Subject
import com.gitlab.minecraft_defense_force.asm.toolStruct.KotlinUtil
import kotlin.jvm.functions.Function1
import kotlin.jvm.internal.Intrinsics
import net.minecraft.tileentity.TileEntity
import net.minecraft.world.World

public open class MasterPort<Master extends TileEntity & ICableUpdateTile, Slave extends TileEntity & ICableUpdateTile>(me: Any,
   slaveTypes: List<Class<out Any>>,
   signalKind: SignalKind,
   slavePortGetter: (Any) -> Sequence<SlavePort<Any, Any>>
) {
   public final var accept: Boolean
      public final set(value) {
         this.accept = value
         if (!value) {
            if (this.connection != null) {
               this.connection.disconnect()
            }
         }
      }


   private final val _onChangeConnection: Subject<OnChangeConnection<Any>>

   public final val onChangeConnection: Observable<OnChangeConnection<Any>>
      public final get() {
         return this.onChangeConnection$delegate.getValue(this, $$delegatedProperties[0])
      }


   @ConnectionExperimental
   public final var connection: Connection<Any, Any>?
      public final set(value) {
         if (!this.accept && value != null) {
            throw IllegalStateException("this port isn't accept now") as java.lang.Throwable
         } else {
            if (Intrinsics.areEqual(value, this.connection) xor true) {
               var var2: TileEntity
               var var10000: Subject
               var var10001: OnChangeConnection
               var var10003: Boolean
               run label44@{
                  var10000 = this._onChangeConnection
                  var10001 = OnChangeConnection
                  var10003 = value != null
                  if (value != null) {
                     val var10004: SlavePort = value.getTo()
                     if (var10004 != null) {
                        var2 = var10004.getMe()
                        if (var2 != null) {
                           return@label44
                        }
                     }
                  }

                  if (this.connection == null) {
                     Intrinsics.throwNpe()
                  }

                  var2 = this.connection.getTo().getMe()
               }

               var10001./* $VF: Unable to resugar constructor */<init>(var10003, var2)
               var10000.invoke(var10001)
            }

            this.connection = value
         }
      }


   public final val me: Any
   public final val slaveTypes: List<Class<out Any>>
   public final val signalKind: SignalKind
   public final val slavePortGetter: (Any) -> Sequence<SlavePort<Any, Any>>

   public fun `$$setData`(accept: Boolean, toX: Int, toY: Int, toZ: Int) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.NullPointerException: Cannot invoke "org.jetbrains.java.decompiler.main.rels.ClassWrapper.getMethodWrapper(String, String)" because "wrapper" is null
      //   at org.vineflower.kotlin.struct.KFunction.lambda$parse$9(KFunction.java:196)
      //   at org.vineflower.kotlin.expr.KFieldExprent.toJava(KFieldExprent.java:56)
      //   at org.vineflower.kotlin.expr.KFunctionExprent.toJava(KFunctionExprent.java:196)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1054)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.InvocationExprent.appendParamList(InvocationExprent.java:1151)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.InvocationExprent.toJava(InvocationExprent.java:921)
      //
      // Bytecode:
      // 00: aload 0
      // 01: iload 1
      // 02: invokedynamic no mName method (Lcom/gitlab/minecraft_defense_force/asm/cable/MasterPort;Z)V bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 0, com/gitlab/minecraft_defense_force/asm/cable/MasterPort, (Z)V, "setAccept" ]
      // 07: iload 3
      // 08: ifle ee
      // 0b: aload 0
      // 0c: astore 5
      // 0e: bipush 0
      // 0f: istore 6
      // 11: bipush 0
      // 12: istore 7
      // 14: aload 5
      // 16: checkcast com/gitlab/minecraft_defense_force/asm/cable/MasterPort
      // 19: astore 8
      // 1b: bipush 0
      // 1c: istore 9
      // 1e: aload 8
      // 20: getfield com/gitlab/minecraft_defense_force/asm/cable/MasterPort.me Lnet/minecraft/tileentity/TileEntity;
      // 23: invokedynamic no mName method (Lnet/minecraft/tileentity/TileEntity;)Lnet/minecraft/world/World; bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 0, net/minecraft/tileentity/TileEntity, ()Lnet/minecraft/world/World;, "func_145831_w" ]
      // 28: iload 2
      // 29: iload 3
      // 2a: iload 4
      // 2c: invokedynamic no mName method (Lnet/minecraft/world/World;III)Lnet/minecraft/tileentity/TileEntity; bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 0, net/minecraft/world/World, (III)Lnet/minecraft/tileentity/TileEntity;, "func_147438_o" ]
      // 31: dup
      // 32: ifnull 38
      // 35: goto 3c
      // 38: pop
      // 39: goto ed
      // 3c: astore 10
      // 3e: aload 8
      // 40: getfield com/gitlab/minecraft_defense_force/asm/cable/MasterPort.slaveTypes Ljava/util/List;
      // 43: checkcast java/lang/Iterable
      // 46: astore 11
      // 48: bipush 0
      // 49: istore 12
      // 4b: aload 11
      // 4d: invokedynamic no mName method (Ljava/lang/Iterable;)Ljava/util/Iterator; bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 0, java/lang/Iterable, ()Ljava/util/Iterator;, "iterator" ]
      // 52: astore 13
      // 54: aload 13
      // 56: invokedynamic no mName method (Ljava/util/Iterator;)Z bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 0, java/util/Iterator, ()Z, "hasNext" ]
      // 5b: ifeq 82
      // 5e: aload 13
      // 60: invokedynamic no mName method (Ljava/util/Iterator;)Ljava/lang/Object; bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 0, java/util/Iterator, ()Ljava/lang/Object;, "next" ]
      // 65: astore 14
      // 67: aload 14
      // 69: checkcast java/lang/Class
      // 6c: astore 15
      // 6e: bipush 0
      // 6f: istore 16
      // 71: aload 15
      // 73: aload 10
      // 75: invokedynamic no mName method (Ljava/lang/Class;Ljava/lang/Object;)Z bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 0, java/lang/Class, (Ljava/lang/Object;)Z, "isInstance" ]
      // 7a: ifeq 54
      // 7d: aload 14
      // 7f: goto 83
      // 82: aconst_null
      // 83: checkcast java/lang/Class
      // 86: dup
      // 87: ifnull 9b
      // 8a: aload 10
      // 8c: invokedynamic no mName method (Ljava/lang/Class;Ljava/lang/Object;)Ljava/lang/Object; bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 0, java/lang/Class, (Ljava/lang/Object;)Ljava/lang/Object;, "cast" ]
      // 91: checkcast net/minecraft/tileentity/TileEntity
      // 94: dup
      // 95: ifnull 9b
      // 98: goto 9f
      // 9b: pop
      // 9c: goto ed
      // 9f: astore 17
      // a1: aload 8
      // a3: getfield com/gitlab/minecraft_defense_force/asm/cable/MasterPort.slavePortGetter Lkotlin/jvm/functions/Function1;
      // a6: aload 17
      // a8: invokedynamic no mName method (Lkotlin/jvm/functions/Function1;Ljava/lang/Object;)Ljava/lang/Object; bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 0, kotlin/jvm/functions/Function1, (Ljava/lang/Object;)Ljava/lang/Object;, "invoke" ]
      // ad: checkcast kotlin/sequences/Sequence
      // b0: getstatic com/gitlab/minecraft_defense_force/asm/cable/MasterPort$$$setData$1$slavePort$1.INSTANCE /* FIXME: 匿名类名被混淆成数字，需人工确认实际类型 */ Lcom/gitlab/minecraft_defense_force/asm/cable/MasterPort$$$setData$1$slavePort$1;
      // b3: checkcast kotlin/jvm/functions/Function1
      // b6: invokedynamic no mName method (Lkotlin/sequences/Sequence;Lkotlin/jvm/functions/Function1;)Lkotlin/sequences/Sequence; bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 1, kotlin/sequences/SequencesKt, (Lkotlin/sequences/Sequence;Lkotlin/jvm/functions/Function1;)Lkotlin/sequences/Sequence;, "filter" ]
      // bb: getstatic com/gitlab/minecraft_defense_force/asm/cable/MasterPort$$$setData$1$slavePort$2.INSTANCE /* FIXME: 匿名类名被混淆成数字，需人工确认实际类型 */ Lcom/gitlab/minecraft_defense_force/asm/cable/MasterPort$$$setData$1$slavePort$2;
      // be: checkcast kotlin/jvm/functions/Function1
      // c1: invokedynamic no mName method (Lkotlin/sequences/Sequence;Lkotlin/jvm/functions/Function1;)Lkotlin/sequences/Sequence; bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 1, kotlin/sequences/SequencesKt, (Lkotlin/sequences/Sequence;Lkotlin/jvm/functions/Function1;)Lkotlin/sequences/Sequence;, "filter" ]
      // c6: invokedynamic no mName method (Lkotlin/sequences/Sequence;)Ljava/lang/Object; bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 1, kotlin/sequences/SequencesKt, (Lkotlin/sequences/Sequence;)Ljava/lang/Object;, "firstOrNull" ]
      // cb: checkcast com/gitlab/minecraft_defense_force/asm/cable/SlavePort
      // ce: dup
      // cf: ifnull d5
      // d2: goto d9
      // d5: pop
      // d6: goto ed
      // d9: astore 11
      // db: new com/gitlab/minecraft_defense_force/asm/cable/Connection
      // de: dup
      // df: aload 8
      // e1: aload 11
      // e3: aload 8
      // e5: getfield com/gitlab/minecraft_defense_force/asm/cable/MasterPort.signalKind Lcom/gitlab/minecraft_defense_force/asm/cable/SignalKind;
      // e8: invokespecial com/gitlab/minecraft_defense_force/asm/cable/Connection.<init> (Lcom/gitlab/minecraft_defense_force/asm/cable/MasterPort;Lcom/gitlab/minecraft_defense_force/asm/cable/SlavePort;Lcom/gitlab/minecraft_defense_force/asm/cable/SignalKind;)V
      // eb: pop
      // ec: return
      // ed: nop
      // ee: return
   }

   public fun onChangeConnectionWithCall(lambda: (OnChangeConnection<Any>) -> Unit): Observer {
      val var10000: TileEntity = this.getOtherPeer()
      if (var10000 != null) {
         lambda.invoke(OnChangeConnection<>(true, var10000))
      }

      return this.getOnChangeConnection().invoke(lambda)
   }

   public final val otherPeer: Any?
      public final get() {
         if (this.connection != null) {
            val var10000: SlavePort = this.connection.getTo()
            if (var10000 != null) {
               return (Slave)var10000.getMe()
            }
         }

         return null
      }


   public final val hasConnection: Boolean
      public final get() {
         return this.connection != null
      }


   public fun tryConnectTo(): Boolean {
      if (this.getHasConnection()) {
         return true
      } else if (!this.accept) {
         return true
      } else {
         val var2: java.util.Iterator = this.slaveTypes.iterator()

         while (var2.hasNext()) {
            val slaveType: Class = var2.next() as Class
            val var10000: SlavePort = SequencesKt.firstOrNull(SequencesKt.filter(SequencesKt.filter(SequencesKt.flatMap(SequencesKt.flatMap(KotlinUtil.getNearCable(this.me), { it: TileCable ->
                              return it.getElement(MasterPort.this.getSignalKind(), slaveType)
                           } as Function1),
                        { it: Slave ->
                           return MasterPort.this.getSlavePortGetter().invoke(it) as Sequence<SlavePort<Master, Slave>>
                        } as Function1),
                     { it ->
                        it.getAccept()
                     }),
                  { it ->
                     !it.getHasConnection()
                  })) as SlavePort
            if (var10000 != null) {
               Connection<>(this, var10000, this.signalKind)
               return true
            }
         }

         return false
      }
   }

   public fun checkValid() {
      if (ConnectionKt.access$nullSetReset()) {
         if (this.connection != null) {
            this.connection.disconnect()
         }
      } else {
         if (this.connection != null) {
            if (!this.connection.isValid()) {
               if (this.connection != null) {
                  this.connection.disconnect()
               }
            }
         }
      }
   }

   public override fun toString(): String {
      return StringBuilder().append("master port{me=").append(this.me).append(", to=").append(this.slaveTypes).append(", accept=").append(this.accept).append(", has=").append(this.getHasConnection()).append('}').toString()
   }

   init {
      Intrinsics.checkParameterIsNotNull(me, "me")
      Intrinsics.checkParameterIsNotNull(slaveTypes, "slaveTypes")
      Intrinsics.checkParameterIsNotNull(signalKind, "signalKind")
      Intrinsics.checkParameterIsNotNull(slavePortGetter, "slavePortGetter")
      super()
      this.me = (Master)me
      this.slaveTypes = slaveTypes
      this.signalKind = signalKind
      this.slavePortGetter = slavePortGetter
      (this.me as ICableUpdateTile).portContainer.addPort(this)
      this.accept = true
      this._onChangeConnection = Subject<>()
      this.onChangeConnection$delegate = this._onChangeConnection
   }

   public constructor(me: Any, slaveType: Class<out Any>, signalKind: SignalKind, slavePortGetter: (Any) -> SlavePort<Any, Any>) : Intrinsics.checkParameterIsNotNull(
         me, "me"
      ) {
      Intrinsics.checkParameterIsNotNull(slaveType, "slaveType")
      Intrinsics.checkParameterIsNotNull(signalKind, "signalKind")
      Intrinsics.checkParameterIsNotNull(slavePortGetter, "slavePortGetter")
      this(
         (Master)me,
         CollectionsKt.listOf(slaveType),
         signalKind,
         {
            return SequencesKt.sequenceOf(arrayOf(
                  slavePortGetter.invoke(`$receiver`) as SlavePort
               ))
         } as (Slave?) -> Sequence<? extends SlavePort<Master, Slave>>
      )
   }
}
