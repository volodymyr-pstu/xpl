package local.core.scopes;

import java.util.HashMap;
import java.util.Map;

public abstract class BaseScope implements Scope {

    private final Scope enclosingScope;
    private final Map<String, Symbol> symbols = new HashMap<>();

    public BaseScope(Scope enclosingScope) {
        this.enclosingScope = enclosingScope;
    }

    public Symbol resolve(String name) {
        Symbol symbol = symbols.get(name);
        if (symbol != null) {
            return symbol;
        } else {
            if (enclosingScope != null) {
                return enclosingScope.resolve(name);
            } else {
                return null;
            }
        }
    }

    public void define(Symbol symbol) {
        symbols.put(symbol.getName(), symbol);
        symbol.setScope(this);
    }

    public Scope getEnclosingScope() {
        return enclosingScope;
    }

}
