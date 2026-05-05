
class File {

    def reverseString(str: String): String = {
        str.reverse
    }

    def isPalindrome(str: String): Boolean = {
        str.reverse == str
    }

    def countOccurrencesOfChar(str: String) = {
        str.groupBy(identity).map {
            case (key, value) => (key, value.length)
        }
    }

    def fizzBuzz() = {
    //     (1 to 100) match {
    //         case num if ( num % 15 == 0 ) => "FizzBuzz"
    //         case num if ( num % 5 == 0 ) => "Buzz"
    //         case num if ( num % 3 == 0 ) => "Fizz"
    //         case _ => num
    //     }
    // }.toList

    (1 to 100).map {
        case n if (n % 15 == 0) => "FizzBuzz"
        case n if (n % 5 == 0)  => "Buzz"
        case n if (n % 3 == 0)  => "Fizz"
        case n => n

    }.toList

    }

    def secondLargestDistinctNumber(numList: List[Int]): Int = {
        val distinctList = numList.distinct
        val sortedList = distinctList.sorted
        val newSortedList = sortedList.slice(1, sortedList.length - 1)
        newSortedList.max
    }

    def flattenWithoutFlattenMethod(nestedList: List[List[Int]]): List[Int] = {
        
        for {
            list <- nestedList
            
        } yield list
    }
}

object running extends App {
    val file = File()

    println(file.flattenWithoutFlattenMethod(List(List(1,2), List(3,4)))) // "2,4,5"
} 
