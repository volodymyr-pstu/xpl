package local.core.ast;

import java.util.List;

public class CallExpression extends ExpressionNode {

    private final ExpressionNode callee;
    private final List<ExpressionNode> args;

    public CallExpression(ExpressionNode callee, List<ExpressionNode> args) {
        this.callee = callee;
        this.args = args;
    }

    public ExpressionNode getCallee() {
        return callee;
    }

    public List<ExpressionNode> getArgs() {
        return args;
    }

}
