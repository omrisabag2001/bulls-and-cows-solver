import java.util.Scanner;

/**
 * Omri Sabag
 * Introduction to Computer Science, Ariel University, Ex1 (manual Example + a Template for your solution)
 * See: https://docs.google.com/document/d/1C1BZmi_Qv6oRrL4T5oN9N2bBMFOHPzSI/edit?usp=sharing&ouid=113711744349547563645&rtpof=true&sd=true
 * <p>
 * Ex1 Bulls & Cows - Automatic solution.
 * **** Add a general readme text here ****
 * Add your explanation here:
 * <p>
 * <p>
 * **** General Solution (algorithm) ****
 * Add your explanation here:
 * <p>
 * <p>
 * <p>
 * **** Results ****
 * Make sure to state the average required guesses
 * for 2,3,4,5,6 digit code:
 * <p>
 *     i used the wiki to find the algorithm
 *     https://en.wikipedia.org/wiki/Bulls_and_Cows
 *
 *
 *
 * Average required guesses 2: 7.47
 * Average required guesses 3: 8.09
 * Average required guesses 4: 8.88
 * Average required guesses 5: 9.03
 * Average required guesses 6: 9.24
 */
public class  Ex1 {
    public static final String Title = "Ex1 demo: manual Bulls & Cows game";

    public static void main(String[] args) {
        BP_Server game = new BP_Server();   // Starting the "game-server"
        long myID = 0;             // Your ID should be written here
        int numOfDigits = 6;                // Number of digits [2,6]
        game.startGame(myID, numOfDigits);  // Starting a game
        System.out.println(Title + " with code of " + numOfDigits + " digits");
       // manualEx1Game(game);
          autoEx1Game(game); // you should implement this function )and any additional required functions).
    }

    public static void manualEx1Game(BP_Server game) {
        Scanner sc = new Scanner(System.in);
        int ind = 1;      // Index of the guess
        int numOfDigits = game.getNumOfDigits();
        double max = Math.pow(10, numOfDigits);
        while (game.isRunning()) {           // While the game is running (the code has not been found yet
            System.out.println(ind + ") enter a guess: ");
            int g = sc.nextInt();
            if (g >= 0 && g < max) {
                int[] guess = toArray(g, numOfDigits); // int to digit array
                int[] res = game.play(guess); // Playing a round and getting the B,C
                if (game.isRunning()) {     // While the game is running
                    System.out.println(ind + ") B: " + res[0] + ",  C: " + res[1]); // Prints the Bulls [0], and the Cows [1]
                    ind += 1;               // Increasing the index
                }
            } else {
                System.out.println("ERR: wrong input, try again");
            }
        }
        System.out.println(game.getStatus());

    }


    /**
     * Simple parsing function that gets an int and returns an array of digits
     *
     * @param a    - a natural number (as a guess)
     * @param size - number of digits (to handle the 00 case).
     * @return an array of digits
     */
    private static int[] toArray(int a, int size) {
        int[] c = new int[size];
        for (int j = 0; j < c.length; j += 1) {
            c[j] = a % 10;
            a = a / 10;
        }
        return c;
    }
////////////////////////////////////////////////////

    /**
     * This function solves the Bulls & Cows game automatically.
     * You should implement
     * **** Add a specific explanation for each function ****
     *
     * first i define the maximum possible options by int
     * then i transport the maximum possible options into a boolean array
     *  that defined true
     *
     *  while game is running
     *the int myGuess goes into  function newguess that using the boolean array
     * and return a guess that can be used for the game
     *
     * then my guess turn into an array by the function toArray
     * the res array are given back bulls and cows by the guess
     * after get bulls and cows from the guess
     * the int b and the int c separated by the res array into integer
     * then we use the function filter that brings me another guess for the next iteration
     * the counter++ is for the test's
     * @param game
     */


