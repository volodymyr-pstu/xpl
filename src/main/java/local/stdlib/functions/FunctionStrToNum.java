package local.stdlib.functions;

import local.core.functions.Function1;
import local.core.type.NullableType;
import local.core.type.NumberType;
import local.core.type.StringType;
import local.core.type.Type;
import local.runtime.FunctionBuiltInException;
import local.runtime.values.*;

import java.util.List;

public class FunctionStrToNum extends Function1 {

    private final String libraryPrefix;

    public FunctionStrToNum(String libraryPrefix) {
        this.libraryPrefix = libraryPrefix;
    }

    public FunctionStrToNum() {
        this("");
    }

    @Override
    public RTValue call(RTValue arg1) {
        final String value = ((RTStringValue) arg1).getValue();
        try {
            return new RTNullableValue(new RTNumberValue(Double.parseDouble(value)), new NumberType());
        } catch (NumberFormatException e) {
            return new RTNullValue();
        }
    }

    @Override
    public String getName() {
        return libraryPrefix + "strToNum";
    }

    @Override
    public Type getReturnType() {
        return new NullableType(new NumberType());
    }

    @Override
    public List<Type> getFormalArgsType() {
        return List.of(new StringType());
    }

}
