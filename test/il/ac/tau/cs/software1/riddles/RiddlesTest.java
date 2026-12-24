package il.ac.tau.cs.software1.riddles;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.fail;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.List;

import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;

/*
 * Sanity checks for Part C (Questions 15 - 18): each test runs the program of one riddle,
 * and looks at what it prints.
 *
 * These tests only check the output. They cannot check that you changed only the class B
 * of every riddle: this is checked when we grade.
 */
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class RiddlesTest {

    private static final String PACKAGE = "il.ac.tau.cs.software1.riddles.";

    // Three of the riddles use random numbers, so every program runs many times
    private static final int RUNS = 50;

    /*
     * Runs the main method of the given class with the given arguments,
     * and returns the lines that it printed.
     *
     * The class is looked up by its name while the test runs (instead of simply writing
     * C1.main(...)), so that this file compiles also when a riddle does not compile yet.
     */
    private static List<String> linesPrintedBy(String className, String... args) throws Throwable {
        Class<?> program;
        try {
            program = Class.forName(PACKAGE + className);
        } catch (ClassNotFoundException | LinkageError e) {
            return fail("The riddle \"" + className.substring(0, className.indexOf('.')) + "\" does not compile yet");
        }
        Method main = program.getMethod("main", String[].class);

        PrintStream console = System.out;
        ByteArrayOutputStream printed = new ByteArrayOutputStream();
        System.setOut(new PrintStream(printed));
        try {
            main.invoke(null, (Object) args);
        } catch (InvocationTargetException e) {
            throw e.getCause(); // the exception that the riddle itself threw
        } finally {
            System.out.flush();
            System.setOut(console);
        }
        return printed.toString().lines().toList();
    }

    private static void assertAlwaysPrintsSuccess(String className, String... args) throws Throwable {
        for (int run = 1; run <= RUNS; run++) {
            assertEquals(List.of("success!"), linesPrintedBy(className, args),
                    "what " + className + " printed for the arguments " + List.of(args) + " (run " + run + ")");
        }
    }

    @Test
    @Order(15)
    void q15_firstRiddle() throws Throwable {
        assertAlwaysPrintsSuccess("first.C1", "secret");
        assertAlwaysPrintsSuccess("first.C1", "hello", "world");
        assertAlwaysPrintsSuccess("first.C1", "42");
    }

    @Test
    @Order(16)
    void q16_secondRiddle() throws Throwable {
        assertAlwaysPrintsSuccess("second.C2", "abc");
        assertAlwaysPrintsSuccess("second.C2", "aa", "b");
        assertAlwaysPrintsSuccess("second.C2", "x");
    }

    @Test
    @Order(17)
    void q17_thirdRiddle() throws Throwable {
        assertAlwaysPrintsSuccess("third.C3", "hello");
        assertAlwaysPrintsSuccess("third.C3", "software", "engineering");
    }

    @Test
    @Order(18)
    void q18_fourthRiddle() throws Throwable {
        assertAlwaysPrintsSuccess("fourth.C4", "a", "b", "c");
        assertAlwaysPrintsSuccess("fourth.C4", "one");
        assertAlwaysPrintsSuccess("fourth.C4", "x", "x", "y");
    }
}
