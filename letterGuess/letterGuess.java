import java.util.Map;
import java.util.Scanner;

public class letterGuess {
    
    public static void main(String[] args) {

        letterGuess main = new letterGuess();
        main.letterGuess();
    }

    public static void letterGuess(){

        Scanner scanner = new Scanner(System.in);

        // Map to store alphabet letters with a matched index for each
        Map<Character, Integer> alphabetMap = Map.ofEntries(
            Map.entry('A', 1), Map.entry('B', 2), Map.entry('C', 3), Map.entry('D', 4), Map.entry('E', 5),
            Map.entry('F', 6), Map.entry('G', 7), Map.entry('H', 8), Map.entry('I', 9), Map.entry('J', 10),
            Map.entry('K', 11), Map.entry('L', 12), Map.entry('M', 13), Map.entry('N', 14), Map.entry('O', 15),
            Map.entry('P', 16), Map.entry('Q', 17), Map.entry('R', 18), Map.entry('S', 19), Map.entry('T', 20),
            Map.entry('U', 21), Map.entry('V', 22), Map.entry('W', 23), Map.entry('X', 24), Map.entry('Y', 25),
            Map.entry('Z', 26)
);


        // system predicts a letter from the map

        /**
         * Later replace this to system to 
         * auto predict this everytime program runs
         */
        char predictedLetter = (char)('A' + (int)Math.random() * 26); // generate random letter
        int predictedIndex = alphabetMap.get(predictedLetter);

        // store the letter in a variable ***PRED
        // should be able to access its alphabet index iterated from the map


        // prompt user to enter a letter
        char userInput;
        int userIndex;
        int count = 0;

        while (true) {

            System.out.println("Guess a letter from A to Z:");
            userInput = scanner.next().toUpperCase().charAt(0);
            userIndex = alphabetMap.get(userInput);

            if (predictedIndex == userIndex){
                System.out.println("Matched!");
                System.out.println("Total attempts: " + count);
                break;
            }
            if (Math.abs((predictedIndex - userIndex)) == 1) {
                System.out.println("Hot");
            } else if (Math.abs((predictedIndex - userIndex)) <= 3) {
                System.out.println("Warm");
            } else if (Math.abs((predictedIndex - userIndex)) <= 5) {
                System.out.println("Cool");
            } else {
                System.out.println("Ice");
            }
            
            count++;
        }

        // store the letter in a variable ***GUESS
        // should be able to access its alphabet index iterated from the map
        
         // Do below inside a loop until PRED == GUESS (user gets it correct)
         // repeatedly prompt user to enter a letter 
         // determine closeness
         /**
          * if PRED == GUESS -> MATCHED !!!

            if PRED - GUESS == 1 : HOT
            if PRED - GUESS == 2 : WARM
            if PRED - GUESS == 3 : COOL
            else ICE
          */

          scanner.close();

    }
}
