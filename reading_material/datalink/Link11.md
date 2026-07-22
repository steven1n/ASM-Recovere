# 精读材料: Link11
> 源文件: asm/datalink/Link11.kt  总行数: 85

## 类声明
```
public class Link11 {
@JvmStatic
private HashMap<Integer, Link11Channel> channels = HashMap<>();
@JvmStatic
private HashMap<Integer, ArrayList<TileUYK43_CD>> waiting = HashMap<>();
@JvmStatic
public Link11.Companion Companion = Link11.Companion(null);

```

## 算法密集方法（1个，建议逐行精读）

### `public Link11.Companion Companion = Link11.Companion(null);`  (行 15-83, 69行)
```kotlin
   public Link11.Companion Companion = Link11.Companion(null);

   public companion object {
      public fun init() {
         Link11.access$getChannels$cp().clear()
         Link11.access$getWaiting$cp().clear()
      }

      public fun addJoinWaiting(channelNumber: Int, tileCD: TileUYK43_CD): Boolean {
         val var10000: Boolean
         if (Link11.access$getChannels$cp().containsKey(Integer.valueOf(channelNumber))) {
            var10000 = false
         } else {
            val `$this$getOrPut$iv`: java.util.Map = Link11.access$getWaiting$cp()
            val `key$iv`: Any = Integer.valueOf(channelNumber)
            val `value$iv`: Any = `$this$getOrPut$iv`.get(`key$iv`)
            val var9: Any
            if (`value$iv` == null) {
               val var8: Any = ArrayList()
               `$this$getOrPut$iv`.put(`key$iv`, var8)
               var9 = var8
            } else {
               var9 = `value$iv`
            }

            var9 as ArrayList.add(tileCD)
            var10000 = true
         }

         return var10000
      }

      public fun addChannel(channelNumber: Int, tileCD: TileUYK43_CD) {
         Link11.access$getChannels$cp().put(Integer.valueOf(channelNumber), Link11Channel(tileCD))
         if (Link11.access$getWaiting$cp().containsKey(Integer.valueOf(channelNumber))) {
            val var10000: Any = Link11.access$getWaiting$cp().get(Integer.valueOf(channelNumber))
            if (var10000 == null) {
               Intrinsics.throwNpe()
            }

            val var4: java.util.Iterator = var10000 as ArrayList.iterator()

            while (var4.hasNext()) {
               val tile: TileUYK43_CD = var4.next() as TileUYK43_CD
               val var5: Link11Channel = Link11.access$getChannels$cp().get(Integer.valueOf(channelNumber)) as Link11Channel
               if (var5 != null) {
                  var5.joinChannel(tile)
               }

               tile.setLink11SettingForcibly(Link11Mode.Join, channelNumber)
            }

            Link11.access$getWaiting$cp().remove(Integer.valueOf(channelNumber))
         }
      }

      public fun getChannel(channelNumber: Int): Link11Channel? {
         return Link11.access$getChannels$cp().get(Integer.valueOf(channelNumber)) as Link11Channel
      }

      public fun removeChannel(channelNumber: Int, tileCD: TileUYK43_CD) {
         val channel: Link11Channel = this.getChannel(channelNumber)
         if (channel != null
            && Intrinsics.areEqual(channel.getMasterCD(), tileCD)) {
            channel.withdrawlAll(tileCD)
            Link11.access$getChannels$cp().remove(Integer.valueOf(channelNumber))
         }
      }
   }
```

## 简单方法（0个，getter/setter/短方法，折叠）
