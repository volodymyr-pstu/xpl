package local.stdlib.functions;

import local.core.functions.Function1;
import local.core.type.AnyType;
import local.core.type.NullableType;
import local.core.type.Type;
import local.runtime.FunctionBuiltInException;
import local.runtime.values.RTNullValue;
import local.runtime.values.RTNullableValue;
import local.runtime.values.RTValue;

import java.util.List;

public class FunctionNonNull extends Function1 {

    private final String libraryPrefix;

    public FunctionNonNull(String libraryPrefix) {
        this.libraryPrefix = libraryPrefix;
    }

    public FunctionNonNull() {
        this("");
    }

    @Override
    public RTValue call(RTValue arg1) {
        if (arg1 instanceof RTNullValue) {
            throw new FunctionBuiltInException(getName(), "Argument can't be 'null'");
        }

        if (arg1 instanceof RTNullableValue) {
            return ((RTNullableValue) arg1).getValue();
        } else {
            throw new FunctionBuiltInException(getName(), "Argument must be nullable");
        }
    }

    @Override
    public String getName() {
        return libraryPrefix + "nonNull";
    }

    @Override
    public Type getReturnType() {
        return new AnyType();
    }

    @Override
    public List<Type> getFormalArgsType() {
        return List.of(new NullableType(new AnyType()));
    }

}
