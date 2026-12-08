package local.stdlib.functions;

import local.core.functions.Function1;
import local.core.type.AnyType;
import local.core.type.ListType;
import local.core.type.Type;
import local.runtime.FunctionBuiltInException;
import local.runtime.values.RTListValue;
import local.runtime.values.RTValue;

import java.util.List;

public class FunctionAsList extends Function1 {

    private final String libraryPrefix;

    public FunctionAsList(String libraryPrefix) {
        this.libraryPrefix = libraryPrefix;
    }

    public FunctionAsList() {
        this("");
    }

    @Override
    public RTValue call(RTValue arg1) {
        if (arg1 instanceof RTListValue) {
            return arg1;
        } else {
            throw new FunctionBuiltInException(getName(), "Argument must be list");
        }
    }

    @Override
    public String getName() {
        return libraryPrefix + "asList";
    }

    @Override
    public Type getReturnType() {
        return new ListType(new AnyType());
    }

    @Override
    public List<Type> getFormalArgsType() {
        return List.of(new AnyType());
    }

}
