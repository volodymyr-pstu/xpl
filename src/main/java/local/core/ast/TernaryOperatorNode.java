package local.core.ast;

import local.core.type.Type;
import local.core.visitors.BaseTypeVisitor;
import local.core.visitors.BaseVisitor;
import local.runtime.RuntimeEnvironment;
import local.runtime.values.RTValue;
import local.runtime.visitors.RuntimeVisitor;

public class TernaryOperatorNode extends ExpressionNode {

    private final ExpressionNode condition;
    private final ExpressionNode thenExpression;
    private final ExpressionNode elseExpression;

    public TernaryOperatorNode(ExpressionNode condition, ExpressionNode thenExpression, ExpressionNode elseExpression) {
        this.condition = condition;
        this.thenExpression = thenExpression;
        this.elseExpression = elseExpression;
    }

    public ExpressionNode getCondition() {
        return condition;
    }

    public ExpressionNode getThenExpression() {
        return thenExpression;
    }

    public ExpressionNode getElseExpression() {
        return elseExpression;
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
        return condition + " ? " + thenExpression + " : " + elseExpression;
    }

    public static class Builder {

        private ExpressionNode condition;
        private ExpressionNode thenExpression;
        private ExpressionNode elseExpression;

        public Builder setCondition(ExpressionNode condition) {
            this.condition = condition;
            return this;
        }

        public Builder setThenExpression(ExpressionNode thenExpression) {
            this.thenExpression = thenExpression;
            return this;
        }

        public Builder setElseExpression(ExpressionNode elseExpression) {
            this.elseExpression = elseExpression;
            return this;
        }

        public TernaryOperatorNode build() {
            return new TernaryOperatorNode(condition, thenExpression, elseExpression);
        }

    }

}
