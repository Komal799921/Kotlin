class Person(val name: String, val age: Int) {

    // Secondary constructor: takes only name and sets default age
    constructor(name: String) : this(name, 18)

    // init block prints values when object is created
    init {
        println("Person created -> Name: $name, Age: $age")
    }
}

fun main() {
    val p1 = Person("Komal", 20)   // using primary constructor
    val p2 = Person("Yogesh")      // using secondary constructor
}
