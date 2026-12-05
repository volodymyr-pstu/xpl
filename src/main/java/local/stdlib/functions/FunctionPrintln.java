package local.stdlib.functions;

import local.core.api.functions.Function1;
import local.core.type.AnyType;
import local.core.type.Type;
import local.core.type.VoidType;
import local.runtime.values.RTNothingValue;
import local.runtime.values.RTValue;

import java.util.List;

public class FunctionPrintln extends Function1 {

    private final String libraryPrefix;

    public FunctionPrintln() {
        this("");
    }

    public FunctionPrintln(String libraryPrefix) {
        this.libraryPrefix = libraryPrefix;
    }

    @Override
    public RTValue call(RTValue arg1) {
        System.out.println(arg1.toString());
        return new RTNothingValue();
    }

    @Override
    public String getName() {
        return libraryPrefix + "println";
    }

    @Override
    public Type getReturnType() {
        return new VoidType();
    }

    @Override
    public List<Type> getFormalArgsType() {
        return List.of(new AnyType());
    }

}
