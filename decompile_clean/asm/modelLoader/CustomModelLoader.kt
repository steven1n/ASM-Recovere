package com.gitlab.minecraft_defense_force.asm.modelLoader

import com.gitlab.minecraft_defense_force.asm.toolStruct.IParallelModelLoad
import java.util.ArrayList
import java.util.concurrent.ExecutorService
import java.util.concurrent.Executors
import java.util.concurrent.TimeUnit
import kotlin.jvm.internal.Intrinsics
import net.minecraftforge.client.model.AdvancedModelLoader

public object CustomModelLoader {
   @JvmStatic
   public CustomModelLoader INSTANCE = CustomModelLoader();

   public fun init() {
      AdvancedModelLoader.registerModelHandler(MqoModelLoader())
   }

   @JvmStatic
   public fun parallelLoadModels(listparallelLoad: ArrayList<IParallelModelLoad>) {
      val es: ExecutorService = Executors.newFixedThreadPool(Runtime.getRuntime().availableProcessors())

      try {
         val e: java.util.Iterator = listparallelLoad.iterator()

         while (e.hasNext()) {
            val ex: IParallelModelLoad = e.next() as IParallelModelLoad
            es.execute({
               specialRenderer.loadModel()
            })
         }
      } finally {
         es.shutdown()

         try {
            es.awaitTermination(1L, TimeUnit.MINUTES)
         } catch (var7: InterruptedException) {
            throw RuntimeException("error while loading models", var7) as java.lang.Throwable
         }
      }
   }
}
