// // The brief: Write an add method that takes a string of numbers and returns their sum.

/* 
    add method receives string of numbers
    we then need to convert to a list so we can iterate over them 
    we take those numbers and convert them into integers
    we then add all those values

    potential edge cases:
        empty string
        \n new line
        \ custom delimiter
        negative values
*/

// class StringCalculator() {

//     def add(numString: String): Int = {       

//         if (numString.isEmpty()) return 0
        
//         val (delimiter, number) = 
//             val delimiterString = numString.indexOf("\n")
//             val numberString = numString.slice(1, delimiterString + 1) + (delimiterString, numberString.length + 1)
            
//         numString.toInt

        
//     }

        
// }

// object test extends App {
//     val calculator = StringCalculator()
//     println(calculator.add(""))           // 0
//     println(calculator.add("1"))          // 1
//     println(calculator.add("1,2,3"))      // 6
//     println(calculator.add("1\n2,3"))     // 6
//     println(calculator.add("//;\n1;2;3")) // 6
//     println(calculator.add("//[**]\n1**2**3")) // 6
//     println(calculator.add("-2,2"))
// }