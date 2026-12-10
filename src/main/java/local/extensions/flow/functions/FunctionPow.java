package local.extensions.flow.functions;

import local.core.functions.Function2;
import local.core.type.NumberType;
import local.core.type.Type;
import local.runtime.values.RTNumberValue;
import local.runtime.values.RTValue;

import java.util.List;

public class FunctionPow extends Function2 {

    private final String libraryPrefix;

    public FunctionPow(String libraryPrefix) {
        this.libraryPrefix = libraryPrefix;
    }

    public FunctionPow() {
        this("");
    }

    @Override
    public RTValue call(RTValue arg1, RTValue arg2) {
        RTNumberValue numberValue1 = (RTNumberValue) arg1;
        RTNumberValue numberValue2 = (RTNumberValue) arg2;
        return new RTNumberValue(Math.pow(numberValue1.getValue(), numberValue2.getValue()));
    }

    @Override
    public String getName() {
        return libraryPrefix + "pow";
    }

    @Override
    public Type getReturnType() {
        return new NumberType();
    }

    @Override
    public List<Type> getFormalArgsType() {
        return List.of(new NumberType(), new NumberType());
    }

}
