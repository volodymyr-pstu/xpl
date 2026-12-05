package local.runtime;

import local.core.api.functions.BaseFunction;
import local.runtime.values.RTValue;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class RuntimeEnvironment {

    private final Map<String, RTValue> values = new HashMap<>();
    private final RuntimeEnvironment enclosingEnvironment;
    private final Map<String, BaseFunction> builtinFunctions = new HashMap<>();

    public RuntimeEnvironment(RuntimeEnvironment enclosingEnvironment) {
        this.enclosingEnvironment = enclosingEnvironment;
    }

    public RuntimeEnvironment() {
        this(null);
    }

    public RTValue getValue(String name) {
        RTValue value = values.get(name);
        if (value != null) {
            return value;
        } else {
            if (enclosingEnvironment != null) {
                return enclosingEnvironment.getValue(name);
            } else {
                return null;
            }
        }
    }

    public void setValue(String name, RTValue value) {
        if (values.containsKey(name)) {
            values.put(name, value);
        } else {
            if (enclosingEnvironment != null) {
                enclosingEnvironment.setValue(name, value);
            }
        }
    }

    public void createValue(String name, RTValue value) {
        values.put(name, value);
    }

    public void registerBuiltinFunctions(List<BaseFunction> builtinFunctions) {
        for (BaseFunction builtinFunction : builtinFunctions) {
            registerBuiltinFunction(builtinFunction);
        }
    }

    public void registerBuiltinFunction(BaseFunction builtinFunction) {
        if (builtinFunctions.containsKey(builtinFunction.getName())) {
            throw new RuntimeException(builtinFunction.getName() + " is already registered");
        } else {
            builtinFunctions.put(builtinFunction.getName(), builtinFunction);
        }
    }

    public BaseFunction getBuiltinFunction(String name) {
        if (!builtinFunctions.containsKey(name)) {
            if (enclosingEnvironment != null) {
                return enclosingEnvironment.getBuiltinFunction(name);
            } else {
                return null;
            }
        }

        return builtinFunctions.get(name);
    }

}
