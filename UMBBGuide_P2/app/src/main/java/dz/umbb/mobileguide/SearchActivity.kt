package dz.umbb.mobileguide

import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.MenuItem
import android.view.View
import android.widget.EditText
import android.widget.ListView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import dz.umbb.mobileguide.data.UniversityData
import dz.umbb.mobileguide.search.SearchAdapter
import dz.umbb.mobileguide.search.SearchEntry
import java.util.Locale

class SearchActivity : AppCompatActivity() {

    private lateinit var searchAdapter: SearchAdapter
    private lateinit var emptyMessage: TextView

    private val allEntries: List<SearchEntry> by lazy {

        val facultyEntries = UniversityData.faculties.map { faculty ->

            SearchEntry(
                id = faculty.id,
                name = faculty.name,
                description = faculty.shortDesc,
                imageRes = faculty.imageRes,
                type = SearchEntry.Type.FACULTY
            )
        }

        val departmentEntries = UniversityData.departments.map { department ->

            SearchEntry(
                id = department.id,
                name = department.name,
                description = department.description,
                imageRes = department.imageRes,
                type = SearchEntry.Type.DEPARTMENT,
                facultyId = department.facultyId,
                facultyName = UniversityData.facultyNameOf(department)
            )
        }

        facultyEntries + departmentEntries
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_search)

        val toolbar =
            findViewById<Toolbar>(R.id.toolbarSearch)

        setSupportActionBar(toolbar)

        supportActionBar?.title =
            getString(R.string.search_title)

        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        val searchInput =
            findViewById<EditText>(R.id.etSearch)

        val resultsList =
            findViewById<ListView>(R.id.lvSearchResults)

        emptyMessage =
            findViewById(R.id.tvSearchEmpty)

        searchAdapter = SearchAdapter(this) { entry ->
            openResult(entry)
        }

        resultsList.adapter = searchAdapter

        // Display all entries initially
        searchAdapter.updateResults(allEntries)

        updateEmptyMessage(allEntries.size)

        searchInput.addTextChangedListener(
            object : TextWatcher {

                override fun beforeTextChanged(
                    s: CharSequence?,
                    start: Int,
                    count: Int,
                    after: Int
                ) {
                }

                override fun onTextChanged(
                    s: CharSequence?,
                    start: Int,
                    before: Int,
                    count: Int
                ) {
                    filterResults(s?.toString().orEmpty())
                }

                override fun afterTextChanged(
                    s: Editable?
                ) {
                }
            }
        )
    }

    private fun filterResults(query: String) {

        val normalizedQuery =
            query.trim().lowercase(Locale.ROOT)

        val filteredEntries =
            if (normalizedQuery.isEmpty()) {

                allEntries

            } else {

                allEntries.filter { entry ->

                    entry.name.lowercase(Locale.ROOT)
                        .contains(normalizedQuery) ||

                            entry.description.lowercase(Locale.ROOT)
                                .contains(normalizedQuery) ||

                            entry.facultyName.lowercase(Locale.ROOT)
                                .contains(normalizedQuery)
                }
            }

        searchAdapter.updateResults(filteredEntries)

        updateEmptyMessage(filteredEntries.size)
    }

    private fun updateEmptyMessage(resultCount: Int) {

        emptyMessage.visibility =
            if (resultCount == 0) {
                View.VISIBLE
            } else {
                View.GONE
            }
    }

    private fun openResult(entry: SearchEntry) {

        when (entry.type) {

            SearchEntry.Type.FACULTY -> {

                val intent = Intent(
                    this,
                    DepartmentsActivity::class.java
                )

                intent.putExtra(
                    FacultiesActivity.EXTRA_FACULTY_ID,
                    entry.id
                )

                startActivity(intent)
            }

            SearchEntry.Type.DEPARTMENT -> {

                val intent = Intent(
                    this,
                    DetailActivity::class.java
                )

                intent.putExtra(
                    DetailActivity.EXTRA_TYPE,
                    DetailActivity.TYPE_DEPARTMENT
                )

                intent.putExtra(
                    DetailActivity.EXTRA_ID,
                    entry.id
                )

                startActivity(intent)
            }
        }
    }

    override fun onOptionsItemSelected(
        item: MenuItem
    ): Boolean {

        if (item.itemId == android.R.id.home) {
            finish()
            return true
        }

        return super.onOptionsItemSelected(item)
    }
}