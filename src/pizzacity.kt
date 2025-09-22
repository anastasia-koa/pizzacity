abstract class pizzacity (
    val neapolitanpizzaprice: Double, val romanpizzaprice: Double,
    val sicilianpizzaprice: Double, val tyroleanpizzaprice: Double
) {
    var neapolitanpizzacount = 0
    var romanpizzacount = 0
    var sicilianpizzacount = 0
    var tyroleanpizzacount = 0

    abstract fun neapolitanpizzasale()
    abstract fun romanpizzasale()
    abstract fun sicilianpizzasale()
    abstract fun tyroleanpizzasale()

    fun showstatistics() {
        println("Продано сицилийской пиццы: $sicilianpizzacount")
        println("Продано неаполитанской пиццы: $neapolitanpizzacount")
        println("Продано римской пиццы: $romanpizzacount")
        println("Продано тирольской пиццы: $tyroleanpizzacount")

        val money = neapolitanpizzacount * neapolitanpizzaprice + romanpizzacount * romanpizzaprice + sicilianpizzacount * sicilianpizzaprice + tyroleanpizzacount * tyroleanpizzaprice

        println("Всего заработано денег: $money")
    }

}