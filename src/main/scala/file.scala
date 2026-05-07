
class File {

        def reverseString(str: String): String = {
            str.reverse
        }

        def isPalindrome(str: String): Boolean = {
            str.reverse == str
        }

        def countOccurrencesOfChar(str: String) = {
            str.groupBy(identity)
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

        def flattenWithoutFlattenMethod(nestedList: List[List[Int]]) = {
            
            for {
                innerList <- nestedList // every loop before the last loop is a flatmap
                elements <- innerList // the last loop is a map
            } yield elements
        }

        def groupWordsByFirstLetter(wordList: List[String]): Map[Char, List[String]] = {
            wordList.groupBy((word) => word.head)
            // group words by setting the key as the first character, similar words are grouped together but that is done under the groupBy method
        }

        def anagrams(wordList: List[String]) = {
            wordList.groupBy(word => word.sorted)
        } // all anagrams will be the same order if sorted method is applied

        def targetPairs(numList: List[Int], targetNumber: Int) = {
            val pairs = numList.flatMap(x => numList.filter((y) => x + y == targetNumber).map((y) =>  x -> y))
            pairs
        }  // combination of x, y via mapping the same list in different orders and summing them to see if they reach the target number, then creating a tuple via .map

        def safeDivide(num1: Double, num2: Double): Option[Double] = {
            
                if (num2 == 0) None
                
                else {
                    Some((num1 / num2).toDouble)
                }
            }

        def parseStringToInt(strList: List[String]): List[Int] = {
            strList.flatMap(word =>  word.toIntOption)
        } // flatMap worksd here as some strings may not be a number so we wrap it in a Option and then flatten to remove the option type, if we used a map it would throw an exception on strings that don't have a numerical value when converted

        sealed trait Shape 

        case class Circle(radius: Double) extends Shape
        case class Rectangle(length: Double, width: Double) extends Shape
        case class Triangle(base: Double, height: Double) extends Shape

        def area(s: Shape): Double = {

            s match {
                case Circle(radius) => radius * radius * Math.PI
                case Rectangle(l, w) => l * w
                case Triangle(b, h) => b * h * 0.5
            }
        }

        def doubleOrNothing(input: Either[String, Int]): Either[String, Int] = {

            input match {
                case Left(string) => Left("Input is not an Integer")
                case Right(int) => Right(int * 2)
            }
        }

        def factorial(factor: Int): Int = {
        
            factor match {
                case b if b < 1 => 1 
                case a => a * factorial(a-1)
            }
          
        }

        def factorialTailRecursion(factor: Int, acc: Int = 1): Int = {
            
            // factor * acc
            // new acc = factor * acc
            // factor -1
            
            if (factor < 1) {
                acc
            } 
            else {
                val newAcc = factor * acc
                factorialTailRecursion(factor-1, newAcc)
            }
        }

        // def flattenWithRecursion(nestedList: NestedList[String]): List[String] = {

        //     nestedList match {

        //         case Elem(value):      Elem => List(element.value) // Elem is a caseclass with a value of type a value[A] its the final version of the nestedList -- 
        //         case complexLists: Lst  => complexLists.value.flatMap(innerList => flattenWithRecursion(innerList)) // Lst is a caseclass with a value property of a List of type NestedList List[NestedList]
        //         // We unpack the lists via flatMap and within the innerList send tha back into the method via recursion as it takes nestedLists with every flatMap the inner list is remove
        //         // When we reach the final element we then wrap it in a List as the method expects a List but we must make sure we access the .value field as both cases are CaseClasses so they have fields.
                    
        //             // case Elem(value)
        //             // case Lst(value)
        //     }
        // }

        def mappingWithRecursion(numList: List[Int]): List[Int]  = {
            // we want to iterate through a list however we can't use map
            // maybe pattern match since that has unpacking properties
            // or a for comprehension

            numList match {
                case Nil => Nil
                case head :: tail => head * 2 :: mappingWithRecursion(tail) 
            }

        }

        def mappingWithTailRecursive(numList: List[Int], acc: List[Int] = List.empty): List[Int] = {
            // pop the first element out and perform transformation 
            // then return the element/ prepend with the tail list
            
            if (numList.isEmpty) {
                acc.reverse
            }

            else{
                val head = numList.head * 2
                val tail = numList.tail
                val accumulator =  head :: acc

                mappingWithTailRecursive(tail, accumulator)
            }

            /* 
                With tail recursion it solves the stackoverflow problem so there isn't multiple stacks being ran over each other, so we now need to store the accumulator
                When the list is empty we return the accumulator, in non-tailrecursion lists we would be able to return Nil due to the stackoverflow already calculating the running total
                We prepend with :: instead of appending with :+ as this means the computer doesn't need to pass through all the values of the list to then add the element

             */

        }

        // def implementRunLengthEncoding(str: String) = {
        //    str.foldLeft(("", "", 0)){
        //         case ((result, selectedCharacter, characterCount), element) => 
        //             result += element 
        //             if (selectedCharacter == element) 
        //                 (element :: result, selectedCharacter, characterCount + 1 )

        //             else {
        //                   (characterCou , element, characterCount )
                        
        //             }

        //    }

            
        // }

        /* we want to take a string of numbers convert it to a list then loop through them  and then add them altogether
        // "2, 3" -> conversion ["2", "3"] -> Map and convert via .toInt -> 2, 3 -> sum -> 5
        // state - n/a
        // cases: 
            what if we are provided a non-integer string
            what if we are provided an empty string
            what if we are provided with negative numbers
        
        */


        def add(numString: String, delimiter: String = "", startsWith: String = ""):  Int = {

          
          
          val numList = if (delimiter.nonEmpty){
            numString.replace(delimiter, ",").split(",").map(intString => intString.trim().toInt).toList
          }

          else{
            numString.split(",").map(intString => intString.trim().toInt).toList
          }

          if (numList.filter(_ < 0).length > 0){
            throw new Exception
          }
          else {
            numList.sum
          }
            
        }


       
    }

   


object running extends App {
    val file = File()

    println("------------------------------------------")
    // println(file.anagrams(List("hello", "olleh", "jet", "ejt", "like", "song"))) 
    // println(file.implementRunLengthEncoding("aacccbbbeqs"))
    println(file.countOccurrencesOfChar("aaccvddse"))
    println("------------------------------------------")

} 
