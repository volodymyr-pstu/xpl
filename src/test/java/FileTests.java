import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class FileTests {

    private final String XPL_EXT = ".xpl";

    private final String path;

    public FileTests(String path) {
        this.path = path;
    }

    public List<String> getFiles() {
        final List<String> xplFiles = new ArrayList<>();

        final File resources = new File(path);
        final File[] listFiles = resources.listFiles();
        if (listFiles != null) {
            Arrays.sort(listFiles);
            for (File file : listFiles) {
                if (file.getName().endsWith(XPL_EXT)) {
                    xplFiles.add(file.getPath());
                }
            }
        }

        return xplFiles;
    }

}
