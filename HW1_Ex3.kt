sealed class EnrollmentStatus
class Success(val courseCode: String): EnrollmentStatus()
class Error(val message: String): EnrollmentStatus()
class Loading: EnrollmentStatus()

fun printStatus(status: EnrollmentStatus) {
    when (status) {
        is Success -> println("Enrolled in course: ${status.courseCode}")
        is Error -> println("Enrollment failed: ${status.message}")
        is Loading -> println("Enrollment in progress...")
    }
}

fun main() {
    val status1: EnrollmentStatus = Success("CMP269")
    val status2: EnrollmentStatus = Error("Course is full")
    val status3: EnrollmentStatus = Loading()

    printStatus(status1)
    printStatus(status2)
    printStatus(status3)
}