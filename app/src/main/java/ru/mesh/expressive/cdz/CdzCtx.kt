// language: Kotlin, file: CdzCtx.kt
package ru.mesh.expressive.cdz

import android.content.Context

/** Хранит состояние решателя внутри форка mesh_expressive. */
class CdzCtx private constructor(private val ctx: Context) {
    val cfg by lazy { Config(ctx.applicationContext) }
    val log by lazy { LogStore(ctx.applicationContext) }
    val engine by lazy { SolverEngine(ctx.applicationContext, cfg, log) }

    companion object {
        @Volatile
        private var instance: CdzCtx? = null

        fun of(ctx: Context): CdzCtx =
            instance ?: synchronized(this) {
                instance ?: CdzCtx(ctx).also { instance = it }
            }
    }
}
