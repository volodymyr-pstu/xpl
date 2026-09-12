package local.core.ast;

public class NumberLiteralNode extends ExpressionNode {

    private final double value;

    public NumberLiteralNode(double value) {
        this.value = value;
    }

    public double getValue() {
        return value;
    }

}
