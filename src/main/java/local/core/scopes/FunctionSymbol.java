package local.core.scopes;

import local.core.ast.Node;
import local.core.type.Type;

import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

public class FunctionSymbol extends Symbol implements Scope {

    private final Map<String, Symbol> orderedArgs = new LinkedHashMap<String, Symbol>();
    private final Scope enclosingScope;
    private final Node definitionNode;
    private final TypeFunctionSymbol typeFunction;

    public FunctionSymbol(
            String name,
            Type returnType,
            Scope enclosingScope,
            Node definitionNode,
            TypeFunctionSymbol typeFunction
    ) {
        super(name, returnType);
        this.enclosingScope = enclosingScope;
        this.definitionNode = definitionNode;
        this.typeFunction = typeFunction;
    }

    @Override
    public String getScopeName() {
        return name;
    }

    @Override
    public Scope getEnclosingScope() {
        return enclosingScope;
    }

    @Override
    public Node getDefinitionNode() {
        return definitionNode;
    }

    @Override
    public void define(Symbol symbol) {
        orderedArgs.put(symbol.name, symbol);
        symbol.setScope(this);
    }

    @Override
    public Symbol resolve(String name) {
        final Symbol symbol = orderedArgs.get(name);
        if (symbol != null) {
            return symbol;
        }
        if (getEnclosingScope() != null) {
            return getEnclosingScope().resolve(name);
        }
        return null;
    }

    public Type getReturnType() {
        return getType();
    }

    public TypeFunctionSymbol getTypeFunctionSymbol() {
        return typeFunction;
    }

    public List<Symbol> getArguments() {
        return new LinkedList<>(orderedArgs.values());
    }

}
