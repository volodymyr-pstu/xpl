import local.XPLInterpreter;
import local.stdlib.StdLibrary;
import local.utils.FilesReader;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class XPLInterpreterTests {

    private static XPLInterpreter interpreter;

    private final List<String> paths = List.of(
            "./src/test/resources/general",
            "./src/test/resources/types"
    );

    @BeforeAll
    static void setUp() {
        interpreter = new XPLInterpreter(new FilesReader());
        interpreter.addLibrary(new StdLibrary());
    }

    @Test
    void testXPLFiles() {
        for (String path : paths) {
            final FileTests fileTests = new FileTests(path);
            for (String xplFile : fileTests.getFiles()) {
                System.out.println("Run test for " + xplFile);
                assertTrue(interpreter.interpretFile(xplFile));
            }
        }
    }

}
