package local.core.type;

import java.util.ArrayList;
import java.util.List;

public class StructType extends Type {

    private final List<StructField> fields;

    public StructType(List<StructField> fields) {
        super(TypeId.STRUCT);
        this.fields = fields;
    }

    public StructType() {
        this(new ArrayList<>());
    }

    public List<StructField> getFields() {
        return fields;
    }

}
