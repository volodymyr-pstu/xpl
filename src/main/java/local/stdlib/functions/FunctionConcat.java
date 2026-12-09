package local.stdlib.functions;

import local.core.functions.Function2;
import local.core.type.*;
import local.runtime.values.RTStringValue;
import local.runtime.values.RTValue;

import java.util.List;

public class FunctionConcat extends Function2 {

    private final String libraryPrefix;

    public FunctionConcat(String libraryPrefix) {
        this.libraryPrefix = libraryPrefix;
    }

    public FunctionConcat() {
        this("");
    }

    @Override
    public RTValue call(RTValue arg1, RTValue arg2) {
        return new RTStringValue(arg1.toString() + arg2.toString());
    }

    @Override
    public String getName() {
        return libraryPrefix + "concat";
    }

    @Override
    public Type getReturnType() {
        return new StringType();
    }

    @Override
    public List<Type> getFormalArgsType() {
        return List.of(new StringType(), new StringType());
    }

}
