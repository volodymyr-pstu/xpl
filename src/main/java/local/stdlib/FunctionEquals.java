package local.stdlib;

import local.core.api.functions.Function2;
import local.core.type.*;
import local.runtime.FunctionBuiltInException;
import local.runtime.values.RTBooleanValue;
import local.runtime.values.RTValue;

import java.util.List;

public class FunctionEquals extends Function2 {

    private final String libraryPrefix;
    private final TypeChecker typeChecker;

    public FunctionEquals(String libraryPrefix, TypeChecker typeChecker) {
        this.libraryPrefix = libraryPrefix;
        this.typeChecker = typeChecker;
    }

    public FunctionEquals(TypeChecker typeChecker) {
        this("", typeChecker);
    }

    @Override
    public RTValue call(RTValue arg1, RTValue arg2) {
        if (typeChecker.checkEqualityTypes(arg1.getType(), arg2.getType())) {
            return new RTBooleanValue(arg1.equals(arg2));
        } else {
            throw new FunctionBuiltInException(getName(), "Type of arguments must be the same type");
        }
    }

    @Override
    public String getName() {
        return libraryPrefix + "equals";
    }

    @Override
    public Type getReturnType() {
        return new BooleanType();
    }

    @Override
    public List<Type> getFormalArgsType() {
        return List.of(new AnyType(), new AnyType());
    }

}
