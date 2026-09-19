package local.core.ast;

import local.core.visitors.BaseVisitor;

import java.util.List;

public class CallNode extends ExpressionNode {

    private final ExpressionNode callee;
    private final List<ExpressionNode> args;

    public CallNode(ExpressionNode callee, List<ExpressionNode> args) {
        this.callee = callee;
        this.args = args;
    }

    public ExpressionNode getCallee() {
        return callee;
    }

    public List<ExpressionNode> getArgs() {
        return args;
    }

    @Override
    public void visit(BaseVisitor visitor) {
        visitor.visit(this);
    }

}
