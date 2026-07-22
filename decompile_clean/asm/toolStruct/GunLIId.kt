package com.gitlab.minecraft_defense_force.asm.toolStruct


public value class GunLIId {
   public final val id: Int

   override fun toString(): java.lang.String {
      GunLIId.toString-impl(this.id)
   }

   @JvmStatic
   public open fun toString(): String {
      return String.valueOf(`$this`)
   }

   @JvmStatic
   fun `constructor-impl`(id: Int): Int {
      id
   }

   @JvmStatic
   fun `hashCode-impl`(var0: Int): Int {
      var0
   }

   @JvmStatic
   fun `equals-impl`(var0: Int, var1: Any?): Boolean {
      var1 is GunLIId && var0 == var1 as GunLIId.unbox-impl()
   }

   @JvmStatic
   fun `equals-impl0`(p1: Int, p2: Int): Boolean {
      p1 == p2
   }

   public override fun hashCode(): Int {
      return GunLIId.hashCode-impl(this.id)
   }

   public override operator fun equals(other: Any?): Boolean {
      return GunLIId.equals-impl(this.id, var1)
   }
}
