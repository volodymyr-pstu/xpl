package local.core.ast;

import local.core.scopes.Symbol;
import local.core.type.Type;
import local.core.visitors.BaseTypeVisitor;
import local.core.visitors.BaseVisitor;
import local.runtime.RuntimeEnvironment;
import local.runtime.values.RTValue;
import local.runtime.visitors.RuntimeVisitor;

public abstract class Node {

    public abstract void visit(BaseVisitor visitor);

    public abstract Type visit(BaseTypeVisitor visitor);

    public abstract RTValue visit(RuntimeEnvironment environment, RuntimeVisitor visitor);

    public void setSymbol(Symbol symbol) {
    }

    public Symbol getSymbol() {
        return null;
    }

}
