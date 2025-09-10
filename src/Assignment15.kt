fun main() {
    // Immutable map
    val countries = mapOf("India" to "New Delhi", "USA" to "Washington", "UK" to "London")
    println("Immutable map: $countries")

    // Attempt to add entry (not allowed)
    // countries["France"] = "Paris" // ❌ Compilation error
    println("Cannot add to immutable map because it is read-only.")

    // Mutable map
    val mutableCountries = mutableMapOf("India" to "New Delhi", "USA" to "Washington", "UK" to "London")

    // Add 2 new entries
    mutableCountries["France"] = "Paris"
    mutableCountries["Japan"] = "Tokyo"
    println("After adding France and Japan: $mutableCountries")

    // Update capital of existing country
    mutableCountries["India"] = "Delhi"
    println("After updating India: $mutableCountries")

    // Remove an entry
    mutableCountries.remove("USA")
    println("After removing USA: $mutableCountries")

    // Retrieve and print capital of a country
    println("Capital of UK: ${mutableCountries["UK"]}")

    // Print using for loop
    println("Using for loop:")
    for ((country, capital) in mutableCountries) {
        println("$country -> $capital")
    }

    // Print using iterator
    println("Using iterator:")
    val iterator = mutableCountries.iterator()
    while (iterator.hasNext()) {
        val entry = iterator.next()
        println("${entry.key} -> ${entry.value}")
    }
}
