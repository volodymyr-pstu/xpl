package local.stdlib;

import local.core.extensions.XPLLibrary;
import local.core.functions.BaseFunction;
import local.core.type.DefaultTypeChecker;
import local.core.type.TypeChecker;
import local.stdlib.functions.*;

import java.util.List;

public class StdLibrary extends XPLLibrary {
    
    private final TypeChecker typeChecker;

    public StdLibrary() {
        super("");
        typeChecker = new DefaultTypeChecker();
    }

    @Override
    public String getName() {
        return "stdlib";
    }

    @Override
    public List<BaseFunction> getFunctions() {
        return List.of(
                new FunctionAppend(getLibraryPrefix(), typeChecker),
                new FunctionLength(getLibraryPrefix()),
                new FunctionPrint(getLibraryPrefix()),
                new FunctionPrintln(getLibraryPrefix()),
                new FunctionTest(getLibraryPrefix()),
                new FunctionEquals(getLibraryPrefix(), typeChecker),
                new FunctionIsNull(getLibraryPrefix()),
                new FunctionKeys(getLibraryPrefix()),
                new FunctionIsString(getLibraryPrefix()),
                new FunctionIsNumber(getLibraryPrefix()),
                new FunctionIsBoolean(getLibraryPrefix()),
                new FunctionIsList(getLibraryPrefix()),
                new FunctionIsStruct(getLibraryPrefix()),
                new FunctionAsBoolean(getLibraryPrefix()),
                new FunctionAsString(getLibraryPrefix()),
                new FunctionAsNumber(getLibraryPrefix()),
                new FunctionAsList(getLibraryPrefix()),
                new FunctionAsStruct(getLibraryPrefix()),
                new FunctionHasField(getLibraryPrefix()),
                new FunctionGetValueOfField(getLibraryPrefix()),
                new FunctionNonNull(getLibraryPrefix()),
                new FunctionNumToStr(getLibraryPrefix()),
                new FunctionStrToNum(getLibraryPrefix()),
                new FunctionConcat(getLibraryPrefix())
        );
    }

}
