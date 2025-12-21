package uz.app.launcher

import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.content.pm.ResolveInfo

class AppsRepository(private val context: Context) {

    fun loadLaunchableApps(): List<AppInfo> {
        val pm = context.packageManager

        val intent = Intent(Intent.ACTION_MAIN).apply {
            addCategory(Intent.CATEGORY_LAUNCHER)
        }

        val resolved: List<ResolveInfo> = pm.queryIntentActivities(intent, 0)

        return resolved
            .mapNotNull { ri ->
                val ai = ri.activityInfo ?: return@mapNotNull null
                val label = ri.loadLabel(pm)?.toString().orEmpty()
                val icon = ri.loadIcon(pm)
                val component = ComponentName(ai.packageName, ai.name)
                AppInfo(label = label, icon = icon, componentName = component)
            }
            .sortedBy { it.label.lowercase() }
    }
}