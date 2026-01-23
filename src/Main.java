public class Main {
    public static void main(String[] args) {
        System.out.println("Welcome to Fill in the Blank! \nOnce you get three wrong or three right, the game will end!\n");
        int correct = 0;
        int incorrect = 0;

        while (correct < 3 &&  incorrect < 3) {
            boolean state = Prithee.ask();
            if (state) {
                correct ++;
            } else  {
                incorrect ++;
            }
        }
        if (correct == 3) {
            System.out.println("\nyou got 3 correct! :)");
        }
        if (incorrect == 3) {
            System.out.println("\nyou got 3 incorrect... try again :(");
        }

    }
}
