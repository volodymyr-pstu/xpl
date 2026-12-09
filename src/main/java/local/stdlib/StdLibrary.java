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
                new FunctionKeys(LIBRARY_PREFIX),
                new FunctionIsString(LIBRARY_PREFIX),
                new FunctionIsNumber(LIBRARY_PREFIX),
                new FunctionIsBoolean(LIBRARY_PREFIX),
                new FunctionIsList(LIBRARY_PREFIX),
                new FunctionIsStruct(LIBRARY_PREFIX),
                new FunctionAsBoolean(LIBRARY_PREFIX),
                new FunctionAsString(LIBRARY_PREFIX),
                new FunctionAsNumber(LIBRARY_PREFIX),
                new FunctionAsList(LIBRARY_PREFIX),
                new FunctionAsStruct(LIBRARY_PREFIX),
                new FunctionHasField(LIBRARY_PREFIX),
                new FunctionGetValueOfField(LIBRARY_PREFIX),
                new FunctionNonNull(LIBRARY_PREFIX),
                new FunctionNumToStr(LIBRARY_PREFIX),
                new FunctionStrToNum(LIBRARY_PREFIX),
                new FunctionConcat(LIBRARY_PREFIX)
        );
    }

}
