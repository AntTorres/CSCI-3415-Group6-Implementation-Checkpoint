/* abstract final class Int {
  def +(x: Byte): Int
  def +(x: Short): Int
  def +(x: Char): Int
  def +(x: Int): Int
  def +(x: Long): Long
  def +(x: Float): Float
  def +(x: Double): Double
} */

object ArithmeticExpressions {

  implicit class PowerOps(val base: Double) extends AnyVal {
    def **(exponent: Double): Double = math.pow(base, exponent)
    def **:(left: Double): Double = math.pow(left, base)
  }

  implicit class SubtractionOps(val right: Int) extends AnyVal {
    def -:(left: Int): Int = left - right
  }
  implicit class MultiplicationOps(val right: Double) extends AnyVal{
    def *:(left: Double): Double = left * right
  }
  def main(args: Array[String]): Unit = {

    //Precedence and parentheses
    println("\nPrecedence and parentheses")
    println(s"8 - 2 * 3 = ${8 - 2 * 3}")
    println(s"(8 - 2) * 3 = ${(8 - 2) * 3}")

    /*Operator overloading
    Int provides multiple definitions of +:
    def +(x: Int): Int
    def +(x: Double): Double */

    println("\nOperator overloading")
    println(s"5 + 3 = ${5 + 3}")
    println(s"5 + 3.5 = ${5 + 3.5}")

    //Implicit numeric widening
    println("\nImplicit widening")
    val x: Int = 5
    val y: Double = 2.5
    println(s"$x + $y = ${(x: Double) + y}")

    //Operators as methods
    println("\nOperators as methods")
    println(s"5 + 3 = ${5 + 3}")
    println(s"5.+(3) = ${5.+(3)}")

    //Associativity
    println("\nAssociativity")

    //Left -
    println(s"10 - 3 - 2 = ${10 - 3 - 2}")
    //Right -
    println(s"10 -: 3 -: 2 = ${10 -: 3 -: 2}")
    //Left **
    println(s"2.0 ** 3.0 ** 2.0 = ${2.0 ** 3.0 ** 2.0}")
    //Right **
    println(s"2.0 **: 3.0 **: 2.0 = ${2.0 **: 3.0 **: 2.0}")

    //Custom operator precedence
    println("\nCustom operator precedence")
    println(s"2.0 * 3.0 ** 2.0 = ${2.0 * 3.0 ** 2.0}")
    println(s"2.0 *: 3.0 **: 2.0 = ${2.0 *: 3.0 **: 2.0}")
    println(s"2.0 * (3.0 ** 2.0) = ${2.0 * (3.0 ** 2.0)}")

    //Static type checking
    println("\nStatic type checking")
    val valid: Int = 5 + 3
    println(valid)

    // val invalid: Int = x + y // Compile-time type error
  }
}
