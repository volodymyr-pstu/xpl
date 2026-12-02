package local.runtime.values;

import local.core.type.Type;

public abstract class RTValue {

    protected final Type type;

    public RTValue(Type type) {
        this.type = type;
    }

    public Type getType() {
        return type;
    }

    public abstract RTValue copy();

}
