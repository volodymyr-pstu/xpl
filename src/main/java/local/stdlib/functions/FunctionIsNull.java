package local.stdlib.functions;

import local.core.functions.Function1;
import local.core.type.AnyType;
import local.core.type.BooleanType;
import local.core.type.Type;
import local.core.type.TypeChecker;
import local.runtime.values.RTBooleanValue;
import local.runtime.values.RTNullValue;
import local.runtime.values.RTValue;

import java.util.List;

public class FunctionIsNull extends Function1 {

    private final String libraryPrefix;

    public FunctionIsNull(String libraryPrefix) {
        this.libraryPrefix = libraryPrefix;
    }

    public FunctionIsNull(TypeChecker typeChecker) {
        this("");
    }

    @Override
    public RTValue call(RTValue arg1) {
        return new RTBooleanValue(arg1 instanceof RTNullValue);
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
        return List.of(new AnyType());
    }

}
