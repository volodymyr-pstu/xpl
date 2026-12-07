package local.core.ast;

import local.core.type.Type;
import local.core.visitors.BaseTypeVisitor;
import local.core.visitors.BaseVisitor;
import local.runtime.RuntimeEnvironment;
import local.runtime.values.RTValue;
import local.runtime.visitors.RuntimeVisitor;

public class NewOperationNode extends ExpressionNode {

    private final Type type;

    public NewOperationNode(Type type) {
        this.type = type;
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
        return "new " + type;
    }

    public static class Builder {

        private Type type;

        public Builder setType(Type type) {
            this.type = type;
            return this;
        }

        public NewOperationNode build() {
            return new NewOperationNode(type);
        }

    }

}
