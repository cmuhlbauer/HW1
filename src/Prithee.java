import java.util.Random;
import java.util.Scanner;

public class Prithee {
    private Random random;
    private Scanner scanner;
    static String sonnet = "Two households, both alike in dignity,\n" +
            "In fair Verona, where we lay our scene,\n" +
            "From ancient grudge break to new mutiny,\n" +
            "Where civil blood makes civil hands unclean.\n" +
            "From forth the fatal loins of these two foes\n" +
            "A pair of star-cross’d lovers take their life;\n" +
            "Whose misadventured piteous overthrows\n" +
            "Do with their death bury their parents’ strife.\n" +
            "The fearful passage of their death-mark’d love,\n" +
            "And the continuance of their parents’ rage,\n" +
            "Which, but their children’s end, nought could remove,\n" +
            "Is now the two hours’ traffic of our stage;\n" +
            "The which if you with patient ears attend,\n" +
            "What here shall miss, our toil shall strive to mend.\n";


    static String[] words = sonnet.split("[,;\\s.\\n]+");

    public Prithee(Random random, Scanner scanner) {
        this.random = random;
        this.scanner = scanner;
    }

    public Prithee() {
        this.random = new Random();
        this.scanner = new Scanner(System.in);
    }


    public boolean ask() {
        //Random random = new Random();
        int randomInt = random.nextInt(words.length); // 106 words in the sonnet
        //Scanner scanner = new Scanner(System.in);

        int index = sonnet.indexOf(words[randomInt]);
        String nextWord = words[randomInt];
        String printSonnet = sonnet.substring(0, index) + "______";
        System.out.println(printSonnet);
        String userWord = scanner.nextLine();

        if (userWord.equalsIgnoreCase(nextWord)) {
            System.out.println("correct! yay!");
            return true;
        }
        System.out.println("incorrect... aw...");
        return false;

    }




}
