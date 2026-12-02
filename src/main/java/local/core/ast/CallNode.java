package local.core.ast;

import local.core.type.Type;
import local.core.visitors.BaseTypeVisitor;
import local.core.visitors.BaseVisitor;
import local.runtime.RuntimeEnvironment;
import local.runtime.values.RTValue;
import local.runtime.visitors.RuntimeVisitor;

import java.util.List;
import java.util.StringJoiner;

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
        StringJoiner argsJoiner = new StringJoiner(", ");
        for (ExpressionNode arg : args) {
            argsJoiner.add(arg.toString());
        }
        return callee.toString() + "(" + argsJoiner + ")";
    }

}
