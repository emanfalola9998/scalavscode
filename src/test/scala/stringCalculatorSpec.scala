import org.scalatest.flatspec.AnyFlatSpec
import org.scalatest.matchers.should.Matchers

class StringCalculatorSpec extends AnyFlatSpec with Matchers {

    val file = File()

    "add" should "convert a number-string into a number" in {
        file.add("3") shouldBe 3
    }

    "add" should "return throw exception if any value is below zero" in {
        assertThrows[Exception] {
            file.add("-1, 4")
        }
    }

    "add" should "handle new lines as delimiters and still sum up the integers" in {
        file.add("1,2;4", ";")
    }
}