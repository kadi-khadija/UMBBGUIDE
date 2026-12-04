package dz.umbb.mobileguide.search

data class SearchEntry(
    val id: Int,
    val name: String,
    val description: String,
    val imageRes: Int,
    val type: Type,
    val facultyId: Int? = null,
    val facultyName: String = ""
) {
    enum class Type {
        FACULTY,
        DEPARTMENT
    }
}