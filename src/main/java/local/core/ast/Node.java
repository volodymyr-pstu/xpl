package local.core.ast;

import local.core.scopes.Symbol;
import local.core.visitors.BaseVisitor;

public abstract class Node {

    public abstract void visit(BaseVisitor visitor);

    public void setSymbol(Symbol symbol) {
    }

    public Symbol getSymbol() {
        return null;
    }

}
