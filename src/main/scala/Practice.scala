/* we will be given a number and if it is divisble by 5 we will return buzz, if it is divisble by
3 we will return fizz and if it is divisible by 15 we will return fizzbuzz

edge cases:
    Negative number
*/

class Practice() {

    def fizzBuzz(n: Int): String = {
        n match {
            case negativeInt if n < 0 => "Negative Int not allowed"
            case by15 if (n % 3 == 0) && (n % 5 == 0) => "FizzBuzz"
            case by3 if n % 3 == 0 => "Fizz"
            case by5 if n % 5 == 0 => "Buzz"
            case _ => n.toString()
        }
    }
}

// object run extends App {
//     val Practice = new Practice()
//     println("-----------------------------")
//     println(Practice.fizzBuzz(2))
//     (println("----------------------------"))
// }
