import local.XPLInterpreter;
import local.stdlib.StdLibrary;
import local.utils.FilesReader;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class XPLInterpreterTests {

    private final String XPL_DIR = "./src/test/resources";
    private final String XPL_EXT = ".xpl";

     private static XPLInterpreter interpreter;

    @BeforeAll
    static void setUp() {
        interpreter = new XPLInterpreter(new FilesReader());
        interpreter.addLibrary(new StdLibrary());
    }

    @Test
    void testXPLFiles() {
        final List<File> xplFiles = new ArrayList<>();

        final File resources = new File(XPL_DIR);
        final File[] listFiles = resources.listFiles();
        if (listFiles != null) {
            for (File file : listFiles) {
                if (file.getName().endsWith(XPL_EXT)) {
                    xplFiles.add(file);
                }
            }
        }

        for (File xplFile : xplFiles) {
            System.out.println("Run test for " + xplFile.getPath());
            assertTrue(interpreter.interpretFile(xplFile.getPath()));
        }
    }

}
