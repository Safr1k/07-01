class PizzaMoscow(
    neapolitanPizzaPrice: Double, romanPizzaPrice: Double,
    sicilianPizzaPrice: Double, tyroleanPizzaPrice: Double
) : PizzaCity(
    neapolitanPizzaPrice,romanPizzaPrice,
    sicilianPizzaPrice,tyroleanPizzaPrice
), CheckPhoto {

    override fun showCheckPhoto() {
        println("У вас есть фото чека?")
        println("1.Да\n2.Нет")
        if (readln() == "1") println("Вам будет скидка 50 руб с покупки")
    }
    override fun neapolitanPizzaSele() {
        neapolitanPizzaCount++
        println("Спасибо за покупку неополитанской пиццы в Москве")
    }

    override fun romanPizzaSele() {
        romanPizzaCount++
        println("Спасибо за покупку римской пиццы в Москве")
    }

    override fun sicilianPizzaSele() {
        sicilianPizzaCount++
        println("Спасибо за покупку сицилийской пиццы в Москве")
    }

    override fun tyroleanPizzaSele() {
        tyroleanPizzaCount++
        println("Спасибо за покупку тирольской пиццы в Москве")
    }

}