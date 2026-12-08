package local.stdlib.functions;

import local.core.functions.Function1;
import local.core.type.AnyType;
import local.core.type.NumberType;
import local.core.type.Type;
import local.runtime.FunctionBuiltInException;
import local.runtime.values.RTNumberValue;
import local.runtime.values.RTValue;

import java.util.List;

public class FunctionAsNumber extends Function1 {

    private final String libraryPrefix;

    public FunctionAsNumber(String libraryPrefix) {
        this.libraryPrefix = libraryPrefix;
    }

    public FunctionAsNumber() {
        this("");
    }

    @Override
    public RTValue call(RTValue arg1) {
        if (arg1 instanceof RTNumberValue) {
            return arg1;
        } else {
            throw new FunctionBuiltInException(getName(), "Argument must be number");
        }
    }

    @Override
    public String getName() {
        return libraryPrefix + "asNumber";
    }

    @Override
    public Type getReturnType() {
        return new NumberType();
    }

    @Override
    public List<Type> getFormalArgsType() {
        return List.of(new AnyType());
    }

}
