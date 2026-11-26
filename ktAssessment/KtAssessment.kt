@DslMarker
annotation class RegistrationDsl

data class Course(
    val code: String,
    val title: String,
    val department: String,
    val credits: Int,
    val instructor: String? = null,
    val room: String? = null
)

data class Registration(
    val studentName: String,
    val course: Course,
    val grade: Double? = null
)

fun Course.formattedSummary(): String {
    val instructorLabel = instructor ?: "TBA"
    val roomLabel = room ?: "Unassigned"
    return "[$code] $title ($department, $credits cr) — Instructor: $instructorLabel, Room: $roomLabel"
}

fun List<Registration>.totalCredits(): Int {
    if (isEmpty()) return 0
    return map { it.course.credits }.reduce { acc, cr -> acc + cr }
}

@RegistrationDsl
class RegistrationBuilder {
    private val registrations = mutableListOf<Registration>()

    fun register(
        studentName: String,
        course: Course,
        grade: Double? = null
    ) {
        registrations.add(Registration(studentName, course, grade))
    }

    fun build(): List<Registration> = registrations.toList()
}

fun registrationSystem(block: RegistrationBuilder.() -> Unit): List<Registration> {
    val builder = RegistrationBuilder()
    builder.block()
    return builder.build()
}

fun printReport(title: String, registrations: List<Registration>) {
    println("==========================================")
    println("REPORT: $title")
    println("==========================================")

    val passedOrGraded = registrations.filter { (it.grade ?: 0.0) >= 5.0 }
    val labels = passedOrGraded.map { reg ->
        val gradeText = reg.grade?.let { "%.1f".format(it) } ?: "Pending"
        "${reg.studentName} -> ${reg.course.code} (Grade: $gradeText)"
    }

    println("Active / Passing Registrations:")
    labels.forEach { println("  • $it") }

    val byDepartment = registrations.groupBy { it.course.department }
    println("\nCourses Grouped by Department:")
    byDepartment.forEach { (dept, list) ->
        println("  $dept (${list.size} enrollments, ${list.totalCredits()} total credits):")
        list.forEach { println("    - ${it.course.formattedSummary()}") }
    }

    println("\nOverall Total Credits: ${registrations.totalCredits()}")
    println("==========================================")
}

fun main() {
    val kotlinCourse = Course(
        code = "ENCS301",
        title = "Kotlin & Mobile Systems",
        department = "CSE",
        credits = 4,
        instructor = "Dr. Hemraj",
        room = "Lab-017"
    )
    val dbCourse = Course(
        code = "ENCS302",
        title = "Database Internals",
        department = "CSE",
        credits = 4,
        instructor = null,
        room = null
    )
    val ethicsCourse = Course(
        code = "ENCS205",
        title = "Operating System",
        department = "SOET",
        credits = 2,
        instructor = "DR. Suman "
    )

    val enrollments = registrationSystem {
        register("Aryan", kotlinCourse, grade = 9.2)
        register("Aryan", dbCourse, grade = null)
        register("Riya", kotlinCourse, grade = 8.5)
        register("Krish", ethicsCourse, grade = 4.0)
    }

    printReport("Semester Course Registration", enrollments)
}