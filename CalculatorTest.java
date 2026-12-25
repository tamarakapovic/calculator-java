import static org.junit.jupiter.api.Assertions.assertEquals;

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.junit.jupiter.api.Test;

/**
 * Jedinicni test metode Calculate iz klase Calculator.
 *
 * Metoda Calculate je privatna i rezultat upisuje u staticko polje
 * finalResult, pa je test poziva preko refleksije i zatim cita to polje.
 */
public class CalculatorTest {

    private static final float DELTA = 0.0001f;

    private static float calculate(List<Float> numbers, List<String> operations) throws Exception {
        Method method = Calculator.class.getDeclaredMethod("Calculate", List.class, List.class);
        method.setAccessible(true);
        method.invoke(null, numbers, operations);
        return Calculator.finalResult;
    }

    @Test
    void calculateRespectsOperatorPriority() throws Exception {
        // Izraz 10+5*4+3: mnozenje ima prednost nad sabiranjem
        List<Float> numbers = new ArrayList<>(Arrays.asList(10f, 5f, 4f, 3f));
        List<String> operations = new ArrayList<>(Arrays.asList("+", "*", "+"));

        float result = calculate(numbers, operations);

        assertEquals(33f, result, DELTA);
    }

    @Test
    void calculateAddsTwoNumbers() throws Exception {
        // Izraz 4+5
        List<Float> numbers = new ArrayList<>(Arrays.asList(4f, 5f));
        List<String> operations = new ArrayList<>(Arrays.asList("+"));

        assertEquals(9f, calculate(numbers, operations), DELTA);
    }

    @Test
    void calculateDividesTwoNumbers() throws Exception {
        // Izraz 10/4
        List<Float> numbers = new ArrayList<>(Arrays.asList(10f, 4f));
        List<String> operations = new ArrayList<>(Arrays.asList("/"));

        assertEquals(2.5f, calculate(numbers, operations), DELTA);
    }

    @Test
    void calculateCombinesAllFourOperations() throws Exception {
        // Izraz 20-4*5/2 = 20-10 = 10
        List<Float> numbers = new ArrayList<>(Arrays.asList(20f, 4f, 5f, 2f));
        List<String> operations = new ArrayList<>(Arrays.asList("-", "*", "/"));

        assertEquals(10f, calculate(numbers, operations), DELTA);
    }

    @Test
    void calculateReturnsSingleNumberUnchanged() throws Exception {
        // Samo jedan broj, bez operacija
        List<Float> numbers = new ArrayList<>(Arrays.asList(7f));
        List<String> operations = new ArrayList<>();

        assertEquals(7f, calculate(numbers, operations), DELTA);
    }
}
