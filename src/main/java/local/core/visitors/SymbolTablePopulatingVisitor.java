package local.core.visitors;

import local.core.ast.*;
import local.core.scopes.*;

public class SymbolTablePopulatingVisitor implements BaseVisitor {

    private Scope currentScope;

    public SymbolTablePopulatingVisitor(Scope currentScope) {
        this.currentScope = currentScope;
    }

    @Override
    public void visit(ArrayAccessNode node) {
    }

    @Override
    public void visit(AssignmentExpressionNode node) {
    }

    @Override
    public void visit(AssignmentStatementNode node) {
    }

    @Override
    public void visit(BinaryOperationNode node) {
    }

    @Override
    public void visit(BlockNode node) {
        Scope scope = currentScope;
        currentScope = new LocalScope(currentScope);
        node.setLocalScope(currentScope);
        for (StatementNode statement : node.getStatements()) {
            statement.visit(this);
        }
        currentScope = scope;
    }

    @Override
    public void visit(BooleanLiteralNode node) {
    }

    @Override
    public void visit(BreakNode node) {
    }

    @Override
    public void visit(CallNode node) {
    }

    @Override
    public void visit(ContinueNode node) {
    }

    @Override
    public void visit(ExtFunctionDefinitionNode node) {
        final String functionName = node.getFunctionName().getName();
        final FunctionSymbol functionScope = new FunctionSymbol(functionName, node.getReturnType(), null, node);
        node.setSymbol(functionScope);
        currentScope.define(functionScope);
        for (FunctionArgument argument : node.getArguments()) {
            final IdentifierNode identifier = argument.getName();
            final Symbol symbol = new Symbol(identifier.getName(), argument.getType(), identifier);
            identifier.setSymbol(symbol);
            functionScope.define(symbol);
        }
        final Scope scope = currentScope;
        currentScope = new LocalScope(functionScope);
        node.setBodyScope(currentScope);
        for (StatementNode statement : node.getStatements()) {
            statement.visit(this);
        }
        currentScope = scope;
    }

    @Override
    public void visit(FunctionDefinitionNode node) {
        final String functionName = node.getFunctionName().getName();
        final FunctionSymbol functionScope = new FunctionSymbol(functionName, node.getReturnType(), currentScope, node);
        node.setSymbol(functionScope);
        currentScope.define(functionScope);
        for (FunctionArgument argument : node.getArguments()) {
            final IdentifierNode identifier = argument.getName();
            final Symbol symbol = new Symbol(identifier.getName(), argument.getType(), identifier);
            identifier.setSymbol(symbol);
            functionScope.define(symbol);
        }
        final Scope scope = currentScope;
        currentScope = new LocalScope(functionScope);
        node.setBodyScope(currentScope);
        for (StatementNode statement : node.getStatements()) {
            statement.visit(this);
        }
        currentScope = scope;
    }

    @Override
    public void visit(IdentifierNode node) {
    }

    @Override
    public void visit(IfNode node) {
        node.getThenStatement().visit(this);
        node.getElseStatement().visit(this);
    }

    @Override
    public void visit(NewOperationNode node) {
    }

    @Override
    public void visit(NothingLiteralNode node) {
    }

    @Override
    public void visit(NullLiteralNode node) {
    }

    @Override
    public void visit(NumberLiteralNode node) {
    }

    @Override
    public void visit(ProgramNode node) {
        for (StatementNode statement : node.getStatements()) {
            statement.visit(this);
        }
    }

    @Override
    public void visit(ReturnNode node) {
    }

    @Override
    public void visit(StringLiteralNode node) {
    }

    @Override
    public void visit(StructFieldAccessNode node) {
    }

    @Override
    public void visit(TernaryOperatorNode node) {
    }

    @Override
    public void visit(TypeOperationNode node) {
    }

    @Override
    public void visit(UnaryOperationNode node) {
    }

    @Override
    public void visit(VariableDefinitionNode node) {
        final IdentifierNode identifier = node.getName();
        final Symbol symbol = new Symbol(identifier.getName(), node.getType(), identifier);
        currentScope.define(symbol);
        identifier.setSymbol(symbol);
    }

    @Override
    public void visit(WhileNode node) {
        node.getStatement().visit(this);
    }

}
