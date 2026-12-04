package local.stdlib;

import local.core.api.functions.Function1;
import local.core.type.NumberType;
import local.core.type.Type;
import local.runtime.FunctionBuiltInException;
import local.runtime.values.RTNumberValue;
import local.runtime.values.RTValue;

import java.util.List;

public class FunctionSquare extends Function1 {

    @Override
    public RTValue call(RTValue arg1) {
        if (arg1 instanceof RTNumberValue) {
            double value = ((RTNumberValue) arg1).getValue();
            return new RTNumberValue(value * value);
        } else {
            throw new FunctionBuiltInException(getName(), "First argument must be a number");
        }
    }

    @Override
    public String getName() {
        return "square";
    }

    @Override
    public Type getReturnType() {
        return new NumberType();
    }

    @Override
    public List<Type> getFormalArgsType() {
        return List.of(new NumberType());
    }

}
