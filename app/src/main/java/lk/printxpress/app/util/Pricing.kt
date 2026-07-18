package lk.printxpress.app.util

import kotlin.math.roundToInt

object Pricing {
    fun compute(basePrice: Double, qty: Int): Double {
        val m = when {
            qty >= 1000 -> 0.80
            qty >= 500  -> 0.88
            qty >= 100  -> 0.95
            else        -> 1.0
        }
        return (basePrice * qty * m * 100).roundToInt() / 100.0
    }
}
