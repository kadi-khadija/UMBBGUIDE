package dz.umbb.mobileguide.model


data class Faculty(
    val id: Int,
    val name: String,
    val shortDesc: String,
    val description: String,
    val imageRes: Int,
    val specialties: List<String>,
    val phone: String,
    val email: String,
    val lat: Double,
    val lng: Double
) {
    val specialtiesText: String get() = specialties.joinToString(" • ")
}
