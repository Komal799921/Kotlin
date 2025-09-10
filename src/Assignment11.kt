class Person(val name: String, val age: Int) {

    // init block to print welcome message
    init {
        println("Welcome, $name!")
    }

    // function to display info
    fun displayInfo() {
        println("Name: $name, Age: $age")
    }
}

fun main() {
    val p1 = Person("Komal", 20)
    p1.displayInfo()
}
