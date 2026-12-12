package local.stdlib.functions;

import local.core.functions.Function2;
import local.core.type.*;
import local.runtime.FunctionBuiltInException;
import local.runtime.values.RTListValue;
import local.runtime.values.RTNothingValue;
import local.runtime.values.RTValue;

import java.util.List;

public class FunctionAppend extends Function2 {

    private final String libraryPrefix;
    private final TypeChecker typeChecker;

    public FunctionAppend(String libraryPrefix, TypeChecker typeChecker) {
        this.libraryPrefix = libraryPrefix;
        this.typeChecker = typeChecker;
    }

    public FunctionAppend(TypeChecker typeChecker) {
        this("", typeChecker);
    }

    @Override
    public RTValue call(RTValue arg1, RTValue arg2) {
        if (arg1 instanceof RTListValue) {
            final RTListValue listValue = (RTListValue) arg1;
            final Type listType = ((ListType) arg1.getType()).getListType();
            if (listType.getTypeId() == TypeId.ANYTYPE) {
                throw new FunctionBuiltInException(getName(), "You can't assign value to list<anytype>.");
            }
            if (typeChecker.checkAssignableTypes(listType, arg2.getType())) {
                listValue.addValue(arg2);
            } else {
                throw new FunctionBuiltInException(getName(), "Type of the second argument must be the same as a list type.");
            }
        } else {
            throw new FunctionBuiltInException(getName(), "First argument must be a list");
        }
        return new RTNothingValue();
    }

    @Override
    public String getName() {
        return libraryPrefix + "append";
    }

    @Override
    public Type getReturnType() {
        return new VoidType();
    }

    @Override
    public List<Type> getFormalArgsType() {
        return List.of(new ListType(new AnyType()), new AnyType());
    }

}
