package local.core.ast;

import local.core.type.Type;
import local.core.visitors.BaseTypeVisitor;
import local.core.visitors.BaseVisitor;
import local.runtime.RuntimeEnvironment;
import local.runtime.values.RTValue;
import local.runtime.visitors.RuntimeVisitor;

public class TypeOperationNode extends ExpressionNode {

    private final TypeOperator operator;
    private final ExpressionNode expression;
    private final Type type;

    public TypeOperationNode(TypeOperator operator, ExpressionNode expression, Type type) {
        this.operator = operator;
        this.expression = expression;
        this.type = type;
    }

    public TypeOperator getOperator() {
        return operator;
    }

    public ExpressionNode getExpression() {
        return expression;
    }

    public Type getType() {
        return type;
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
        return expression + " " + getOperatorAsString() + " " + type;
    }

    private String getOperatorAsString() {
        switch (operator) {
            case IS:
                return "is";
            case AS:
                return "as";
        }
        return "";
    }

    public static class Builder {

        private TypeOperator operator;
        private ExpressionNode expression;
        private Type type;

        public Builder setOperator(TypeOperator operator) {
            this.operator = operator;
            return this;
        }

        public Builder setExpression(ExpressionNode expression) {
            this.expression = expression;
            return this;
        }

        public Builder setType(Type type) {
            this.type = type;
            return this;
        }

        public TypeOperationNode build() {
            return new TypeOperationNode(operator, expression, type);
        }

    }

}
