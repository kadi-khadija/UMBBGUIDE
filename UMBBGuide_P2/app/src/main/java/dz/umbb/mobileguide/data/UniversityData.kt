package dz.umbb.mobileguide.data

import dz.umbb.mobileguide.R
import dz.umbb.mobileguide.model.Department
import dz.umbb.mobileguide.model.Faculty

object UniversityData {

    val faculties: ArrayList<Faculty> = arrayListOf(
        Faculty(
            1, "Faculty of Sciences",
            "Mathematics, Physics, Chemistry, Computer Science, Biology, Foreign Languages",
            "The Faculty of Sciences is the historical core of UMBB. It hosts six departments — Mathematics, Physics, Chemistry, Computer Science, Biology and Foreign Languages — and trains students from the first year of the common core up to doctoral studies. Its research laboratories cover pure and applied mathematics, materials physics, organic chemistry and bioinformatics.",
            R.drawable.faculty_sciences,
            listOf("Mathematics", "Physics", "Chemistry", "Computer Science", "Biology", "Foreign Languages"),
            "+213 24 81 81 01", "sciences@univ-boumerdes.dz", 36.7565, 3.4758
        ),
        Faculty(
            2, "Faculty of Technology",
            "Industrial Process, Civil, Mechanical, Materials, Energetics, Environmental, Food, Industrial Maintenance",
            "The Faculty of Technology trains engineers in eight fields: industrial process engineering, civil engineering, mechanical engineering, materials engineering, energetics, environmental engineering, food technology and industrial maintenance. It maintains close links with the industrial zone of Boumerdès and offers internships in the region's hydrocarbon and petrochemical companies.",
            R.drawable.faculty_technology,
            listOf("Industrial Process Engineering", "Civil Engineering", "Mechanical Engineering", "Materials Engineering", "Energetics", "Environmental Engineering", "Food Technology", "Industrial Maintenance"),
            "+213 24 81 82 02", "technology@univ-boumerdes.dz", 36.7558, 3.4772
        ),
        Faculty(
            3, "Faculty of Hydrocarbons and Chemistry",
            "Process Engineering, Automation, Transport, Mining, Geophysics, Economics & Marketing",
            "A faculty unique to the Boumerdès region, specialized in the whole hydrocarbon and chemistry chain. Its six departments cover the path from field exploration to product marketing: chemical and pharmaceutical process engineering, industrial process automation, hydrocarbon transport and equipment, mining and petroleum deposits, geophysics, and hydrocarbon economics and marketing. It benefits from proximity to the Sonatrach industrial complex.",
            R.drawable.faculty_hydrocarbons,
            listOf("Chemical and Pharmaceutical Process Engineering", "Industrial Process Automation", "Hydrocarbon Transport and Equipment", "Mining and Petroleum Deposits", "Geophysics", "Hydrocarbon Economics and Marketing"),
            "+213 24 81 83 03", "hydrocarbons@univ-boumerdes.dz", 36.7570, 3.4745
        ),
        Faculty(
            4, "Faculty of Economics, Commerce and Management Sciences",
            "Economics, Commercial Sciences, Management Sciences",
            "The Faculty of Economics, Commerce and Management Sciences offers licences and master's degrees in economics, commercial sciences and management sciences. It hosts a business incubator and runs applied research on the Algerian economy, corporate governance and entrepreneurship.",
            R.drawable.faculty_economics,
            listOf("Economics", "Commercial Sciences", "Management Sciences"),
            "+213 24 81 84 04", "economics@univ-boumerdes.dz", 36.7550, 3.4780
        ),
        Faculty(
            5, "Faculty of Law and Political Sciences",
            "Private Law, Public Law, Political Science",
            "The Faculty of Law and Political Sciences trains jurists and political scientists across its three departments: private law, public law and political science. It organizes moot courts and maintains partnerships with the courts and law firms of the wilaya.",
            R.drawable.faculty_law,
            listOf("Private Law", "Public Law", "Political Science"),
            "+213 24 81 85 05", "law@univ-boumerdes.dz", 36.7548, 3.4760
        ),
        Faculty(
            6, "Faculty of Letters and Languages",
            "English, French, Arabic Language & Literature",
            "The Faculty of Letters and Languages covers English, French and Arabic language and literature. It hosts a translation research laboratory and a language resource center open to all students of the university.",
            R.drawable.faculty_letters,
            listOf("English", "French", "Arabic Language & Literature"),
            "+213 24 81 86 06", "letters@univ-boumerdes.dz", 36.7560, 3.4790
        )
    )

