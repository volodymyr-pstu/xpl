package local.core.ast;

import local.core.visitors.BaseVisitor;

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

    @Override
    public void visit(BaseVisitor visitor) {
        visitor.visit(this);
    }

}
