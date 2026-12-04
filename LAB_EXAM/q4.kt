data class Product(val name: String, val price: Double)

fun main() {
    val products = listOf(
        Product("Pen", 20.0),
        Product("Book", 150.0),
        Product("Bag", 600.0),
        Product("Bottle", 120.0)
    )

    // (a) Names of products costing more than 100 using filter and map
    val above100Names = products.filter { it.price > 100 }.map { it.name }
    println("Products > 100: $above100Names")

    // (b) Names sorted by price in ascending order (sortedBy)
    val sortedByPriceNames = products.sortedBy { it.price }.map { it.name }
    println("Sorted by price (asc): $sortedByPriceNames")

    // (c) Total price using sumOf and most expensive product's name using maxByOrNull
    val totalPrice = products.sumOf { it.price }
    val mostExpensive = products.maxByOrNull { it.price }
    println("Total price: $totalPrice")
    println("Most expensive product: ${mostExpensive?.name}")

    // (d) Lambda discount and map to print discounted prices
    val discount = { p: Double -> p * 0.9 }
    val discountedPrices = products.map { discount(it.price) }
    println("Discounted prices: $discountedPrices")
}