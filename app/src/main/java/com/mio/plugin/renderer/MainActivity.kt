
package com.mio.plugin.renderer

import android.app.Activity
import android.os.Bundle
import android.widget.TextView

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(TextView(this).apply {
            text = """
                PanVK faux123 universal v2.1.0-beta-8 (beta test build)

                Hotfix for the Kraid compiler panics reported on beta-7.

                What changed since beta-7

                • Fixed Kraid register-allocator panics on loop-heavy shaders (#182, #183): Hoisted loop copies are now inserted before the preheader postlude instead of after it (opt_hoist_loop_copies.rs).

                • Fixed Kraid panic "Staging registers be registers" (encode_v9.rs:239, #181): Constant-to-memory spill copies now go through a temporary register before the store, and legalize_staging_src leaves fake staging sources (OpBlendCall.second_color) alone. Mali-G615 testers who hit the beta-7 crash, please retest!

                No knob or default changes since beta-7, so it is a drop-in upgrade.

                Optional overrides (panvk_env.txt)

                PANVK_BC_ASTC=4x4|8x8|off
                PANVK_BC_RAW=auto|keep|drop
                PANVK_BC_AFRC=0
                PAN_USE_KRAID=none

                PanVK-faux123-universal-v2.1.0-beta-8.adpkg.zip

                lib sha256: ece923fc4274
                zip sha256: 79f4865288db
                mesa: a433e041149a
            """.trimIndent()

            textSize = 14f
            setTextIsSelectable(true)
            setPadding(32, 32, 32, 32)
        })
    }
}
