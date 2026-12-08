package local.stdlib.functions;

import local.core.functions.Function2;
import local.core.type.*;
import local.runtime.FunctionBuiltInException;
import local.runtime.values.*;

import java.util.List;

public class FunctionHasField extends Function2 {

    private final String libraryPrefix;

    public FunctionHasField(String libraryPrefix) {
        this.libraryPrefix = libraryPrefix;
    }

    public FunctionHasField(TypeChecker typeChecker) {
        this("");
    }

    @Override
    public RTValue call(RTValue arg1, RTValue arg2) {
        if (arg1 instanceof RTStructValue) {
            final RTStructValue structValue = (RTStructValue) arg1;
            final RTStringValue stringValue = (RTStringValue) arg2;
            return new RTBooleanValue(structValue.hasField(stringValue.getValue()));
        } else {
            throw new FunctionBuiltInException(getName(), "First argument must be a structure");
        }
    }

    @Override
    public String getName() {
        return libraryPrefix + "hasField";
    }

    @Override
    public Type getReturnType() {
        return new BooleanType();
    }

    @Override
    public List<Type> getFormalArgsType() {
        return List.of(new StructType(), new StringType());
    }

}
