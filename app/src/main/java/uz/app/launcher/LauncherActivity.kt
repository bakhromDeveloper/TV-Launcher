package uz.app.launcher

import android.content.Intent
import android.os.Bundle
import android.util.Log
import androidx.appcompat.app.AppCompatActivity
import uz.app.launcher.databinding.ActivityLauncherBinding

class LauncherActivity : AppCompatActivity() {
    private lateinit var binding: ActivityLauncherBinding
    private lateinit var adapter: AppsAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityLauncherBinding.inflate(layoutInflater)
        setContentView(binding.root)

        adapter = AppsAdapter { app ->
            val launchIntent = Intent(Intent.ACTION_MAIN).apply {
                addCategory(Intent.CATEGORY_LAUNCHER)
                component = app.componentName
                addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            }
            try {
                startActivity(launchIntent)
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }

        binding.appsRecycler.adapter = adapter
        binding.appsRecycler.setHasFixedSize(true)

        loadApps()
    }

    override fun onResume() {
        super.onResume()
        loadApps()
    }

    private fun loadApps() {
        val apps = AppsRepository(this).loadLaunchableApps()

        Log.d("LAUNCHER", "Apps count = ${apps.size}")
        adapter.submit(apps)
        binding.appsRecycler.post {
            binding.appsRecycler.findViewHolderForAdapterPosition(0)?.itemView?.requestFocus()
        }
    }
}