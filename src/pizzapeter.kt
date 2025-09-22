class pizzapeter(
    neapolitanpizzaprice: Double, romanpizzaprice: Double,
    sicilianpizzaprice: Double, tyroleanpizzaprice: Double
) : pizzacity(
    neapolitanpizzaprice, romanpizzaprice,
    sicilianpizzaprice, tyroleanpizzaprice
), drink {
    override fun drinksale() {
        println("Вы будете кофе?")
        println("1. Да\n2. Нет")
        if (readln() == "1") println("С вас 200 рублей")
    }


    override fun neapolitanpizzasale(){
        neapolitanpizzacount++
        println("Спасибо за покупку неаполитанской пиццы в Санкт-Петербурге")
    }
    override fun romanpizzasale() {
        romanpizzacount++
        println("Спасибо за покупку римской пиццы в Санкт-Петербурге")
    }
    override fun sicilianpizzasale() {
        sicilianpizzacount++
        println("Спасибо за покупку сицилийской пиццы в Санкт-Петербурге")
    }
    override fun tyroleanpizzasale() {
        tyroleanpizzacount++
        println("Спасибо за покупку тирольской пиццы в Санкт-Петербурге")
    }
}