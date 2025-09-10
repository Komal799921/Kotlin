fun main() {
    // Create mutable set with duplicate numbers
    val numbers = mutableSetOf(1, 2, 3, 3, 4, 5)
    println("Initial set: $numbers")

    // Attempt to add an element
    val added = numbers.add(3) // 3 already exists
    println("Trying to add 3 again: $added")
    println("Set after attempt: $numbers")

    // Add 2 new elements
    numbers.add(6)
    numbers.add(7)
    println("After adding 6 and 7: $numbers")

    // Update an element (simulate by removing old and adding new)
    numbers.remove(2)
    numbers.add(20)
    println("After updating 2 -> 20: $numbers")

    // Remove an element
    numbers.remove(4)
    println("After removing 4: $numbers")

    // Retrieve and print all elements
    println("Retrieve all elements: $numbers")

    // Print using for loop
    println("Using for loop:")
    for (num in numbers) {
        println(num)
    }

    // Print using iterator
    println("Using iterator:")
    val iterator = numbers.iterator()
    while (iterator.hasNext()) {
        println(iterator.next())
    }
}