    val departments: ArrayList<Department> = arrayListOf(

        Department(11, 1, "Mathematics", "Pure and applied mathematics: analysis, algebra, modelling and numerical methods.", R.drawable.faculty_sciences, "+213 24 81 81 11", "maths@univ-boumerdes.dz", 36.7564, 3.4760),
        Department(12, 1, "Physics", "Materials physics, electronics, optics and energy.", R.drawable.faculty_sciences, "+213 24 81 81 12", "physics@univ-boumerdes.dz", 36.7563, 3.4761),
        Department(13, 1, "Chemistry", "Organic, inorganic and analytical chemistry.", R.drawable.faculty_sciences, "+213 24 81 81 13", "chemistry@univ-boumerdes.dz", 36.7562, 3.4762),
        Department(14, 1, "Computer Science", "Programming, algorithms, databases, networks and software engineering.", R.drawable.faculty_sciences, "+213 24 81 81 14", "info@univ-boumerdes.dz", 36.7566, 3.4759),
        Department(15, 1, "Biology", "Cellular biology, microbiology, biochemistry and ecology.", R.drawable.faculty_sciences, "+213 24 81 81 15", "biology@univ-boumerdes.dz", 36.7561, 3.4763),
        Department(16, 1, "Foreign Languages", "English and French for specific and academic purposes.", R.drawable.faculty_sciences, "+213 24 81 81 16", "languages@univ-boumerdes.dz", 36.7560, 3.4764),

        Department(21, 2, "Industrial Process Engineering", "Process control, industrial safety and plant optimisation.", R.drawable.faculty_technology, "+213 24 81 82 21", "process@univ-boumerdes.dz", 36.7559, 3.4773),
        Department(22, 2, "Food Technology", "Food processing, quality control and food safety engineering.", R.drawable.faculty_technology, "+213 24 81 82 22", "foodtech@univ-boumerdes.dz", 36.7557, 3.4774),
        Department(23, 2, "Environmental Engineering", "Water treatment, pollution control and environmental management.", R.drawable.faculty_technology, "+213 24 81 82 23", "environment@univ-boumerdes.dz", 36.7556, 3.4775),
        Department(24, 2, "Mechanical Engineering", "Design, manufacturing, mechanics of materials and CAD.", R.drawable.faculty_technology, "+213 24 81 82 24", "mechanical@univ-boumerdes.dz", 36.7555, 3.4776),
        Department(25, 2, "Energetics", "Energy conversion, thermodynamics and power systems.", R.drawable.faculty_technology, "+213 24 81 82 25", "energetics@univ-boumerdes.dz", 36.7554, 3.4777),
        Department(26, 2, "Industrial Maintenance", "Equipment reliability, maintenance engineering and diagnostics.", R.drawable.faculty_technology, "+213 24 81 82 26", "maintenance@univ-boumerdes.dz", 36.7553, 3.4778),
        Department(27, 2, "Materials Engineering", "Metallic, polymeric and composite materials and characterization.", R.drawable.faculty_technology, "+213 24 81 82 27", "materials@univ-boumerdes.dz", 36.7552, 3.4779),
        Department(28, 2, "Civil Engineering", "Structures, geotechnics, construction and public works.", R.drawable.faculty_technology, "+213 24 81 82 28", "civil@univ-boumerdes.dz", 36.7551, 3.4780),

        Department(31, 3, "Chemical and Pharmaceutical Process Engineering", "Transfer phenomena, separations, reactor design and pharmaceutical processes.", R.drawable.faculty_hydrocarbons, "+213 24 81 83 31", "chemeng@univ-boumerdes.dz", 36.7571, 3.4744),
        Department(32, 3, "Hydrocarbon Economics and Marketing", "Energy economics, petroleum markets and hydrocarbon marketing.", R.drawable.faculty_hydrocarbons, "+213 24 81 83 32", "hcmarketing@univ-boumerdes.dz", 36.7569, 3.4746),
        Department(33, 3, "Industrial Process Automation", "Instrumentation, control systems and plant automation.", R.drawable.faculty_hydrocarbons, "+213 24 81 83 33", "automation@univ-boumerdes.dz", 36.7568, 3.4747),
        Department(34, 3, "Hydrocarbon Transport and Equipment", "Pipeline transport, pumping and process equipment.", R.drawable.faculty_hydrocarbons, "+213 24 81 83 34", "transport@univ-boumerdes.dz", 36.7567, 3.4748),
        Department(35, 3, "Mining and Petroleum Deposits", "Exploration, drilling, reservoir engineering and production.", R.drawable.faculty_hydrocarbons, "+213 24 81 83 35", "mining@univ-boumerdes.dz", 36.7566, 3.4749),
        Department(36, 3, "Geophysics", "Seismic methods, well logging and subsurface modeling.", R.drawable.faculty_hydrocarbons, "+213 24 81 83 36", "geophysics@univ-boumerdes.dz", 36.7565, 3.4750),

        Department(41, 4, "Economics", "Microeconomics, macroeconomics and monetary economics.", R.drawable.faculty_economics, "+213 24 81 84 41", "economics.dpt@univ-boumerdes.dz", 36.7551, 3.4781),
        Department(42, 4, "Commercial Sciences", "Marketing, international trade and distribution.", R.drawable.faculty_economics, "+213 24 81 84 42", "commerce@univ-boumerdes.dz", 36.7552, 3.4782),
        Department(43, 4, "Management Sciences", "Financial, human-resource and strategic management.", R.drawable.faculty_economics, "+213 24 81 84 43", "management@univ-boumerdes.dz", 36.7553, 3.4783),

        Department(51, 5, "Private Law", "Civil, commercial and social law.", R.drawable.faculty_law, "+213 24 81 85 51", "privatelaw@univ-boumerdes.dz", 36.7549, 3.4761),
        Department(52, 5, "Public Law", "Administrative, constitutional and international public law.", R.drawable.faculty_law, "+213 24 81 85 52", "publiclaw@univ-boumerdes.dz", 36.7547, 3.4762),
        Department(53, 5, "Political Science", "Political institutions, international relations and public policy.", R.drawable.faculty_law, "+213 24 81 85 53", "polsci@univ-boumerdes.dz", 36.7546, 3.4763),

        Department(61, 6, "English", "English language, literature, linguistics and translation.", R.drawable.faculty_letters, "+213 24 81 86 61", "english@univ-boumerdes.dz", 36.7561, 3.4791),
        Department(62, 6, "French", "French language, literature, didactics and translation.", R.drawable.faculty_letters, "+213 24 81 86 62", "french@univ-boumerdes.dz", 36.7562, 3.4792),
        Department(63, 6, "Arabic Language & Literature", "Classical and modern Arabic literature and linguistics.", R.drawable.faculty_letters, "+213 24 81 86 63", "arabic@univ-boumerdes.dz", 36.7563, 3.4793)
    )

    fun getFaculty(id: Int): Faculty? = faculties.firstOrNull { it.id == id }
    fun getDepartment(id: Int): Department? = departments.firstOrNull { it.id == id }
    fun departmentsOf(facultyId: Int): ArrayList<Department> = ArrayList(departments.filter { it.facultyId == facultyId })
    fun facultyNameOf(department: Department): String = getFaculty(department.facultyId)?.name ?: ""
}
