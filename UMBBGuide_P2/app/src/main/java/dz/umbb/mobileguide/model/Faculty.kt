package dz.umbb.mobileguide.model

/**
 * Data model for a UMBB faculty — Part 2 version (English only).
 *
 * The Arabic fields, the list/grid toggle and the runtime language switch are all
 * added later in Part 6. Here the model stays minimal so the ListView lesson is
 * not cluttered with localization concerns.
 *
 * `imageRes` is an R.drawable.<name> integer — the picture shown on the card.
 * `specialties` is a simple List<String> joined with " • " for display.
 */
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
    /** Specialties joined as "A • B • C" for the card subtitle. */
    val specialtiesText: String get() = specialties.joinToString(" • ")
}
