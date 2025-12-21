package uz.app.launcher

import android.content.Context

class LauncherPrefs(context: Context) {
    private val sp = context.getSharedPreferences("launcher_prefs", Context.MODE_PRIVATE)

    var autoOpenAfterBoot: Boolean
        get() = sp.getBoolean("auto_open_after_boot", true)
        set(value) = sp.edit().putBoolean("auto_open_after_boot", value).apply()
}