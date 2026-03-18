fun main() {
    val studentName = "Rhyan Barrows"
    val middleName: String? = null  
    println("Welcome $studentName ${middleName ?: "No Middle Name"} !")
}
