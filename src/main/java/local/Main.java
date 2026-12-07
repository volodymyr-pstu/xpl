package local;

import local.extensions.ExampleExtension;
import local.stdlib.StdLibrary;
import local.utils.FilesReader;

public class Main {
    public static void main(String[] args) {
        if (args.length == 0) {
            System.err.println("File not found");
            return;
        }

        System.out.println("xPL Interpreter");
        System.out.println("-------------");

        XPLInterpreter interpreter = new XPLInterpreter(new FilesReader());
        interpreter.addLibrary(new StdLibrary());
        interpreter.addExtension(new ExampleExtension());

        boolean result = interpreter.interpretFile(args[0]);

        if (result) {
            System.out.println("-------------");
            System.out.println("Interpretation of " + args[0] + " is OK.");
        }
    }
}