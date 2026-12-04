package dz.umbb.mobileguide.search

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.BaseAdapter
import android.widget.ImageView
import android.widget.TextView
import dz.umbb.mobileguide.R

class SearchAdapter(
    private val context: Context,
    private val onItemClick: (SearchEntry) -> Unit
) : BaseAdapter() {

    private val entries = mutableListOf<SearchEntry>()

    private val inflater = LayoutInflater.from(context)

    fun updateResults(newEntries: List<SearchEntry>) {
        entries.clear()
        entries.addAll(newEntries)

        notifyDataSetChanged()
    }

    override fun getCount(): Int = entries.size

    override fun getItem(position: Int): SearchEntry {
        return entries[position]
    }

    override fun getItemId(position: Int): Long {
        return entries[position].id.toLong()
    }

    override fun getView(
        position: Int,
        convertView: View?,
        parent: ViewGroup
    ): View {

        val row: View
        val holder: ViewHolder

        if (convertView == null) {

            row = inflater.inflate(
                R.layout.item_search,
                parent,
                false
            )

            holder = ViewHolder(
                row.findViewById(R.id.ivSearchImage),
                row.findViewById(R.id.tvSearchName),
                row.findViewById(R.id.tvSearchType),
                row.findViewById(R.id.tvSearchDescription)
            )

            row.tag = holder

        } else {
            row = convertView
            holder = row.tag as ViewHolder
        }

        val entry = getItem(position)

        holder.image.setImageResource(entry.imageRes)
        holder.name.text = entry.name
        holder.description.text = entry.description

        holder.type.text =
            if (entry.type == SearchEntry.Type.FACULTY) {
                context.getString(R.string.search_faculty)
            } else {
                context.getString(R.string.search_department) +
                        " • " + entry.facultyName
            }

        row.setOnClickListener {
            onItemClick(entry)
        }

        return row
    }

    private data class ViewHolder(
        val image: ImageView,
        val name: TextView,
        val type: TextView,
        val description: TextView
    )
}