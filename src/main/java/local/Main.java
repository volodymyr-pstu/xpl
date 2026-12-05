package local;

import local.stdlib.StdLibrary;
import local.utils.FilesReader;

public class Main {
    public static void main(String[] args) {
        if (args.length == 0) {
            System.err.println("File not found");
            return;
        }

        System.out.println("xPL Compiler");
        System.out.println("-------------");

        XPLCompiler compiler = new XPLCompiler(new FilesReader());
        compiler.addLibrary(new StdLibrary());
        boolean result = compiler.compileFile(args[0]);

        if (result) {
            System.out.println("-------------");
            System.out.println("Compilation of " + args[0] + " is OK.");
        }
    }
}