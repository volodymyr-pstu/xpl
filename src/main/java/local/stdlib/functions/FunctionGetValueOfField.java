package local.stdlib.functions;

import local.core.functions.Function2;
import local.core.type.*;
import local.runtime.values.*;

import java.util.List;

public class FunctionGetValueOfField extends Function2 {

    private final String libraryPrefix;

    public FunctionGetValueOfField(String libraryPrefix) {
        this.libraryPrefix = libraryPrefix;
    }

    public FunctionGetValueOfField() {
        this("");
    }

    @Override
    public RTValue call(RTValue arg1, RTValue arg2) {
        final RTStructValue structValue = (RTStructValue) arg1;
        final RTStringValue stringValue = (RTStringValue) arg2;
        final RTValue result = structValue.getValue(stringValue.getValue());

        if (result == null) {
            return new RTNullableValue();
        }

        if (result instanceof RTNullableValue) {
            return result;
        } else {
            return new RTNullableValue(result, result.getType());
        }
    }

    @Override
    public String getName() {
        return libraryPrefix + "getValueOfField";
    }

    @Override
    public Type getReturnType() {
        return new NullableType(new AnyType());
    }

    @Override
    public List<Type> getFormalArgsType() {
        return List.of(new StructType(), new StringType());
    }

}
