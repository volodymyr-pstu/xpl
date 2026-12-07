package local.stdlib.functions;

import local.core.functions.Function1;
import local.core.type.*;
import local.runtime.FunctionBuiltInException;
import local.runtime.values.*;

import java.util.List;

public class FunctionTypeValue extends Function1 {

    private final String libraryPrefix;

    public FunctionTypeValue(String libraryPrefix) {
        this.libraryPrefix = libraryPrefix;
    }

    public FunctionTypeValue() {
        this("");
    }

    @Override
    public RTValue call(RTValue arg1) {
        if (arg1 instanceof RTNullValue) {
            throw new FunctionBuiltInException(getName(), "Can't detect type of value");
        }

        return new RTStringValue(arg1.getType().toString());
    }

    @Override
    public String getName() {
        return libraryPrefix + "typeValue";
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
