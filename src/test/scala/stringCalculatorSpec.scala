import org.scalatest.flatspec.AnyFlatSpec
import org.scalatest.matchers.should.Matchers

class StringCalculatorSpec extends AnyFlatSpec with Matchers {

    val sc = StringCalculator()

    "add" should "successfully convert the stringNumber to an Int" in {

        sc.add("1") shouldBe 1
    }

    "add" should "return 0 if string is empty" in {
        sc.add("") shouldBe 0
    }

    "add" should "return the correct number sum when '\n' is present in the code" in {
        sc.add("2\n3, 8")
    }

    // "add" should "return the sum of the numbers if a delimiter is present in the string" in {
    //     sc.add("//;\n1;2")
    // }

    // "add" should "return the sum of the number strings if more than one number is provided" in {
    //     sc.add("1,2,3")
    // }
}