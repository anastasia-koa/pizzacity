class pizzamoscow(
    neapolitanpizzaprice: Double, romanpizzaprice: Double,
    sicilianpizzaprice: Double, tyroleanpizzaprice: Double
) : pizzacity(
    neapolitanpizzaprice, romanpizzaprice,
    sicilianpizzaprice, tyroleanpizzaprice
), checkphoto {
    override fun showcheckphoto() {
        println("У вас есть фотография чека")
        println("1. Да\n2. Нет")
        if (readln() == "1") println("Вам будет скидка 50 рублей с покупки")
    }


    override fun neapolitanpizzasale() {
        neapolitanpizzacount++
        println("Спасибо за покупку неаполитанской пиццы в Москве")
    }

    override fun romanpizzasale() {
        romanpizzacount++
        println("Спасибо за покупку римской пиццы в Москве")
    }

    override fun sicilianpizzasale() {
        sicilianpizzacount++
        println("Спасибо за покупку сицилийской пиццы в Москве")
    }

    override fun tyroleanpizzasale() {
        tyroleanpizzacount++
        println("Спасибо за покупку тирольской пиццы в Москве")
    }
}