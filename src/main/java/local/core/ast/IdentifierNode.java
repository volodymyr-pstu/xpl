package local.core.ast;

import local.core.scopes.Symbol;
import local.core.type.Type;
import local.core.visitors.BaseTypeVisitor;
import local.core.visitors.BaseVisitor;

public class IdentifierNode extends ExpressionNode {

    private final String name;
    private Symbol symbol;

    public IdentifierNode(String name, Symbol symbol) {
        this.name = name;
        this.symbol = symbol;
    }

    public IdentifierNode(String name) {
        this(name, null);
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

    @Override
    public void visit(BaseVisitor visitor) {
        visitor.visit(this);
    }

    @Override
    public Type visit(BaseTypeVisitor visitor) {
        return visitor.visit(this);
    }

    @Override
    public String toString() {
        return name;
    }

}
