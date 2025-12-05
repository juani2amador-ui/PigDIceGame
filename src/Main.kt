/************************************************************
 * Name: Juan Aguayo
 * Date: 10/23/24
 * Assignment: PIG dice game
 * Class Number: 282
 * Description: A six sided dice game against you and the computer, first one to 50 wins. Rolling 1s passes turns.
 ************************************************************/

fun main() {
    var userScore = 0
    var computerScore = 0
    println("*****************************************************")
    println("*         Grand Total -  You: " + userScore + " Computer: " + computerScore + "         *")
    println("*****************************************************")
    println("1. Roll Dice" )
    println("2. Hold and pass to computer")
    println("3. Quit")

    println("Please enter your selection: ")
    var randomNumber = 0
    var randomCNumber = 0
    var userChoice = readLine()!!.toInt()
    var turnScore = 0
    var CturnScore = 0


    while (userChoice != 3) {
        if (userScore >= 50 || computerScore >= 50) {
            println("Game Over!!")
            println("*****************************************************")
            println("*         Grand Total -  You: " + userScore + " Computer: " + computerScore + "         *")
            println("*****************************************************")
            if (userScore >= 50) {
                println("You won!!")
            }
            if (computerScore >= 50) {
                println("You lost against the computer??")
            }
            break
        }
    if (userChoice == 1) {
        randomNumber = (1..6).random()
        println("Rolling Dice . . .")
        turnScore = turnScore + randomNumber
        println("You rolled a $randomNumber")
        if (randomNumber == 1) {
            turnScore = 0
            println("You rolled a 1")
            println("You lose all your turn points and turn")
        }
        println("Turn Total: $turnScore")
    }
        else if (userChoice == 2) {
            userScore = turnScore + userScore
            randomCNumber = (1..2).random()
            println("Computer Turn to Roll")
            CturnScore = CturnScore + randomCNumber
            println ("Computer decides to roll: $randomCNumber")
             if (randomCNumber == 1) {
                CturnScore = 0
                 println("Computer loses all turn points and turn.")
                println("Computer Grand Total: $computerScore")
        }
            computerScore = computerScore + CturnScore
            println("Computer Turn Total: $CturnScore")
    }
    else {
        println("ERROR : Please select a valid menu option. ")
    }
        println("*****************************************************")
        println("*         Grand Total -  You: " + userScore + " Computer: " + computerScore + "         *")
        println("*****************************************************")
        println("1. Roll Dice" )
        println("2. Hold and pass to computer")
        println("3. Quit")

        println("Please enter your selection: ")

        userChoice = readLine()!!.toInt()
    }
    println("*****************************************************")
    println("*         Grand Total -  You: " + userScore + " Computer: " + computerScore + "         *")
    println("*****************************************************")
    println("Nobody got enough points to win")
    println("Ending Program..")
}