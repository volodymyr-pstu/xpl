package local.stdlib.functions;

import local.core.functions.Function1;
import local.core.type.AnyType;
import local.core.type.BooleanType;
import local.core.type.Type;
import local.runtime.FunctionBuiltInException;
import local.runtime.values.RTBooleanValue;
import local.runtime.values.RTValue;

import java.util.List;

public class FunctionAsBoolean extends Function1 {

    private final String libraryPrefix;

    public FunctionAsBoolean(String libraryPrefix) {
        this.libraryPrefix = libraryPrefix;
    }

    public FunctionAsBoolean() {
        this("");
    }

    @Override
    public RTValue call(RTValue arg1) {
        if (arg1 instanceof RTBooleanValue) {
            return arg1;
        } else {
            throw new FunctionBuiltInException(getName(), "Argument must be boolean");
        }
    }

    @Override
    public String getName() {
        return libraryPrefix + "asBoolean";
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
