package local.stdlib.functions;

import local.core.functions.Function1;
import local.core.type.*;
import local.runtime.values.RTBooleanValue;
import local.runtime.values.RTNullableValue;
import local.runtime.values.RTValue;

import java.util.List;

public class FunctionIsNull extends Function1 {

    private final String libraryPrefix;

    public FunctionIsNull(String libraryPrefix) {
        this.libraryPrefix = libraryPrefix;
    }

    public FunctionIsNull() {
        this("");
    }

    @Override
    public RTValue call(RTValue arg1) {
        if (arg1 instanceof RTNullableValue) {
            return new RTBooleanValue(((RTNullableValue) arg1).getValue() == null);
        } else {
            return new RTBooleanValue(false);
        }
    }

    @Override
    public String getName() {
        return libraryPrefix + "isNull";
    }

    @Override
    public Type getReturnType() {
        return new BooleanType();
    }

    @Override
    public List<Type> getFormalArgsType() {
        return List.of(new NullableType(new AnyType()));
    }

}
