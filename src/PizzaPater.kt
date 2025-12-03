class PizzaPeter(
    neapolitanPizzaPrice: Double, romanPizzaPrice: Double,
    sicilianPizzaPrice: Double, tyroleanPizzaPrice: Double
) : PizzaCity(
    neapolitanPizzaPrice,romanPizzaPrice,
    sicilianPizzaPrice,tyroleanPizzaPrice
),Drink {
    override fun drinkSale() {
        println("Вы будете кофе?")
        println("1.Да\n2.Нет")
        if (readln() == "1") println("С вас 200 рублей")
    }
    override fun neapolitanPizzaSele() {
        neapolitanPizzaCount++
        println("Спасибо за покупку неополитанской пиццы в Санкт-Петербурге")
    }

    override fun romanPizzaSele() {
        romanPizzaCount++
        println("Спасибо за покупку римской пиццы в Санкт-Петербурге")
    }

    override fun sicilianPizzaSele() {
        sicilianPizzaCount++
        println("Спасибо за покупку сицилийской пиццы в Санкт-Петербурге")
    }

    override fun tyroleanPizzaSele() {
        tyroleanPizzaCount++
        println("Спасибо за покупку тирольской пиццы в Санкт-Петербурге")
    }

}
