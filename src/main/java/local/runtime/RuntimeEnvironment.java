package local.runtime;

import local.runtime.values.RTValue;

import java.util.HashMap;
import java.util.Map;

public class RuntimeEnvironment {

    private final Map<String, RTValue> values = new HashMap<>();
    private final RuntimeEnvironment enclosingScope;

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

}
