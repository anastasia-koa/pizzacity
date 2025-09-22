import pizzapeter
import kotlin.system.exitProcess

fun main() {
    val pizzapeter = pizzapeter(
        neapolitanpizzaprice = 175.0, romanpizzaprice = 241.5,
        sicilianpizzaprice = 167.5, tyroleanpizzaprice = 215.0
    )
    val pizzamoscow = pizzamoscow(
        neapolitanpizzaprice = 215.0, romanpizzaprice = 250.5,
        sicilianpizzaprice = 180.5, tyroleanpizzaprice = 240.0
    )

    var currentpizzacity: pizzacity
    while (true) {
        println("Добрый день! Выберите город")
        println("1. Москва\n2. Санкт-Петербург\n\n0. Выход из программы")

        currentpizzacity = when (readln()) {
            "1" -> pizzamoscow
            "2" -> pizzapeter
            "0" -> break
            else -> {
                println("ERROR")
                continue
            }
        }
        println("Выберите пиццу:")
        println(
            "1. Неаполитанская пицца\n2. Римская пицца\n3. Сицилийская пицца\n" +
                    "4. Тирольская пицца\n\n0. Показать статистику"
        )
        selectpizza(currentpizzacity)
    }
}

private fun selectpizza(currentpizzacity: pizzacity) {
    when (readln()) {
        "1" -> {
            currentpizzacity.neapolitanpizzasale()
            selectaddservice(currentpizzacity)
        }

        "2" -> {
            currentpizzacity.romanpizzasale()
            selectaddservice(currentpizzacity)
        }

        "3" -> {
            currentpizzacity.sicilianpizzasale()
            selectaddservice(currentpizzacity)
        }

        "4" -> {
            currentpizzacity.tyroleanpizzasale()
            selectaddservice(currentpizzacity)
        }

        "0" -> currentpizzacity.showstatistics()
        else -> {
            println("ERROR")
            exitProcess(status = 1)
        }
    }
}

fun selectaddservice(currentpizzacity: pizzacity) {
    when (currentpizzacity) {
        is checkphoto -> currentpizzacity.showcheckphoto()
        is drink -> currentpizzacity.drinksale() 
    } 
    }




