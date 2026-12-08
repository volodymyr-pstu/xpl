package local.stdlib.functions;

import local.core.functions.Function1;
import local.core.type.BooleanType;
import local.core.type.StructType;
import local.core.type.Type;
import local.runtime.values.RTBooleanValue;
import local.runtime.values.RTStructValue;
import local.runtime.values.RTValue;

import java.util.List;

public class FunctionIsStruct extends Function1 {

    private final String libraryPrefix;

    public FunctionIsStruct(String libraryPrefix) {
        this.libraryPrefix = libraryPrefix;
    }

    public FunctionIsStruct() {
        this("");
    }

    @Override
    public RTValue call(RTValue arg1) {
        return new RTBooleanValue(arg1 instanceof RTStructValue);
    }

    @Override
    public String getName() {
        return libraryPrefix + "isStruct";
    }

    @Override
    public Type getReturnType() {
        return new BooleanType();
    }

    @Override
    public List<Type> getFormalArgsType() {
        return List.of(new StructType());
    }

}
