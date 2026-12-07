package local.core.ast;

import local.core.type.Type;
import local.core.visitors.BaseTypeVisitor;
import local.core.visitors.BaseVisitor;
import local.runtime.RuntimeEnvironment;
import local.runtime.values.RTValue;
import local.runtime.visitors.RuntimeVisitor;

public class BinaryOperationNode extends ExpressionNode {

    private final BinaryOperator operator;
    private final ExpressionNode leftExpression;
    private final ExpressionNode rightExpression;

    public BinaryOperationNode(BinaryOperator operator, ExpressionNode leftExpression, ExpressionNode rightExpression) {
        this.operator = operator;
        this.leftExpression = leftExpression;
        this.rightExpression = rightExpression;
    }

    public BinaryOperator getOperator() {
        return operator;
    }

    public ExpressionNode getLeftExpression() {
        return leftExpression;
    }

    public ExpressionNode getRightExpression() {
        return rightExpression;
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
        return leftExpression + " " + getOperatorAsString() + " " + rightExpression;
    }

    private String getOperatorAsString() {
        switch (operator) {
            case ADD:
                return "+";
            case SUB:
                return "-";
            case MUL:
                return "*";
            case DIV:
                return "/";
            case MOD:
                return "%";
            case LESS:
                return "<";
            case LESS_EQ:
                return "<=";
            case GREATER:
                return ">";
            case GREATER_EQ:
                return ">=";
            case EQ:
                return "==";
            case NOT_EQ:
                return "!=";
            case AND:
                return "&&";
            case OR:
                return "||";
        }
        return "";
    }

    public static class Builder {

        private BinaryOperator operator;
        private ExpressionNode leftExpression;
        private ExpressionNode rightExpression;

        public Builder setOperator(BinaryOperator operator) {
            this.operator = operator;
            return this;
        }

        public Builder setLeftExpression(ExpressionNode expression) {
            leftExpression = expression;
            return this;
        }

        public Builder setRightExpression(ExpressionNode expression) {
            rightExpression = expression;
            return this;
        }

        public BinaryOperationNode build() {
            return new BinaryOperationNode(operator, leftExpression, rightExpression);
        }

    }

}
