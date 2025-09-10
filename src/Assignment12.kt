// Assignment12.kt

class Person12(val name: String, val age: Int) {
    init {
        println("Welcome, $name!")
    }

    fun displayInfo() {
        println("Name: $name, Age: $age")
    }
}

class Employee12(val name: String, val employeeId: Int) {
    // Secondary constructor with default employeeId = 0
    constructor(name: String) : this(name, 0)

    fun showDetails() {
        println("Employee Name: $name, Employee ID: $employeeId")
    }
}

class Car12(val model: String) {
    var year: Int? = null

    init {
        println("Car object created: $model")
    }

    // Secondary constructor
    constructor(model: String, year: Int) : this(model) {
        this.year = year
    }

    fun showCarDetails() {
        if (year != null) {
            println("Car Model: $model, Year: $year")
        } else {
            println("Car Model: $model")
        }
    }
}

fun main() {
    // Person
    val person = Person12("Komal", 20)
    person.displayInfo()

    // Employees
    val emp1 = Employee12("Yogesh", 101)
    val emp2 = Employee12("Sneha") // uses secondary constructor
    emp1.showDetails()
    emp2.showDetails()

    // Cars
    val car1 = Car12("BMW")
    val car2 = Car12("Audi", 2024)
    car1.showCarDetails()
    car2.showCarDetails()
}
