# 精读材料: MissileType
> 源文件: asm/enums/MissileType.kt  总行数: 365

## 类声明
```
public abstract class MissileType {
@NotNull
private final String guiString;
private final int memberID;
@JvmField
@Nullable
public static final LaunchableMissileType NONE;
@JvmField
```

## 算法密集方法（1个，建议逐行精读）

### `public final MissileType getCanister(@Nullable MissileType type) {`  (行 324-349, 26行)
```kotlin
        public final MissileType getCanister(@Nullable MissileType type) {
            MissileType missileType;
            MissileType missileType2 = type;
            if (Intrinsics.areEqual(missileType2, SM2) != false || Intrinsics.areEqual(missileType2, CANI13) != false) {
                missileType = CANI13;
            } else if (Intrinsics.areEqual(missileType2, TcTM) != false || Intrinsics.areEqual(missileType2, CANI14) != false) {
                missileType = CANI14;
            } else if (Intrinsics.areEqual(missileType2, VLA) != false || Intrinsics.areEqual(missileType2, CANI15) != false) {
                missileType = CANI15;
            } else if (Intrinsics.areEqual(missileType2, ESSM) != false || Intrinsics.areEqual(missileType2, CANI25) != false) {
                missileType = CANI25;
            } else if (Intrinsics.areEqual(missileType2, SRBOC) != false || Intrinsics.areEqual(missileType2, CANI214) != false) {
                missileType = CANI214;
            } else if (Intrinsics.areEqual(missileType2, SM3) != false || Intrinsics.areEqual(missileType2, CANI21) != false) {
                missileType = CANI21;
            } else if (Intrinsics.areEqual(missileType2, SM2Block4) != false || Intrinsics.areEqual(missileType2, CANI13) != false) {
                missileType = CANI13;
            } else if (Intrinsics.areEqual(missileType2, NONE) != false) {
                missileType = NONE;
            } else {
                CallSite callSite = ((Object)((Object)new StringBuilder().append(type)).append(" 's Canister isn't set!")).toString();
                boolean bl = false;
                throw (Throwable)new IllegalStateException((String)((Object)callSite.toString()));
            }
            return missileType;
        }
```

## 简单方法（33个，getter/setter/短方法，折叠）
- `public String toString() {` (行134)
- `public final String getGuiString() {` (行139)
- `public final int getMemberID() {` (行143)
- `private MissileType(String guiString, int memberID) {` (行147)
- `public /* synthetic */ MissileType(String guiString, int memberID, DefaultConstructorMarker $constructor_marker) {` (行175)
- `public static final /* synthetic */ List access$getValues$cp() {` (行179)
- `public static final /* synthetic */ Lazy access$getMissiles$cp() {` (行183)
- `public static final /* synthetic */ Lazy access$getMissilesMaximalFlightLong$cp() {` (行187)
- `public static final /* synthetic */ Lazy access$getMissilesMinimalFlightLong$cp() {` (行191)
- `public static final /* synthetic */ Lazy access$getMissilesMinimalFlightLongSquared$cp() {` (行195)
- `public static final /* synthetic */ ImmutableBiMap access$getMissileItemTypes$cp() {` (行199)
- `public static final List<LaunchableMissileType> getMissiles() {` (行204)
- `public static final double getMissilesMaximalFlightLong() {` (行208)
- `public static final double getMissilesMinimalFlightLong() {` (行212)
- `public static final double getMissilesMinimalFlightLongSquared() {` (行216)
- `public static final MissileType getType(int ordinal) {` (行222)
- `public static final MissileType getType(@NotNull Item item) {` (行228)
- `public static final MissileType getCanister(@Nullable MissileType type) {` (行234)
- `public static final boolean isNotCanister(@Nullable MissileType type) {` (行239)
- `public final List<MissileType> getValues() {` (行246)
- `public static /* synthetic */ void missiles$annotations() {` (行251)
- `public final List<LaunchableMissileType> getMissiles() {` (行255)
- `public static /* synthetic */ void missilesMaximalFlightLong$annotations() {` (行264)
- `public final double getMissilesMaximalFlightLong() {` (行267)
- `public static /* synthetic */ void missilesMinimalFlightLong$annotations() {` (行276)
- `public final double getMissilesMinimalFlightLong() {` (行279)
- `public static /* synthetic */ void missilesMinimalFlightLongSquared$annotations() {` (行288)
- `public final double getMissilesMinimalFlightLongSquared() {` (行291)
- `public final MissileType getType(int ordinal) {` (行301)
- `public final MissileType getType(@NotNull Item item) {` (行313)
- `public final boolean isNotCanister(@Nullable MissileType type) {` (行352)
- `private Companion() {` (行357)
- `public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {` (行360)
