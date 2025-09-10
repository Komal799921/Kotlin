fun main() {
    var restart: String
    do {
        var i = 10
        while (i >= 1) {
            println(i)
            i--
        }
        print("Restart countdown? (yes/no): ")
        restart = readLine()?.trim()?.lowercase() ?: "no"
    } while (restart == "yes")
    println("Countdown finished.")
}
