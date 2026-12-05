package local.stdlib.functions;

import local.core.api.functions.Function2;
import local.core.type.*;
import local.runtime.FunctionBuiltInException;
import local.runtime.values.RTBooleanValue;
import local.runtime.values.RTNothingValue;
import local.runtime.values.RTStringValue;
import local.runtime.values.RTValue;

import java.util.List;

public class FunctionTest extends Function2 {

    private final String libraryPrefix;

    public FunctionTest() {
        this("");
    }

    public FunctionTest(String libraryPrefix) {
        this.libraryPrefix = libraryPrefix;
    }

    @Override
    public RTValue call(RTValue arg1, RTValue arg2) {
        if (((RTBooleanValue) arg1).getValue()) {
            return new RTNothingValue();
        } else {
            throw new FunctionBuiltInException(getName(), "statement '" + ((RTStringValue) arg2).getValue() + "' is false");
        }
    }

    @Override
    public String getName() {
        return libraryPrefix + "test";
    }

    @Override
    public Type getReturnType() {
        return new VoidType();
    }

    @Override
    public List<Type> getFormalArgsType() {
        return List.of(new BooleanType(), new StringType());
    }

}
