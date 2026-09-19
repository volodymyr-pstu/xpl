package local.core.ast;

import local.core.visitors.BaseVisitor;

public class NumberLiteralNode extends ExpressionNode {

    private final double value;

    public NumberLiteralNode(double value) {
        this.value = value;
    }

    public double getValue() {
        return value;
    }

    @Override
    public void visit(BaseVisitor visitor) {
        visitor.visit(this);
    }

}
