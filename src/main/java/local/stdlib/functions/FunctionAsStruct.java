package local.stdlib.functions;

import local.core.functions.Function1;
import local.core.type.AnyType;
import local.core.type.StructType;
import local.core.type.Type;
import local.runtime.FunctionBuiltInException;
import local.runtime.values.RTStructValue;
import local.runtime.values.RTValue;

import java.util.List;

public class FunctionAsStruct extends Function1 {

    private final String libraryPrefix;

    public FunctionAsStruct(String libraryPrefix) {
        this.libraryPrefix = libraryPrefix;
    }

    public FunctionAsStruct() {
        this("");
    }

    @Override
    public RTValue call(RTValue arg1) {
        if (arg1 instanceof RTStructValue) {
            return arg1;
        } else {
            throw new FunctionBuiltInException(getName(), "Argument must be struct");
        }
    }

    @Override
    public String getName() {
        return libraryPrefix + "asStruct";
    }

    @Override
    public Type getReturnType() {
        return new StructType();
    }

    @Override
    public List<Type> getFormalArgsType() {
        return List.of(new AnyType());
    }

}
