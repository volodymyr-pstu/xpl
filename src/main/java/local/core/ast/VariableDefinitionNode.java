package local.core.ast;

import local.core.type.Type;

public class VariableDefinitionNode extends StatementNode {

    private final boolean isConst;
    private final String name;
    private final Type type;
    private final ExpressionNode expression;

    public VariableDefinitionNode(
            boolean isConst,
            String name,
            Type type,
            ExpressionNode expression
    ) {
        this.isConst = isConst;
        this.name = name;
        this.type = type;
        this.expression = expression;
    }

    public boolean isConst() {
        return isConst;
    }

    public String getName() {
        return name;
    }

    public Type getType() {
        return type;
    }

    public ExpressionNode getExpression() {
        return expression;
    }

}
