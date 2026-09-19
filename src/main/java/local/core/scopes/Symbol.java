package local.core.scopes;

import local.core.ast.Node;
import local.core.type.Type;

public class Symbol {

    protected final String name;
    private Type type;
    private Scope scope;
    private Node definitionNode;

    public Symbol(String name, Type type, Node definitionNode) {
        this.name = name;
        this.type = type;
        this.definitionNode = definitionNode;
    }

    public Symbol(String name, Type type) {
        this(name, type, null);
    }

    public Symbol(String name) {
        this(name, null, null);
    }

    public Scope getScope() {
        return scope;
    }

    public void setScope(Scope scope) {
        this.scope = scope;
    }

    public Type getType() {
        return type;
    }

    public void setType(Type type) {
        this.type = type;
    }

    public String getName() {
        return name;
    }

    public Node getDefinitionNode() {
        return definitionNode;
    }

    public void setDefinitionNode(Node definitionNode) {
        this.definitionNode = definitionNode;
    }

}
