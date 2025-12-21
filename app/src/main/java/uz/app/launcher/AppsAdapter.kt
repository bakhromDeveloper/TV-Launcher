package uz.app.launcher

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import uz.app.launcher.databinding.ItemAppBinding

class AppsAdapter(
    private val onClick: (AppInfo) -> Unit
) : RecyclerView.Adapter<AppsAdapter.VH>() {

    private val items = mutableListOf<AppInfo>()

    fun submit(list: List<AppInfo>) {
        items.clear()
        items.addAll(list)
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val binding = ItemAppBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return VH(binding, onClick)
    }

    override fun onBindViewHolder(holder: VH, position: Int) = holder.bind(items[position])
    override fun getItemCount(): Int = items.size

    class VH(
        private val binding: ItemAppBinding,
        private val onClick: (AppInfo) -> Unit
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(item: AppInfo) {
            binding.appIcon.setImageDrawable(item.icon)
            binding.appName.text = item.label

            binding.root.setOnClickListener { onClick(item) }

            binding.root.setOnFocusChangeListener { v, hasFocus ->
                if (hasFocus) v.scaleX = 1.03f.also { v.scaleY = it }
                else v.scaleX = 1f.also { v.scaleY = it }
            }
        }
    }
}