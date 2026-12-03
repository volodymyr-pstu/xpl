package local.core.ast;

import local.core.type.Type;
import local.core.visitors.BaseTypeVisitor;
import local.core.visitors.BaseVisitor;
import local.runtime.RuntimeEnvironment;
import local.runtime.values.RTValue;
import local.runtime.visitors.RuntimeVisitor;

public class ListAccessNode extends ExpressionNode {

    private final ExpressionNode list;
    private final ExpressionNode index;

    public ListAccessNode(ExpressionNode list, ExpressionNode index) {
        this.list = list;
        this.index = index;
    }

    public ExpressionNode getList() {
        return list;
    }

    public ExpressionNode getIndex() {
        return index;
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
        return list + "[" + index + "]";
    }

}
