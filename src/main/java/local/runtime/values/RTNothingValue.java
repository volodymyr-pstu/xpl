package local.runtime.values;

import local.core.type.VoidType;

public class RTNothingValue extends RTValue {

    public RTNothingValue() {
        super(new VoidType());
    }

    public RTValue copy() {
        return new RTNothingValue();
    }

    @Override
    public String toString() {
        return "nothing";
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }

        if (!(obj instanceof RTNothingValue)) {
            return false;
        }

        return true;
    }

}
