package local.core.ast;

import local.core.visitors.BaseVisitor;

public class StructFieldAccessNode extends ExpressionNode {

    private final ExpressionNode struct;
    private final IdentifierNode field;

    public StructFieldAccessNode(ExpressionNode struct, IdentifierNode field) {
        this.struct = struct;
        this.field = field;
    }

    public ExpressionNode getStruct() {
        return struct;
    }

    public IdentifierNode getField() {
        return field;
    }

    @Override
    public void visit(BaseVisitor visitor) {
        visitor.visit(this);
    }

}
