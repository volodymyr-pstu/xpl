import local.XPLInterpreter;
import local.stdlib.StdLibrary;
import local.utils.FilesReader;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class XPLInterpreterTests {

    private static final String XPL_DIR = "./src/test/resources/general";

    private static FileTests fileTests;
    private static XPLInterpreter interpreter;

    @BeforeAll
    static void setUp() {
        fileTests = new FileTests(XPL_DIR);
        interpreter = new XPLInterpreter(new FilesReader());
        interpreter.addLibrary(new StdLibrary());
    }

    @Test
    void testXPLFiles() {
//        for (String xplFile : fileTests.getFiles()) {
//            System.out.println("Run test for " + xplFile);
//            assertTrue(interpreter.interpretFile(xplFile));
//        }
        assertTrue(interpreter.interpretFile("./src/test/resources/general/app7.xpl"));
    }

}
