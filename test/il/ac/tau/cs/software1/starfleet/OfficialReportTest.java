package il.ac.tau.cs.software1.starfleet;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.fail;

import java.io.File;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.concurrent.TimeUnit;

import org.junit.jupiter.api.Test;

/*
 * An end-to-end test of the model (Part A): it runs the program StarfleetManagerTester, which
 * prints the official report about the sample fleet, and compares what the program prints
 * with the file resources/starfleet/StarfleetManagerTester-Output.txt, line by line.
 *
 * The unit tests check one class at a time, with small examples. This test checks that all
 * of the model works together: it passes only when Questions 1 - 10 are solved.
 *
 * The program runs in a new Java process (as if you ran it yourself), and not inside the
 * process of the tests. The reason: the maintenance cost of a stealth cruiser depends on the
 * number of stealth cruisers that were created so far, and the other tests create some too.
 * You do not need to understand how the process is started.
 */
class OfficialReportTest {

    private static final String EXPECTED_OUTPUT = "resources/starfleet/StarfleetManagerTester-Output.txt";

    @Test
    void endToEnd_officialReportOfTheSampleFleet() throws Exception {
        List<String> expected = Files.readAllLines(Path.of(EXPECTED_OUTPUT), StandardCharsets.UTF_8);

        List<String> actual = linesPrintedByANewProcessOf(StarfleetManagerTester.class);

        for (int i = 0; i < Math.min(expected.size(), actual.size()); i++) {
            assertEquals(expected.get(i), actual.get(i), "line " + (i + 1) + " of the report");
        }
        assertEquals(expected.size(), actual.size(), "the number of lines of the report");
    }

    // Runs the main method of the given class in a new Java process, with the same compiled
    // classes as this test, and returns the lines that it printed
    private static List<String> linesPrintedByANewProcessOf(Class<?> program) throws Exception {
        String java = Path.of(System.getProperty("java.home"), "bin", "java").toString();
        // The directory that the class of the program was loaded from
        String classes = new File(program.getProtectionDomain().getCodeSource().getLocation().toURI()).getPath();
        File errors = File.createTempFile("starfleet-report", ".err");
        try {
            Process process = new ProcessBuilder(java, "-cp", classes, program.getName())
                    .redirectError(errors)
                    .start();
            String printed = new String(process.getInputStream().readAllBytes(), StandardCharsets.UTF_8);
            assertTrue(process.waitFor(60, TimeUnit.SECONDS), "the program did not end within a minute");
            if (process.exitValue() != 0) {
                fail("The program " + program.getSimpleName() + " failed:\n"
                        + Files.readString(errors.toPath(), StandardCharsets.UTF_8));
            }
            return printed.lines().toList();
        } finally {
            errors.delete();
        }
    }
}
