package local.stdlib.functions;

import local.core.functions.Function1;
import local.core.type.AnyType;
import local.core.type.StringType;
import local.core.type.Type;
import local.runtime.FunctionBuiltInException;
import local.runtime.values.RTStringValue;
import local.runtime.values.RTValue;

import java.util.List;

public class FunctionAsString extends Function1 {

    private final String libraryPrefix;

    public FunctionAsString(String libraryPrefix) {
        this.libraryPrefix = libraryPrefix;
    }

    public FunctionAsString() {
        this("");
    }

    @Override
    public RTValue call(RTValue arg1) {
        if (arg1 instanceof RTStringValue) {
            return arg1;
        } else {
            throw new FunctionBuiltInException(getName(), "Argument must be string");
        }
    }

    @Override
    public String getName() {
        return libraryPrefix + "asString";
    }

    @Override
    public Type getReturnType() {
        return new StringType();
    }

    @Override
    public List<Type> getFormalArgsType() {
        return List.of(new AnyType());
    }

}
