package dz.umbb.mobileguide.data

import android.content.Context
import dz.umbb.mobileguide.R
import dz.umbb.mobileguide.model.Department
import dz.umbb.mobileguide.model.Faculty

/**
 * Data source. Texts come from string resources, so call load(context)
 * (done in BaseActivity) to rebuild the lists in the current language.
 */
object UniversityData {

    var faculties: ArrayList<Faculty> = arrayListOf()
        private set
    var departments: ArrayList<Department> = arrayListOf()
        private set

    fun load(c: Context) {
        faculties = arrayListOf(
            Faculty(1, c.getString(R.string.fac1_name), c.getString(R.string.fac1_short), c.getString(R.string.fac1_desc), R.drawable.faculty_sciences,
                listOf(c.getString(R.string.dep11_name), c.getString(R.string.dep12_name), c.getString(R.string.dep13_name), c.getString(R.string.dep14_name), c.getString(R.string.dep15_name), c.getString(R.string.dep16_name)),
                "+213 24 81 81 01", "sciences@univ-boumerdes.dz", 36.7565, 3.4758),
            Faculty(2, c.getString(R.string.fac2_name), c.getString(R.string.fac2_short), c.getString(R.string.fac2_desc), R.drawable.faculty_technology,
                listOf(c.getString(R.string.dep21_name), c.getString(R.string.dep28_name), c.getString(R.string.dep24_name), c.getString(R.string.dep27_name), c.getString(R.string.dep25_name), c.getString(R.string.dep23_name), c.getString(R.string.dep22_name), c.getString(R.string.dep26_name)),
                "+213 24 81 82 02", "technology@univ-boumerdes.dz", 36.7558, 3.4772),
            Faculty(3, c.getString(R.string.fac3_name), c.getString(R.string.fac3_short), c.getString(R.string.fac3_desc), R.drawable.faculty_hydrocarbons,
                listOf(c.getString(R.string.dep31_name), c.getString(R.string.dep33_name), c.getString(R.string.dep34_name), c.getString(R.string.dep35_name), c.getString(R.string.dep36_name), c.getString(R.string.dep32_name)),
                "+213 24 81 83 03", "hydrocarbons@univ-boumerdes.dz", 36.757, 3.4745),
            Faculty(4, c.getString(R.string.fac4_name), c.getString(R.string.fac4_short), c.getString(R.string.fac4_desc), R.drawable.faculty_economics,
                listOf(c.getString(R.string.dep41_name), c.getString(R.string.dep42_name), c.getString(R.string.dep43_name)),
                "+213 24 81 84 04", "economics@univ-boumerdes.dz", 36.755, 3.478),
            Faculty(5, c.getString(R.string.fac5_name), c.getString(R.string.fac5_short), c.getString(R.string.fac5_desc), R.drawable.faculty_law,
                listOf(c.getString(R.string.dep51_name), c.getString(R.string.dep52_name), c.getString(R.string.dep53_name)),
                "+213 24 81 85 05", "law@univ-boumerdes.dz", 36.7548, 3.476),
            Faculty(6, c.getString(R.string.fac6_name), c.getString(R.string.fac6_short), c.getString(R.string.fac6_desc), R.drawable.faculty_letters,
                listOf(c.getString(R.string.dep61_name), c.getString(R.string.dep62_name), c.getString(R.string.dep63_name)),
                "+213 24 81 86 06", "letters@univ-boumerdes.dz", 36.756, 3.479)
        )

        departments = arrayListOf(
            Department(11, 1, c.getString(R.string.dep11_name), c.getString(R.string.dep11_desc), R.drawable.faculty_sciences, "+213 24 81 81 11", "maths@univ-boumerdes.dz", 36.7564, 3.476),
            Department(12, 1, c.getString(R.string.dep12_name), c.getString(R.string.dep12_desc), R.drawable.faculty_sciences, "+213 24 81 81 12", "physics@univ-boumerdes.dz", 36.7563, 3.4761),
            Department(13, 1, c.getString(R.string.dep13_name), c.getString(R.string.dep13_desc), R.drawable.faculty_sciences, "+213 24 81 81 13", "chemistry@univ-boumerdes.dz", 36.7562, 3.4762),
            Department(14, 1, c.getString(R.string.dep14_name), c.getString(R.string.dep14_desc), R.drawable.faculty_sciences, "+213 24 81 81 14", "info@univ-boumerdes.dz", 36.7566, 3.4759),
            Department(15, 1, c.getString(R.string.dep15_name), c.getString(R.string.dep15_desc), R.drawable.faculty_sciences, "+213 24 81 81 15", "biology@univ-boumerdes.dz", 36.7561, 3.4763),
            Department(16, 1, c.getString(R.string.dep16_name), c.getString(R.string.dep16_desc), R.drawable.faculty_sciences, "+213 24 81 81 16", "languages@univ-boumerdes.dz", 36.756, 3.4764),
            Department(21, 2, c.getString(R.string.dep21_name), c.getString(R.string.dep21_desc), R.drawable.faculty_technology, "+213 24 81 82 21", "process@univ-boumerdes.dz", 36.7559, 3.4773),
            Department(22, 2, c.getString(R.string.dep22_name), c.getString(R.string.dep22_desc), R.drawable.faculty_technology, "+213 24 81 82 22", "foodtech@univ-boumerdes.dz", 36.7557, 3.4774),
            Department(23, 2, c.getString(R.string.dep23_name), c.getString(R.string.dep23_desc), R.drawable.faculty_technology, "+213 24 81 82 23", "environment@univ-boumerdes.dz", 36.7556, 3.4775),
            Department(24, 2, c.getString(R.string.dep24_name), c.getString(R.string.dep24_desc), R.drawable.faculty_technology, "+213 24 81 82 24", "mechanical@univ-boumerdes.dz", 36.7555, 3.4776),
            Department(25, 2, c.getString(R.string.dep25_name), c.getString(R.string.dep25_desc), R.drawable.faculty_technology, "+213 24 81 82 25", "energetics@univ-boumerdes.dz", 36.7554, 3.4777),
            Department(26, 2, c.getString(R.string.dep26_name), c.getString(R.string.dep26_desc), R.drawable.faculty_technology, "+213 24 81 82 26", "maintenance@univ-boumerdes.dz", 36.7553, 3.4778),
            Department(27, 2, c.getString(R.string.dep27_name), c.getString(R.string.dep27_desc), R.drawable.faculty_technology, "+213 24 81 82 27", "materials@univ-boumerdes.dz", 36.7552, 3.4779),
            Department(28, 2, c.getString(R.string.dep28_name), c.getString(R.string.dep28_desc), R.drawable.faculty_technology, "+213 24 81 82 28", "civil@univ-boumerdes.dz", 36.7551, 3.478),
            Department(31, 3, c.getString(R.string.dep31_name), c.getString(R.string.dep31_desc), R.drawable.faculty_hydrocarbons, "+213 24 81 83 31", "chemeng@univ-boumerdes.dz", 36.7571, 3.4744),
            Department(32, 3, c.getString(R.string.dep32_name), c.getString(R.string.dep32_desc), R.drawable.faculty_hydrocarbons, "+213 24 81 83 32", "hcmarketing@univ-boumerdes.dz", 36.7569, 3.4746),
            Department(33, 3, c.getString(R.string.dep33_name), c.getString(R.string.dep33_desc), R.drawable.faculty_hydrocarbons, "+213 24 81 83 33", "automation@univ-boumerdes.dz", 36.7568, 3.4747),
            Department(34, 3, c.getString(R.string.dep34_name), c.getString(R.string.dep34_desc), R.drawable.faculty_hydrocarbons, "+213 24 81 83 34", "transport@univ-boumerdes.dz", 36.7567, 3.4748),
            Department(35, 3, c.getString(R.string.dep35_name), c.getString(R.string.dep35_desc), R.drawable.faculty_hydrocarbons, "+213 24 81 83 35", "mining@univ-boumerdes.dz", 36.7566, 3.4749),
            Department(36, 3, c.getString(R.string.dep36_name), c.getString(R.string.dep36_desc), R.drawable.faculty_hydrocarbons, "+213 24 81 83 36", "geophysics@univ-boumerdes.dz", 36.7565, 3.475),
            Department(41, 4, c.getString(R.string.dep41_name), c.getString(R.string.dep41_desc), R.drawable.faculty_economics, "+213 24 81 84 41", "economics.dpt@univ-boumerdes.dz", 36.7551, 3.4781),
            Department(42, 4, c.getString(R.string.dep42_name), c.getString(R.string.dep42_desc), R.drawable.faculty_economics, "+213 24 81 84 42", "commerce@univ-boumerdes.dz", 36.7552, 3.4782),
            Department(43, 4, c.getString(R.string.dep43_name), c.getString(R.string.dep43_desc), R.drawable.faculty_economics, "+213 24 81 84 43", "management@univ-boumerdes.dz", 36.7553, 3.4783),
            Department(51, 5, c.getString(R.string.dep51_name), c.getString(R.string.dep51_desc), R.drawable.faculty_law, "+213 24 81 85 51", "privatelaw@univ-boumerdes.dz", 36.7549, 3.4761),
            Department(52, 5, c.getString(R.string.dep52_name), c.getString(R.string.dep52_desc), R.drawable.faculty_law, "+213 24 81 85 52", "publiclaw@univ-boumerdes.dz", 36.7547, 3.4762),
            Department(53, 5, c.getString(R.string.dep53_name), c.getString(R.string.dep53_desc), R.drawable.faculty_law, "+213 24 81 85 53", "polsci@univ-boumerdes.dz", 36.7546, 3.4763),
            Department(61, 6, c.getString(R.string.dep61_name), c.getString(R.string.dep61_desc), R.drawable.faculty_letters, "+213 24 81 86 61", "english@univ-boumerdes.dz", 36.7561, 3.4791),
            Department(62, 6, c.getString(R.string.dep62_name), c.getString(R.string.dep62_desc), R.drawable.faculty_letters, "+213 24 81 86 62", "french@univ-boumerdes.dz", 36.7562, 3.4792),
            Department(63, 6, c.getString(R.string.dep63_name), c.getString(R.string.dep63_desc), R.drawable.faculty_letters, "+213 24 81 86 63", "arabic@univ-boumerdes.dz", 36.7563, 3.4793)
        )
    }

    fun getFaculty(id: Int): Faculty? = faculties.firstOrNull { it.id == id }
    fun getDepartment(id: Int): Department? = departments.firstOrNull { it.id == id }
    fun departmentsOf(facultyId: Int): ArrayList<Department> = ArrayList(departments.filter { it.facultyId == facultyId })
    fun facultyNameOf(department: Department): String = getFaculty(department.facultyId)?.name ?: ""
}
