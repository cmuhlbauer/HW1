import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("Welcome to Fill in the Blank! \nOnce you get three wrong or three right, the game will end!");
        int correct = 0;
        int incorrect = 0;

        Prithee game = new Prithee(new Random(), new Scanner(System.in));


        while (correct < 3 &&  incorrect < 3) {
            boolean state = game.ask();
            if (state) {
                correct ++;
            } else  {
                incorrect ++;
            }
        }
        if (correct == 3) {
            System.out.println("\nyou got 3 correct! :)");
        } else {
            System.out.println("\nyou got 3 incorrect... try again :(");
        }

    }
}
