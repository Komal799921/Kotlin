fun main() {
    print("Enter exam score: ")
    val score = readLine()!!.toInt()
    val result = if (score > 90) {
        "Excellent"
    } else if (score in 75..90) {
        "Good"
    } else if (score in 50..74) {
        "Pass"
    } else {
        "Fail"
    }
    println("Result: $result")
}
