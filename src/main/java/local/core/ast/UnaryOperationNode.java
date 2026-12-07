package local.core.ast;

import local.core.type.Type;
import local.core.visitors.BaseTypeVisitor;
import local.core.visitors.BaseVisitor;
import local.runtime.RuntimeEnvironment;
import local.runtime.values.RTValue;
import local.runtime.visitors.RuntimeVisitor;

public class UnaryOperationNode extends ExpressionNode {

    private final UnaryOperator operator;
    private final ExpressionNode expression;

    public UnaryOperationNode(UnaryOperator operator, ExpressionNode expression) {
        this.operator = operator;
        this.expression = expression;
    }

    public UnaryOperator getOperator() {
        return operator;
    }

    public ExpressionNode getExpression() {
        return expression;
    }

    @Override
    public void visit(BaseVisitor visitor) {
        visitor.visit(this);
    }

    @Override
    public Type visit(BaseTypeVisitor visitor) {
        return visitor.visit(this);
    }

    @Override
    public RTValue visit(RuntimeEnvironment environment, RuntimeVisitor visitor) {
        return visitor.visit(environment, this);
    }

    @Override
    public String toString() {
        return getOperatorAsString() + expression;
    }

    private String getOperatorAsString() {
        switch (operator) {
            case NOT:
                return "!";
            case NEG:
                return "-";
        }
        return "";
    }

    public static class Builder {

        private UnaryOperator operator;
        private ExpressionNode expression;

        public Builder setOperator(UnaryOperator operator) {
            this.operator = operator;
            return this;
        }

        public Builder setExpression(ExpressionNode expression) {
            this.expression = expression;
            return this;
        }

        public UnaryOperationNode build() {
            return new UnaryOperationNode(operator, expression);
        }

    }

}
