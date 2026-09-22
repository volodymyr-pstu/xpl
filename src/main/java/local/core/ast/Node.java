package local.core.ast;

import local.core.scopes.Symbol;
import local.core.type.Type;
import local.core.visitors.BaseTypeVisitor;
import local.core.visitors.BaseVisitor;

public abstract class Node {

    public abstract void visit(BaseVisitor visitor);

    public abstract Type visit(BaseTypeVisitor visitor);

    public void setSymbol(Symbol symbol) {
    }

    public Symbol getSymbol() {
        return null;
    }

}
