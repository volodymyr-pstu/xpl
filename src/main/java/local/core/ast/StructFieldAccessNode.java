package local.core.ast;

import local.core.type.Type;
import local.core.visitors.BaseTypeVisitor;
import local.core.visitors.BaseVisitor;
import local.runtime.RuntimeEnvironment;
import local.runtime.values.RTValue;
import local.runtime.visitors.RuntimeVisitor;

public class StructFieldAccessNode extends ExpressionNode {

    private final ExpressionNode struct;
    private final IdentifierNode field;

    public StructFieldAccessNode(ExpressionNode struct, IdentifierNode field) {
        this.struct = struct;
        this.field = field;
    }

    public ExpressionNode getStruct() {
        return struct;
    }

    public IdentifierNode getField() {
        return field;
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
        return struct + "." + field;
    }

    public static class Builder {

        private ExpressionNode struct;
        private IdentifierNode field;

        public Builder setStruct(ExpressionNode struct) {
            this.struct = struct;
            return this;
        }

        public Builder setField(IdentifierNode field) {
            this.field = field;
            return this;
        }

        public StructFieldAccessNode build() {
            return new StructFieldAccessNode(struct, field);
        }

    }

}
