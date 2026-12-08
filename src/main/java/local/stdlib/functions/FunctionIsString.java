package local.stdlib.functions;

import local.core.functions.Function1;
import local.core.type.*;
import local.runtime.values.*;

import java.util.List;

public class FunctionIsString extends Function1 {

    private final String libraryPrefix;

    public FunctionIsString(String libraryPrefix) {
        this.libraryPrefix = libraryPrefix;
    }

    public FunctionIsString() {
        this("");
    }

    @Override
    public RTValue call(RTValue arg1) {
        return new RTBooleanValue(arg1 instanceof RTStringValue);
    }

    @Override
    public String getName() {
        return libraryPrefix + "isString";
    }

    @Override
    public Type getReturnType() {
        return new BooleanType();
    }

    @Override
    public List<Type> getFormalArgsType() {
        return List.of(new AnyType());
    }

}
