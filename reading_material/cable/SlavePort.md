# 精读材料: SlavePort
> 源文件: asm/cable/SlavePort.kt  总行数: 150

## 类声明
```
public open class SlavePort<Master extends TileEntity & ICableUpdateTile, Slave extends TileEntity & ICableUpdateTile> @JvmOverloads  public constructor(me: Any,
addToContainer: Boolean = ...
```

## 算法密集方法（1个，建议逐行精读）

### `public open class SlavePort<Master extends TileEntity & ICableUpdateTile, Slave extends TileEntity & ICableUpdateTile> @JvmOverloads  public constructor(me: Any,`  (行 10-149, 140行)
```kotlin
public open class SlavePort<Master extends TileEntity & ICableUpdateTile, Slave extends TileEntity & ICableUpdateTile> @JvmOverloads  public constructor(me: Any,
   addToContainer: Boolean = ...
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
                     val var10004: MasterPort = value.getFrom()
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

                  var2 = this.connection.getFrom().getMe()
               }

               var10001./* $VF: Unable to resugar constructor */<init>(var10003, var2)
               var10000.invoke(var10001)
            }

            this.connection = value
         }
      }


   public final val me: Any

   public fun `$$setData`(accept: Boolean) {
      this.setAccept(accept)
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
            val var10000: MasterPort = this.connection.getFrom()
            if (var10000 != null) {
               return (Master)var10000.getMe()
            }
         }

         return null
      }


   public final val hasConnection: Boolean
      public final get() {
         return this.connection != null
      }


   public override fun toString(): String {
      return StringBuilder().append("slave port{me=").append(this.me).append(", accept=").append(this.accept).append(", has=").append(this.getHasConnection()).append('}').toString()
   }

   public fun checkValid(): Boolean {
      if (ConnectionKt.access$nullSetReset()) {
         if (this.connection != null) {
            this.connection.disconnect()
         }

         return false
      } else if (this.connection != null) {
         val valid: Boolean = this.connection.isValid()
         if (!valid) {
            if (this.connection != null) {
               this.connection.disconnect()
            }
         }

         return valid
      } else {
         return false
      }
   }

   init {
      Intrinsics.checkParameterIsNotNull(me, "me")
      super()
      this.me = (Slave)me
      if (addToContainer) {
         (this.me as ICableUpdateTile).portContainer.addPort(this)
      }

      this.accept = true
      this._onChangeConnection = Subject<>()
      this.onChangeConnection$delegate = this._onChangeConnection
   }

   @JvmOverloads
   open fun SlavePort(me: Slave) {
      this(me, false, 2, null)
   }
}
```

## 简单方法（0个，getter/setter/短方法，折叠）
