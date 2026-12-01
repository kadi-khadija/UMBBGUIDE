package dz.umbb.mobileguide.model

data class Department(
    val id: Int,
    val facultyId: Int,
    val name: String,
    val description: String,
    val imageRes: Int,
    val phone: String,
    val email: String,
    val lat: Double,
    val lng: Double
)
