import org.junit.jupiter.api.Test;

import java.util.Random;
import java.util.Scanner;
import static org.junit.jupiter.api.Assertions.*;


public class PritheeTest {
    @Test
    void ask() {
        Random fixedRandom = new Random() { // make next word be 'Two'
            @Override
            public int nextInt(int bound) {
                return 0;
            }
        };

        String input = "two\n";
        Scanner scanner = new Scanner(input);

        Prithee prithee = new Prithee(fixedRandom, scanner);
        boolean result = prithee.ask();
        assertTrue(result, "The guess should be correct");

    }
    @Test
    void askinccorrect() {
        Random fixedRandom = new Random() { // make next word be 'households'
            @Override
            public int nextInt(int bound) {
                return 1;
            }
        };

        String input = "hhhhh\n";
        Scanner scanner = new Scanner(input);

        Prithee prithee = new Prithee(fixedRandom, scanner);
        boolean result = prithee.ask();
        assertFalse(result, "The guess should be incorrect");

    }
}
