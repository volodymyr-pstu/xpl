package local.stdlib.functions;

import local.core.functions.Function1;
import local.core.type.AnyType;
import local.core.type.NullableType;
import local.core.type.Type;
import local.runtime.FunctionBuiltInException;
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
        if (arg1 instanceof RTNullableValue) {
            RTValue value = ((RTNullableValue) arg1).getValue();
            if (value == null) {
                throw new FunctionBuiltInException(getName(), "Argument can't be 'null'");
            } else {
                return value;
            }
        } else {
            return arg1;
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
