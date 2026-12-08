package local.stdlib.functions;

import local.core.functions.Function1;
import local.core.type.AnyType;
import local.core.type.BooleanType;
import local.core.type.Type;
import local.runtime.values.RTBooleanValue;
import local.runtime.values.RTValue;

import java.util.List;

public class FunctionIsBoolean extends Function1 {

    private final String libraryPrefix;

    public FunctionIsBoolean(String libraryPrefix) {
        this.libraryPrefix = libraryPrefix;
    }

    public FunctionIsBoolean() {
        this("");
    }

    @Override
    public RTValue call(RTValue arg1) {
        return new RTBooleanValue(arg1 instanceof RTBooleanValue);
    }

    @Override
    public String getName() {
        return libraryPrefix + "isBoolean";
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
