package local.core.ast;

import local.core.type.Type;
import local.core.visitors.BaseTypeVisitor;
import local.core.visitors.BaseVisitor;
import local.runtime.RuntimeEnvironment;
import local.runtime.values.RTValue;
import local.runtime.visitors.RuntimeVisitor;

public class VariableDefinitionNode extends StatementNode {

    private final boolean isConst;
    private final IdentifierNode name;
    private final Type type;
    private final ExpressionNode expression;

    public VariableDefinitionNode(boolean isConst,
                                  IdentifierNode name,
                                  Type type,
                                  ExpressionNode expression) {
        this.isConst = isConst;
        name.setConst(isConst);
        this.name = name;
        this.type = type;
        this.expression = expression;
    }

    public boolean isConst() {
        return isConst;
    }

    public IdentifierNode getName() {
        return name;
    }

    public Type getType() {
        return type;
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
        return (isConst ? "const" : "var") + " " + name + ": " + type + " = " + expression + ";";
    }

}
