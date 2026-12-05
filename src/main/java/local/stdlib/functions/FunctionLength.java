package local.stdlib.functions;

import local.core.api.functions.Function1;
import local.core.type.AnyType;
import local.core.type.ListType;
import local.core.type.NumberType;
import local.core.type.Type;
import local.runtime.FunctionBuiltInException;
import local.runtime.values.RTListValue;
import local.runtime.values.RTNumberValue;
import local.runtime.values.RTValue;

import java.util.List;

public class FunctionLength extends Function1 {

    private final String libraryPrefix;

    public FunctionLength() {
        this("");
    }

    public FunctionLength(String libraryPrefix) {
        this.libraryPrefix = libraryPrefix;
    }

    @Override
    public RTValue call(RTValue arg1) {
        if (arg1 instanceof RTListValue) {
            return new RTNumberValue(((RTListValue) arg1).getSize());
        } else {
            throw new FunctionBuiltInException(getName(), "First argument must be an array");
        }
    }

    @Override
    public String getName() {
        return libraryPrefix + "length";
    }

    @Override
    public Type getReturnType() {
        return new NumberType();
    }

    @Override
    public List<Type> getFormalArgsType() {
        return List.of(new ListType(new AnyType()));
    }

}
