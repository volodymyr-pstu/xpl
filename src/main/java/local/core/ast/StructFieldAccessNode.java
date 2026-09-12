package local.core.ast;

public class StructFieldAccessNode extends ExpressionNode {

    private final ExpressionNode struct;
    private final ExpressionNode field;

    public StructFieldAccessNode(ExpressionNode struct, ExpressionNode field) {
        this.struct = struct;
        this.field = field;
    }

    public ExpressionNode getStruct() {
        return struct;
    }

    public ExpressionNode getField() {
        return field;
    }

}
