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
                "+213 24 79 90 05", "a.daoui@univ-boumerdes.dz", 36.7565, 3.4758),
            Faculty(2, c.getString(R.string.fac2_name), c.getString(R.string.fac2_short), c.getString(R.string.fac2_desc), R.drawable.faculty_technology,
                listOf(c.getString(R.string.dep21_name), c.getString(R.string.dep28_name), c.getString(R.string.dep24_name), c.getString(R.string.dep27_name), c.getString(R.string.dep25_name), c.getString(R.string.dep23_name), c.getString(R.string.dep22_name), c.getString(R.string.dep26_name)),
                "+213 24 91 29 51", "mo.saidi@univ-boumerdes.dz", 36.7558, 3.4772),
            Faculty(3, c.getString(R.string.fac3_name), c.getString(R.string.fac3_short), c.getString(R.string.fac3_desc), R.drawable.faculty_hydrocarbons,
                listOf(c.getString(R.string.dep31_name), c.getString(R.string.dep33_name), c.getString(R.string.dep34_name), c.getString(R.string.dep35_name), c.getString(R.string.dep36_name), c.getString(R.string.dep32_name)),
                "+213 24 79 51 62", "bou.hamada@univ-boumerdes.dz", 36.757, 3.4745),
            Faculty(4, c.getString(R.string.fac4_name), c.getString(R.string.fac4_short), c.getString(R.string.fac4_desc), R.drawable.faculty_economics,
                listOf(c.getString(R.string.dep41_name), c.getString(R.string.dep42_name), c.getString(R.string.dep43_name)),
                "+213 24 79 52 57", "dorbaneahmed9@gmail.com", 36.755, 3.478),
            Faculty(5, c.getString(R.string.fac5_name), c.getString(R.string.fac5_short), c.getString(R.string.fac5_desc), R.drawable.faculty_law,
                listOf(c.getString(R.string.dep51_name), c.getString(R.string.dep52_name), c.getString(R.string.dep53_name)),
                "+213 24 74 55 11", "a.benseghier@univ-boumerdes.dz", 36.7548, 3.476),
            Faculty(6, c.getString(R.string.fac6_name), c.getString(R.string.fac6_short), c.getString(R.string.fac6_desc), R.drawable.faculty_letters,
                listOf(c.getString(R.string.dep61_name), c.getString(R.string.dep62_name), c.getString(R.string.dep63_name)),
                "+213 24 74 55 10", "n.oulebsir@univ-boumerdes.dz", 36.756, 3.479)
        )

        departments = arrayListOf(
            Department(11, 1, c.getString(R.string.dep11_name), c.getString(R.string.dep11_desc), R.drawable.faculty_sciences, "+213 24 79 90 18", "a.daoui@univ-boumerdes.dz", 36.7564, 3.476),
            Department(12, 1, c.getString(R.string.dep12_name), c.getString(R.string.dep12_desc), R.drawable.faculty_sciences, "+213 24 79 90 17", "a.daoui@univ-boumerdes.dz", 36.7563, 3.4761),
            Department(13, 1, c.getString(R.string.dep13_name), c.getString(R.string.dep13_desc), R.drawable.faculty_sciences, "+213 24 79 90 24", "a.daoui@univ-boumerdes.dz", 36.7562, 3.4762),
            Department(14, 1, c.getString(R.string.dep14_name), c.getString(R.string.dep14_desc), R.drawable.faculty_sciences, "+213 24 79 90 09", "a.daoui@univ-boumerdes.dz", 36.7566, 3.4759),
            Department(15, 1, c.getString(R.string.dep15_name), c.getString(R.string.dep15_desc), R.drawable.faculty_sciences, "+213 24 79 90 10", "a.daoui@univ-boumerdes.dz", 36.7561, 3.4763),
            Department(16, 1, c.getString(R.string.dep16_name), c.getString(R.string.dep16_desc), R.drawable.faculty_sciences, "+213 24 79 90 05", "a.daoui@univ-boumerdes.dz", 36.756, 3.4764),
            Department(21, 2, c.getString(R.string.dep21_name), c.getString(R.string.dep21_desc), R.drawable.faculty_technology, "+213 24 91 16 66", "mo.saidi@univ-boumerdes.dz", 36.7559, 3.4773),
            Department(22, 2, c.getString(R.string.dep22_name), c.getString(R.string.dep22_desc), R.drawable.faculty_technology, "+213 24 94 14 99", "mo.saidi@univ-boumerdes.dz", 36.7557, 3.4774),
            Department(23, 2, c.getString(R.string.dep23_name), c.getString(R.string.dep23_desc), R.drawable.faculty_technology, "+213 24 94 14 99", "mo.saidi@univ-boumerdes.dz", 36.7556, 3.4775),
            Department(24, 2, c.getString(R.string.dep24_name), c.getString(R.string.dep24_desc), R.drawable.faculty_technology, "+213 24 91 14 72", "mo.saidi@univ-boumerdes.dz", 36.7555, 3.4776),
            Department(25, 2, c.getString(R.string.dep25_name), c.getString(R.string.dep25_desc), R.drawable.faculty_technology, "+213 24 94 14 99", "mo.saidi@univ-boumerdes.dz", 36.7554, 3.4777),
            Department(26, 2, c.getString(R.string.dep26_name), c.getString(R.string.dep26_desc), R.drawable.faculty_technology, "+213 24 94 14 99", "mo.saidi@univ-boumerdes.dz", 36.7553, 3.4778),
            Department(27, 2, c.getString(R.string.dep27_name), c.getString(R.string.dep27_desc), R.drawable.faculty_technology, "+213 24 94 14 99", "mo.saidi@univ-boumerdes.dz", 36.7552, 3.4779),
            Department(28, 2, c.getString(R.string.dep28_name), c.getString(R.string.dep28_desc), R.drawable.faculty_technology, "+213 24 91 31 01", "mo.saidi@univ-boumerdes.dz", 36.7551, 3.478),
            Department(31, 3, c.getString(R.string.dep31_name), c.getString(R.string.dep31_desc), R.drawable.faculty_hydrocarbons, "+213 24 79 52 65", "bou.hamada@univ-boumerdes.dz", 36.7571, 3.4744),
            Department(32, 3, c.getString(R.string.dep32_name), c.getString(R.string.dep32_desc), R.drawable.faculty_hydrocarbons, "+213 24 79 52 08", "bou.hamada@univ-boumerdes.dz", 36.7569, 3.4746),
            Department(33, 3, c.getString(R.string.dep33_name), c.getString(R.string.dep33_desc), R.drawable.faculty_hydrocarbons, "+213 24 79 51 70", "bou.hamada@univ-boumerdes.dz", 36.7568, 3.4747),
            Department(34, 3, c.getString(R.string.dep34_name), c.getString(R.string.dep34_desc), R.drawable.faculty_hydrocarbons, "+213 24 79 55 66", "bou.hamada@univ-boumerdes.dz", 36.7567, 3.4748),
            Department(35, 3, c.getString(R.string.dep35_name), c.getString(R.string.dep35_desc), R.drawable.faculty_hydrocarbons, "+213 24 79 51 68", "bou.hamada@univ-boumerdes.dz", 36.7566, 3.4749),
            Department(36, 3, c.getString(R.string.dep36_name), c.getString(R.string.dep36_desc), R.drawable.faculty_hydrocarbons, "+213 24 79 52 67", "bou.hamada@univ-boumerdes.dz", 36.7565, 3.475),
            Department(41, 4, c.getString(R.string.dep41_name), c.getString(R.string.dep41_desc), R.drawable.faculty_economics, "+213 24 79 51 91", "dorbaneahmed9@gmail.com", 36.7551, 3.4781),
            Department(42, 4, c.getString(R.string.dep42_name), c.getString(R.string.dep42_desc), R.drawable.faculty_economics, "+213 24 79 51 44", "dorbaneahmed9@gmail.com", 36.7552, 3.4782),
            Department(43, 4, c.getString(R.string.dep43_name), c.getString(R.string.dep43_desc), R.drawable.faculty_economics, "+213 24 79 51 43", "dorbaneahmed9@gmail.com", 36.7553, 3.4783),
            Department(51, 5, c.getString(R.string.dep51_name), c.getString(R.string.dep51_desc), R.drawable.faculty_law, "+213 24 74 55 16", "a.benseghier@univ-boumerdes.dz", 36.7549, 3.4761),
            Department(52, 5, c.getString(R.string.dep52_name), c.getString(R.string.dep52_desc), R.drawable.faculty_law, "+213 24 74 55 13", "a.benseghier@univ-boumerdes.dz", 36.7547, 3.4762),
            Department(53, 5, c.getString(R.string.dep53_name), c.getString(R.string.dep53_desc), R.drawable.faculty_law, "+213 24 74 55 15", "a.benseghier@univ-boumerdes.dz", 36.7546, 3.4763),
            Department(61, 6, c.getString(R.string.dep61_name), c.getString(R.string.dep61_desc), R.drawable.faculty_letters, "+213 24 74 55 10", "n.oulebsir@univ-boumerdes.dz", 36.7561, 3.4791),
            Department(62, 6, c.getString(R.string.dep62_name), c.getString(R.string.dep62_desc), R.drawable.faculty_letters, "+213 24 74 55 10", "n.oulebsir@univ-boumerdes.dz", 36.7562, 3.4792),
            Department(63, 6, c.getString(R.string.dep63_name), c.getString(R.string.dep63_desc), R.drawable.faculty_letters, "+213 24 74 55 10", "n.oulebsir@univ-boumerdes.dz", 36.7563, 3.4793)
        )
    }

    fun getFaculty(id: Int): Faculty? = faculties.firstOrNull { it.id == id }
    fun getDepartment(id: Int): Department? = departments.firstOrNull { it.id == id }
    fun departmentsOf(facultyId: Int): ArrayList<Department> = ArrayList(departments.filter { it.facultyId == facultyId })
    fun facultyNameOf(department: Department): String = getFaculty(department.facultyId)?.name ?: ""
}
