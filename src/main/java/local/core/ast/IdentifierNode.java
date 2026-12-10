package local.core.ast;

import local.core.scopes.Symbol;
import local.core.type.Type;
import local.core.visitors.BaseTypeVisitor;
import local.core.visitors.BaseVisitor;
import local.runtime.RuntimeEnvironment;
import local.runtime.values.RTValue;
import local.runtime.visitors.RuntimeVisitor;

public class IdentifierNode extends ExpressionNode {

    private boolean isConst = false;
    private final String name;
    private Symbol symbol;

    public IdentifierNode(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public Symbol getSymbol() {
        return symbol;
    }

    public void setSymbol(Symbol symbol) {
        this.symbol = symbol;
    }

    public void setConst(boolean isConst) {
        this.isConst = isConst;
    }

    public boolean isConst() {
        return isConst;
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
        return name;
    }

    public static class Builder {

        private boolean isConst = false;
        private String name;

        public Builder setName(String name) {
            this.name = name;
            return this;
        }

        public Builder setConst(boolean isConst) {
            this.isConst = isConst;
            return this;
        }

        public IdentifierNode build() {
            return new IdentifierNode(name);
        }

    }

}
