package local.runtime;

import local.core.api.functions.BaseFunction;
import local.runtime.values.RTValue;

import java.util.HashMap;
import java.util.Map;

public class RuntimeEnvironment {

    private final Map<String, RTValue> values = new HashMap<>();
    private final RuntimeEnvironment enclosingScope;
    private final Map<String, BaseFunction> builtinFunctions = new HashMap<>();

    public RuntimeEnvironment(RuntimeEnvironment enclosingScope) {
        this.enclosingScope = enclosingScope;
    }

    public RuntimeEnvironment() {
        this(null);
    }

    public RTValue getValue(String name) {
        RTValue value = values.get(name);
        if (value != null) {
            return value;
        } else {
            if (enclosingScope != null) {
                return enclosingScope.getValue(name);
            } else {
                return null;
            }
        }
    }

    public void setValue(String name, RTValue value) {
        values.put(name, value);
    }

    public void registerBuiltinFunction(BaseFunction builtinFunction) {
        if (builtinFunctions.containsKey(builtinFunction.getName())) {
            throw new RuntimeException(builtinFunction.getName() + " is already registered");
        } else {
            builtinFunctions.put(builtinFunction.getName(), builtinFunction);
        }
    }

    public BaseFunction getBuiltinFunction(String name) {
        return builtinFunctions.get(name);
    }

}
