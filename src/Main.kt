import kotlin.math.abs

fun main() {
    // 1. Input a Fraction array
    print("Enter array size: ")
    val size = readLine()!!.toInt()
    val a = mutableListOf<Fraction>()

    for (i in 1..size) {
        a.add(Fraction.read())
    }

    // 2. Print just input array
    print("Input aray: ")
    a.forEach { it.print() }
    println()

    // 3. Simplify and print
    val simplified = mutableListOf<Fraction>()
    print("Simplify: ")
    a.forEach {
        simplified.add(it.simplify())
    }
    simplified.forEach { it.print() }

    // 4. Sum
    var sum = Fraction.ZERO
    a.forEach { sum = sum + it }
    println("\nSum: $sum")

    // 5. Max
    println("Max: ${max(a)}")

    // 6. Sort
    println("Sort: ${a.sortedDescending()}")

}

fun gcd(a: Int, b: Int): Int {
    var x = abs(a)
    var y = abs(b)
    while (y != 0) {
        val temp = y
        y = x % y
        x = temp
    }
    return x
}

fun max (list: List<Fraction>) : Fraction {
    var max = Fraction.ZERO
    list.forEach { if (max compares it == 1) max = it }
    return max
}

class Fraction(val numerator: Int, val denominator: Int) : Comparable<Fraction>{

    fun print() {
        print("$numerator/$denominator ")
    }

    fun simplify(): Fraction {
        val gcdValue = gcd(numerator, denominator)
        return if (gcdValue != 1) {
            Fraction(numerator / gcdValue, denominator / gcdValue)
        } else this
    }

    infix fun compares(other: Fraction): Int {
        val diff = other.numerator.toDouble() / other.denominator -
                numerator.toDouble() / denominator
        return when {
            diff == 0.0 -> 0
            diff > 0 -> 1
            else -> -1
        }
    }

    operator fun plus(other: Fraction): Fraction {
        val num = other.numerator * denominator + other.denominator * numerator
        val den = other.denominator * denominator
        return Fraction(num, den).simplify()
    }

    override fun toString(): String {
        return "$numerator/$denominator"
    }

    override fun compareTo(other: Fraction): Int {
        val left = numerator.toLong() * other.denominator
        val right = other.numerator.toLong() * denominator
        return left.compareTo(right)
    }

    companion object {
        val ZERO = Fraction(0, 1)
        fun read() : Fraction {
            var num = readln().toInt()
            while (num == 0) {
                println("Please input again numerator!")
                num = readln().toInt()
            }
            var den = readln().toInt()
            if (den == 0) {
                println("Please input again denominator!")
                den = readln().toInt()
            }
            return Fraction(num, den)
        }
    }
}
