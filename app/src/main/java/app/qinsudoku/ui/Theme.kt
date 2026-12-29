package app.qinsudoku.ui

import android.content.Context
import android.graphics.Typeface

/** The shared stesweo look: SF Pro on pitch black. Colours live in res/values-night. */
object Theme {
    var regular: Typeface = Typeface.DEFAULT
        private set
    var bold: Typeface = Typeface.DEFAULT_BOLD
        private set
    private var loaded = false

    fun init(context: Context) {
        if (loaded) return
        val assets = context.applicationContext.assets
        regular = Typeface.createFromAsset(assets, "sf_medium.otf")
        bold = Typeface.createFromAsset(assets, "sf_bold.otf")
        loaded = true
    }
}
