package local.stdlib.functions;

import local.core.functions.Function1;
import local.core.type.NumberType;
import local.core.type.StringType;
import local.core.type.Type;
import local.runtime.values.RTStringValue;
import local.runtime.values.RTValue;

import java.util.List;

public class FunctionNumToStr extends Function1 {

    private final String libraryPrefix;

    public FunctionNumToStr(String libraryPrefix) {
        this.libraryPrefix = libraryPrefix;
    }

    public FunctionNumToStr() {
        this("");
    }

    @Override
    public RTValue call(RTValue arg1) {
        return new RTStringValue(arg1.toString());
    }

    @Override
    public String getName() {
        return libraryPrefix + "numToStr";
    }

    @Override
    public Type getReturnType() {
        return new StringType();
    }

    @Override
    public List<Type> getFormalArgsType() {
        return List.of(new NumberType());
    }

}
