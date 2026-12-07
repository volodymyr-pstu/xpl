package local.stdlib;

import local.core.extensions.XPLLibrary;
import local.core.functions.BaseFunction;
import local.core.type.DefaultTypeChecker;
import local.core.type.TypeChecker;
import local.stdlib.functions.*;

import java.util.List;

public class StdLibrary implements XPLLibrary {

    private final String LIBRARY_PREFIX = "";
    private final TypeChecker typeChecker;

    public StdLibrary() {
        typeChecker = new DefaultTypeChecker();
    }

    @Override
    public String getName() {
        return "stdlib";
    }

    @Override
    public List<BaseFunction> getFunctions() {
        return List.of(
                new FunctionAppend(LIBRARY_PREFIX, typeChecker),
                new FunctionLength(LIBRARY_PREFIX),
                new FunctionPrint(LIBRARY_PREFIX),
                new FunctionPrintln(LIBRARY_PREFIX),
                new FunctionTest(LIBRARY_PREFIX),
                new FunctionEquals(LIBRARY_PREFIX, typeChecker),
                new FunctionIsNull(LIBRARY_PREFIX),
                new FunctionTypeValue(LIBRARY_PREFIX),
                new FunctionKeys(LIBRARY_PREFIX)
        );
    }

}