    public static void autoEx1Game(BP_Server game) {
        int numOfDigits = game.getNumOfDigits();
        int max = (int) Math.pow(10, numOfDigits);
        boolean[] booleanArray = new boolean[max];
        java.util.Arrays.fill(booleanArray , true);



        while (game.isRunning()) {
            int ind = 0;
            int myGuess = newguess(booleanArray);
            int[] guess = toArray(myGuess, numOfDigits);
            int[] res = game.play(guess);
            int b = res[0];
            int c = res[1];
            System.out.println("guess " +ind  + ") B: " + b + ",  C: " + c);
            filter(booleanArray, b, c, numOfDigits, myGuess);
            Ex1Test.counter++;



        }
        System.out.println(game.getStatus());


    }

    /**
     * The function takes my boolean array from the AutoGame that define true at the start
     * after we take a guess we get indicates then we save the Bull and Cows
     * calls the executioner function - gets a result
     * if we get a true option we can use it for the next guess
     * else we make it false, and it could never be an option
     *
     * @param array is the booleanArray from the main
     * @param b is the bulls result from the Res[]
     * @param c is the Cows result from the Res[]
     * @param numOfDigits is the size of the code
     * @param myGuess is my guess
     */
    public static void filter(boolean[] array, int b, int c, int numOfDigits, int myGuess) {
        for (int vailGuess = 0; vailGuess < array.length; vailGuess++) {
            if (array[vailGuess]) {
                int[] res = res(myGuess, vailGuess, numOfDigits);
                boolean lastFilter = executioner(res, b, c);
                if (lastFilter) {
                    array[vailGuess] = true;
                } else {
                    array[vailGuess] = false;
                }
            }
        }
    }

    /**
     * first I use the function "toArray"
     * it gets two integers myGuess and numofDigits and return an array
     * same about validGuess and numofDigits
     *
     *
     * I compare the guess with the option.
     *  I passed with i(variable) throughout the array of guessArr
     *   b=0(bull)
     *    if i = j && the value are in place i && The value are in place j are equal.
     *    and if the value are in place i not equal to -1
     *    and if the value are in place j not equal to -4
     *    b=b+1
     *     I replace the values are in place i that equal to-6
     *     I replace the values are in place i that equal to -12
     *
     *
     *    I passed with i(variable) throughout the array of optionArr
     *    I passed with j(variable) throughout the array of optionArr
     *    c=0 (cows)
     *    if i != j && the value are in place i && The value are in place j are equal.
     *    and if the value are in place  i not equal to -6
     *   and if the value are in place  j not equal to -12
     *     c=c+1
     *   I replace the values are in place i that equal to-6
     *      I replace the values are in place i that equal to -12
     */

    public static int[] res(int myGuess, int validGuess, int numofDigits) {
        int[] guessArr = toArray(myGuess, numofDigits);
        int[] validGuessArr = toArray(validGuess, numofDigits);
        int b = 0;
        for (int i = 0; i < numofDigits; i++) {
            if (guessArr[i] == validGuessArr[i]) {
                b++;
                guessArr[i] = -1;
                validGuessArr[i] = -4;

            }
        }

        int c = 0;
        for (int i = 0; i < numofDigits; i++) {
            for (int j = 0; j < numofDigits; j++) {
                if (guessArr[i] == validGuessArr[j]) {
                    c++;
                    guessArr[i] = -6;
                    validGuessArr[j] = -12;
                }
            }
        }
        int[] res = new int[2];
        res[0] = b;
        res[1] = c;
        return res;
    }

    /** executioner function that makes the decision if res is equal by Bulls and Cows
     * from our guess against all the bull and cows from all the main array (all the options)

     * @param res takes the boolean array with 2 length size and present the Bull and Cows from the guess
     * @param b takes the Bulls from out guess
     * @param c takes the Cows from out guess
     * @return return if the result is the same or not if so return's true else false
     */
    public static boolean executioner(int[] res, int b, int c) {
        if (res[0] == b) {
            if (res[1] == c) {
                return true;
            }
        }
        return false;
    }

    /**
     *  The function newguess does:
     *  it takes the boolean array from the main and goes all over the array
     *  index names "i" runs all over the array and return's the first "true" index
     *  if there isn't which can not be it returns -1
     *
     * @param array this array is takes from the auto game called booleanArray
     * @return return the first true index of the array
     */
    public static int newguess(boolean[] array) {
        for (int i = 0; i < array.length; i++) {
            if (array[i]) {
                return i;
            }
        }
            return -1;

    }
}






















































