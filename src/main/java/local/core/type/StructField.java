package local.core.type;

public class StructField {

    private final String name;
    private final Type type;

    public StructField(String name, Type type) {
        this.name = name;
        this.type = type;
    }

    public String getName() {
        return name;
    }

    public Type getType() {
        return type;
    }

    @Override
    public String toString() {
        return name + ": " + type;
    }

}
