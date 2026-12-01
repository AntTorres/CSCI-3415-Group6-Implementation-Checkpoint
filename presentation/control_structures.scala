object Main {
    // Disjunction 
    def validPass(pass: String): Boolean =
        pass == "day" || pass == "annual"

    // Conjunction 
    def hikeDecision(rating: Int, pass: String): String =
        if (rating >= 7 && validPass(pass)) "Join hike"
        else "Skip hike"

    // Negation 
    def missingPass(pass: String): Boolean = !validPass(pass)

    // Pattern matching: select a trail by difficulty.
    def trailName(difficulty: String): String = difficulty match {
        case "easy" => "Lake trail"
        case "moderate" => "Forest trail"
        case "hard" => "Mountain trail"
        case _ => "Unknown trail"
    }

    // Recursion and list pattern matching 
    def checkGroup(ratings: List[Int], pass: String): List[String] =
        ratings match {
            case Nil => Nil
            case rating :: rest => hikeDecision(rating, pass) :: checkGroup(rest, pass)
        }

    def main(args: Array[String]): Unit = {
        val ratings = List(8, 5, 9)
        val decisions = for (rating <- ratings) yield hikeDecision(rating, "day")
        // While loop
        var i = 0
        println("Hikers:")
        while (i < decisions.length) {
            println(decisions(i))
            i += 1
        }
        // For loop
        for (decision <- checkGroup(ratings, "day")) {
            assert(decisions.contains(decision))
        }
        if (missingPass("none")) println("Pass required")
        else println("Pass accepted")
        println(trailName("moderate"))
    }
}
