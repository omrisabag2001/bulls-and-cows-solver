import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class Ex1Test {

    public static double counter = 0;

    /**
     * test example for 6
     */
    @Test
    void averageFor6Digits() {


        for (int i = 0; i < 100; i++) {
            BP_Server game = new BP_Server();   // Starting the "game-server"
            long myID = 0;             // Your ID should be written here
            int numOfDigits = 6;                // Number of digits [2,6]
            game.startGame(myID, numOfDigits);  // Starting a game
            System.out.println(Ex1.Title + " with code of " + numOfDigits + " digits");
            //manualEx1Game(game);
         Ex1.autoEx1Game(game);
        }
        double avvrage = counter / 100.0;
        System.out.println("this is the avvrage of 6: " + avvrage);


    }

    /**
     * this test runs all over the game by [2,6] digits
     * This test run all over the game by the [2,6] digits
     * and takes the average of 100 guesses for Digits [2,6]
     */
    @Test
    void averageNumbersAll() {


        double sum = 0;
        for (int numofdigits = 2; numofdigits <= 6; numofdigits++) {


            for (int i = 0; i < 100; i++) {
                BP_Server game = new BP_Server();   // Starting the "game-server"
                long myID = 0;             // Your ID should be written here
                int numOfDigits = numofdigits;                // Number of digits [2,6]
                game.startGame(myID, numOfDigits);  // Starting a game
                System.out.println(Ex1.Title + " with code of " + numOfDigits + " digits");
                //manualEx1Game(game);
               Ex1.autoEx1Game(game);
            }
            double average = counter / 100.0;
            counter = 0 ;
            System.out.println("this is the average of numofdigits: " + average);
            sum = average + sum;


        }
        double averageAll =  sum / 5;

        System.out.println("this is the averageAll: " + averageAll);
        assert averageAll < 10;
    }


    /**
     * Tests if the filter function works
     * expected array [96] -  false
     * and array cell [25] - unchanged
     */
    @Test
    void testFilter(){
        boolean[] array1 = new boolean[100];
        java.util.Arrays.fill(array1 , true);
        int guess = 23;
        int numOfDigits = 2;
        int b = 1;
        int c = 0;
        Ex1.filter(array1 , b , c ,numOfDigits,guess);
        int exTrue = 25;
        int exFalse = 96 ;
        assertEquals(array1[exFalse], false);
        assertEquals(array1[exTrue], true);


    }

    /**
     * check's if the function return the right boolean value
     */

    @Test
    void testExecutioner(){

        int [] array1 = {0 , 1 };
        int [] array2 = {1 , 1 };
        int b = 0;
        int c = 1;
        assertEquals(false ,  Ex1.executioner(array2 , b, c) );
        assertEquals(Ex1.executioner(array1 , b, c) , true);


    }

    /**
     * Test's if the function return's the first index that is true
     *
     */
    @Test
    void testNewGuess(){
        boolean[] array3 = {false , true , true};
        boolean[] array4 = {true , false , true };
        assertEquals(1 , Ex1.newguess(array3) );
        assertEquals(Ex1.newguess(array4) , 0);

    }


    /**
     * the test takes 2 integer  and returns Bull and Cows
     */
    @Test
    void testRes(){
        int guess = 302534;
        int validguess  = 175984; // 1 1
    int numofdigits =6;
    int[] array = {1 ,1 };
    assertArrayEquals(array , Ex1.res(validguess , guess , numofdigits));



    }



}

