// Stand-in for NativePHP's PHPBridge, used only by the hostCheck compile.
// Signatures copied from nativephp/mobile 4.9 resources/androidstudio/.../bridge/PHPBridge.kt.
package com.nativephp.mobile.bridge

import android.content.Context

class PHPBridge(private val context: Context) {
    companion object {
        fun bootRuntime(context: Context): Boolean = false

        fun runArtisan(context: Context, command: String): String? = null
    }
}
