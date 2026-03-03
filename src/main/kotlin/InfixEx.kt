package org.example

class Pizza2 {
    var sauce: String = "None"

    infix fun with(sauceName: String) {
        this.sauce = sauceName
    }

    override fun toString(): String {
        return "Pizza(sauce=$sauce)"
    }
}

fun pizza2(unit: Pizza2.() -> Unit) : Pizza2 {
    val pizza2 = Pizza2()
    pizza2.apply(unit)
    return pizza2
}


fun main() {
    val myOrder = pizza2 {
        this with "Tomato" // Выглядит как текст!
    }
    println(myOrder)
}