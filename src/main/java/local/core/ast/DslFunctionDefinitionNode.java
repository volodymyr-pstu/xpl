package local.core.ast;

import local.core.scopes.LocalScope;
import local.core.scopes.Symbol;
import local.core.type.Type;
import local.core.visitors.BaseTypeVisitor;
import local.core.visitors.BaseVisitor;

import java.util.List;

public class DslFunctionDefinitionNode extends StatementNode {

    private final IdentifierNode pluginName;
    private final IdentifierNode functionName;
    private final List<FunctionArgument> arguments;
    private final Type returnType;
    private final List<StatementNode> statements;
    private Symbol symbol;
    private LocalScope localScope;

    public DslFunctionDefinitionNode(IdentifierNode pluginName,
                                     IdentifierNode functionName,
                                     List<FunctionArgument> arguments,
                                     Type returnType,
                                     List<StatementNode> statements,
                                     Symbol symbol,
                                     LocalScope localScope) {
        this.pluginName = pluginName;
        this.functionName = functionName;
        this.arguments = arguments;
        this.returnType = returnType;
        this.statements = statements;
        this.symbol = symbol;
        this.localScope = localScope;
    }

    public DslFunctionDefinitionNode(IdentifierNode pluginName,
                                     IdentifierNode functionName,
                                     List<FunctionArgument> arguments,
                                     Type returnType,
                                     List<StatementNode> statements) {
        this(pluginName, functionName, arguments, returnType, statements, null, null);
    }

    public IdentifierNode getPluginName() {
        return pluginName;
    }

    public IdentifierNode getFunctionName() {
        return functionName;
    }

    public List<FunctionArgument> getArguments() {
        return arguments;
    }

    public Type getReturnType() {
        return returnType;
    }

    public List<StatementNode> getStatements() {
        return statements;
    }

    public Symbol getSymbol() {
        return symbol;
    }

    public void setSymbol(Symbol symbol) {
        this.symbol = symbol;
    }

    public LocalScope getLocalScope() {
        return localScope;
    }

    public void setLocalScope(LocalScope localScope) {
        this.localScope = localScope;
    }

    @Override
    public void visit(BaseVisitor visitor) {
        visitor.visit(this);
    }

    @Override
    public Type visit(BaseTypeVisitor visitor) {
        return visitor.visit(this);
    }

}
