package local.core.ast;

import local.core.type.Type;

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

}
