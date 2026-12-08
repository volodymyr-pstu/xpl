package local.stdlib.functions;

import local.core.functions.Function1;
import local.core.type.AnyType;
import local.core.type.BooleanType;
import local.core.type.Type;
import local.runtime.values.RTBooleanValue;
import local.runtime.values.RTNumberValue;
import local.runtime.values.RTValue;

import java.util.List;

public class FunctionIsNumber extends Function1 {

    private final String libraryPrefix;

    public FunctionIsNumber(String libraryPrefix) {
        this.libraryPrefix = libraryPrefix;
    }

    public FunctionIsNumber() {
        this("");
    }

    @Override
    public RTValue call(RTValue arg1) {
        return new RTBooleanValue(arg1 instanceof RTNumberValue);
    }

    @Override
    public String getName() {
        return libraryPrefix + "isNumber";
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
