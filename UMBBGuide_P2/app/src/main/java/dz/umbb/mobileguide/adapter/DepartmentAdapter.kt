package dz.umbb.mobileguide.adapter

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.BaseAdapter
import android.widget.ImageView
import android.widget.TextView
import dz.umbb.mobileguide.R
import dz.umbb.mobileguide.model.Department


class DepartmentAdapter(
    private val context: Context,
    private val data: ArrayList<Department>,
    private val onClick: (Department) -> Unit
) : BaseAdapter() {

    override fun getCount(): Int = data.size
    override fun getItem(position: Int): Department = data[position]

    override fun getItemId(position: Int): Long = position.toLong()

    override fun getView(position: Int, convertView: View?, parent: ViewGroup?): View {
        val holder: DepartmentViewHolder
        val view: View
        if (convertView == null) {

            view = LayoutInflater.from(context).inflate(R.layout.item_department, parent, false)
            holder = DepartmentViewHolder(view)
            view.tag = holder
        } else {
            view = convertView
            holder = view.tag as DepartmentViewHolder
        }
        val dept = getItem(position)
        holder.image.setImageResource(dept.imageRes)
        holder.name.text = dept.name
        holder.desc.text = dept.description
        view.setOnClickListener { onClick(dept) }
        return view
    }

    private class DepartmentViewHolder(view: View) {
        val image: ImageView = view.findViewById(R.id.ivDeptImage)
        val name: TextView = view.findViewById(R.id.tvDeptName)
        val desc: TextView = view.findViewById(R.id.tvDeptDesc)
    }
}
