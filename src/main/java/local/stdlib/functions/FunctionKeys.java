package local.stdlib.functions;

import local.core.functions.Function1;
import local.core.type.*;
import local.runtime.FunctionBuiltInException;
import local.runtime.values.*;

import java.util.List;

public class FunctionKeys extends Function1 {

    private final String libraryPrefix;

    public FunctionKeys(String libraryPrefix) {
        this.libraryPrefix = libraryPrefix;
    }

    public FunctionKeys(TypeChecker typeChecker) {
        this("");
    }

    @Override
    public RTValue call(RTValue arg1) {
        if (arg1 instanceof RTStructValue) {
            RTListValue rtListValue = new RTListValue(new ListType(new StringType()));
            StructType structType = (StructType) arg1.getType();
            for (StructField structField : structType.getFields()) {
                rtListValue.addValue(new RTStringValue(structField.getName()));
            }
            return rtListValue;
        } else {
            throw new FunctionBuiltInException(getName(), "Argument must be a structure");
        }
    }

    @Override
    public String getName() {
        return libraryPrefix + "keys";
    }

    @Override
    public Type getReturnType() {
        return new ListType(new StringType());
    }

    @Override
    public List<Type> getFormalArgsType() {
        return List.of(new StructType());
    }

}
