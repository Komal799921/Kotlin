// Assignment_no6.kt

open class BankAccount(
    public val accountHolder: String,
    internal val bankName: String
) {
    private var balance: Double = 1000.0  // initial balance

    protected fun showBalance() {
        println("Balance: $balance")
    }
}

class SavingsAccount(accountHolder: String, bankName: String) :
    BankAccount(accountHolder, bankName) {

    fun displayBalance() {
        showBalance()
    }
}

fun main() {
    val acc = SavingsAccount("Komal", "SBI Bank")
    acc.displayBalance()
}
