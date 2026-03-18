data class Laptop(val brand: String, val ramGB: Int)

fun Int.toLehmanGigabytes(): String {
    return "$this GB (Lehman Standard)"
}

sealed class EnrollmentStatus
data class Success(val courseCode: String) : EnrollmentStatus()
data class Error(val message: String) : EnrollmentStatus()
object Loading : EnrollmentStatus()

fun printStatus(status: EnrollmentStatus) {
    when (status) {
        is Success -> println("Enrolled in course: ${status.courseCode}")
        is Error -> println("Error: ${status.message}")
        Loading -> println("Enrollment in progress...")
    }
}

fun main() {
    // exercise 1
    val studentName = "YourName"
    val middleName: String? = null
    val displayMiddle = middleName ?: "No Middle Name"
    println("Welcome, $studentName $displayMiddle!")

    // exercise 2
    val laptop1 = Laptop("Dell", 16)
    val laptop2 = Laptop("Apple", 8)
    println("${laptop1.brand} RAM: ${laptop1.ramGB.toLehmanGigabytes()}")
    println("${laptop2.brand} RAM: ${laptop2.ramGB.toLehmanGigabytes()}")

    // exercise 3
    printStatus(Success("CS101"))
    printStatus(Error("Course full"))
}