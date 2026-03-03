package org.example

class Pizza {
    var size: String = "Medium"
    val toppings = mutableListOf<String>()

    fun topping(name: String) {
        toppings.add(name)
    }
}

fun pizza(init: Pizza.() -> Unit): Pizza {
    val p = Pizza()
    p.init()
    return p
}

fun main() {
    val superPizza = pizza {
        toppings.add("Super Pizza")
        size = "Large"
    }

    val pizza = Pizza()
    pizza.toppings.add("Chicken")

}
