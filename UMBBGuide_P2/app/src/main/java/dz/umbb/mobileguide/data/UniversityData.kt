package dz.umbb.mobileguide.data

import dz.umbb.mobileguide.R
import dz.umbb.mobileguide.model.Faculty

/**
 * here holding only the faculties ArrayList
 */
object UniversityData {

    val faculties: ArrayList<Faculty> = arrayListOf(
        Faculty(
            id = 1,
            name = "Faculty of Sciences",
            shortDesc = "Mathematics, Physics, Chemistry, Computer Science, Biology",
            description = "The Faculty of Sciences is the historical core of UMBB. It hosts the departments of Computer Science, Mathematics, Physics, Chemistry and Biology, and trains students from the first year of the common core up to doctoral studies. Research laboratories cover pure and applied mathematics, materials physics, organic chemistry and bioinformatics.",
            imageRes = R.drawable.faculty_sciences,
            specialties = listOf("Mathematics", "Physics", "Chemistry", "Computer Science", "Biology"),
            phone = "+21324818101",
            email = "sciences@univ-boumerdes.dz",
            lat = 36.7565,
            lng = 3.4758
        ),
        Faculty(
            id = 2,
            name = "Faculty of Technology",
            shortDesc = "Mechanical, Civil, Electrical and Industrial Process Engineering",
            description = "The Faculty of Technology trains engineers in eight fields, including mechanical, civil, electrical and industrial process engineering. It maintains close links with the industrial zone of Boumerdès and offers internships in hydrocarbon and petrochemical companies.",
            imageRes = R.drawable.faculty_technology,
            specialties = listOf("Mechanical Engineering", "Civil Engineering", "Electrical Engineering", "Industrial Process Engineering"),
            phone = "+21324818202",
            email = "technology@univ-boumerdes.dz",
            lat = 36.7558,
            lng = 3.4772
        ),
        Faculty(
            id = 3,
            name = "Faculty of Hydrocarbons and Chemistry",
            shortDesc = "Petroleum Engineering, Chemical Engineering, Refining & Petrochemistry",
            description = "A faculty unique to the Boumerdès region, specialized in the hydrocarbon chain. It covers petroleum engineering, chemical engineering, refining and petrochemistry, and benefits from proximity to the Sonatrach and Arzew/Skikda industrial complexes.",
            imageRes = R.drawable.faculty_hydrocarbons,
            specialties = listOf("Petroleum Engineering", "Chemical Engineering", "Refining & Petrochemistry"),
            phone = "+21324818303",
            email = "hydrocarbons@univ-boumerdes.dz",
            lat = 36.7570,
            lng = 3.4745
        ),
        Faculty(
            id = 4,
            name = "Faculty of Economics and Management",
            shortDesc = "Economics, Management, Commercial Sciences",
            description = "The Faculty of Economics and Management offers licences and magisters in economics, management and commercial sciences. It hosts a business incubator and runs applied research on the Algerian economy and on corporate governance.",
            imageRes = R.drawable.faculty_economics,
            specialties = listOf("Economics", "Management", "Commercial Sciences"),
            phone = "+21324818404",
            email = "economics@univ-boumerdes.dz",
            lat = 36.7550,
            lng = 3.4780
        ),
        Faculty(
            id = 5,
            name = "Faculty of Law and Political Sciences",
            shortDesc = "Public Law, Private Law, Political Science",
            description = "The Faculty of Law and Political Sciences trains jurists and political scientists in public law, private law and political science. It organizes moot courts and maintains partnerships with courts and law firms of the wilaya.",
            imageRes = R.drawable.faculty_law,
            specialties = listOf("Public Law", "Private Law", "Political Science"),
            phone = "+21324818505",
            email = "law@univ-boumerdes.dz",
            lat = 36.7548,
            lng = 3.4760
        ),
        Faculty(
            id = 6,
            name = "Faculty of Letters and Languages",
            shortDesc = "English, French, Arabic Language & Literature",
            description = "The Faculty of Letters and Languages covers English, French and Arabic language and literature. It hosts a translation research laboratory and a language resource center open to all students of the university.",
            imageRes = R.drawable.faculty_letters,
            specialties = listOf("English", "French", "Arabic Language & Literature"),
            phone = "+21324818606",
            email = "letters@univ-boumerdes.dz",
            lat = 36.7560,
            lng = 3.4790
        )
    )

    fun getFaculty(id: Int): Faculty? = faculties.firstOrNull { it.id == id }
}
