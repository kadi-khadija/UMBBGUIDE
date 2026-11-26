package dz.umbb.mobileguide.adapter

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.BaseAdapter
import android.widget.ImageView
import android.widget.TextView
import dz.umbb.mobileguide.R
import dz.umbb.mobileguide.model.Faculty

/**
 * FacultyAdapter — implements the four required methods getCount/getItem/
 * getItemId/getView. It builds each row from item_faculty.xml.
 */
class FacultyAdapter(
    private val context: Context,
    private val data: ArrayList<Faculty>,
    private val onClick: (Faculty) -> Unit
) : BaseAdapter() {

    override fun getCount(): Int = data.size
    override fun getItem(position: Int): Faculty = data[position]
    override fun getItemId(position: Int): Long = position.toLong()

    override fun getView(position: Int, convertView: View?, parent: ViewGroup?): View {
        val holder: FacultyViewHolder
        val view: View
        if (convertView == null) {
            view = LayoutInflater.from(context).inflate(R.layout.item_faculty, parent, false)
            holder = FacultyViewHolder(view)
            view.tag = holder
        } else {
            view = convertView
            holder = view.tag as FacultyViewHolder
        }
        val faculty = getItem(position)
        holder.image.setImageResource(faculty.imageRes)
        holder.name.text = faculty.name
        holder.desc.text = faculty.shortDesc
        holder.spec.text = faculty.specialtiesText
        view.setOnClickListener { onClick(faculty) }
        return view
    }

    private class FacultyViewHolder(view: View) {
        val image: ImageView = view.findViewById(R.id.ivFacultyImage)
        val name: TextView = view.findViewById(R.id.tvFacultyName)
        val desc: TextView = view.findViewById(R.id.tvFacultyDesc)
        val spec: TextView = view.findViewById(R.id.tvFacultySpec)
    }
}
