package local.core.visitors;

import local.core.ast.*;
import local.core.scopes.*;

public class SymbolTablePopulatingAndResolvingVisitor implements BaseVisitor {

    private Scope currentScope;

    public SymbolTablePopulatingAndResolvingVisitor(Scope currentScope) {
        this.currentScope = currentScope;
    }

    @Override
    public void visit(ArrayAccessNode node) {
        node.getArray().visit(this);
        node.getIndex().visit(this);
    }

    @Override
    public void visit(AssignmentExpressionNode node) {
        node.getLeftExpression().visit(this);
        node.getRightExpression().visit(this);
    }

    @Override
    public void visit(AssignmentStatementNode node) {
        node.getExpression().visit(this);
    }

    @Override
    public void visit(BinaryOperationNode node) {
        node.getLeftExpression().visit(this);
        node.getRightExpression().visit(this);
    }

    @Override
    public void visit(BlockNode node) {
        Scope scope = currentScope;
        currentScope = new LocalScope(currentScope);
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
        node.getCallee().visit(this);
        for (ExpressionNode arg : node.getArgs()) {
            arg.visit(this);
        }
    }

    @Override
    public void visit(ContinueNode node) {
    }

    @Override
    public void visit(DslFunctionDefinitionNode node) {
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
        final LocalScope localScope = new LocalScope(functionScope);
        node.setLocalScope(localScope);
        currentScope = localScope;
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
        final LocalScope localScope = new LocalScope(functionScope);
        node.setLocalScope(localScope);
        currentScope = localScope;
        for (StatementNode statement : node.getStatements()) {
            statement.visit(this);
        }
        currentScope = scope;
    }

    @Override
    public void visit(IdentifierNode node) {
        final String name = node.getName();
        final Symbol symbol = currentScope.resolve(name);
        if (symbol == null) {
            throw new RuntimeException("Couldn't find '" + name + "'");
        }
        node.setSymbol(symbol);
    }

    @Override
    public void visit(IfNode node) {
        node.getCondition().visit(this);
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
        node.getExpression().visit(this);
    }

    @Override
    public void visit(StringLiteralNode node) {
    }

    @Override
    public void visit(StructFieldAccessNode node) {
        node.getStruct().visit(this);
    }

    @Override
    public void visit(TernaryOperatorNode node) {
        node.getCondition().visit(this);
        node.getThenExpression().visit(this);
        node.getElseExpression().visit(this);
    }

    @Override
    public void visit(TypeOperationNode node) {
        node.getExpression().visit(this);
    }

    @Override
    public void visit(UnaryOperationNode node) {
        node.getExpression().visit(this);
    }

    @Override
    public void visit(VariableDefinitionNode node) {
        final IdentifierNode identifier = node.getName();
        final Symbol symbol = new Symbol(identifier.getName(), node.getType(), identifier);
        currentScope.define(symbol);
        identifier.setSymbol(symbol);
        node.getExpression().visit(this);
    }

    @Override
    public void visit(WhileNode node) {
        node.getCondition().visit(this);
        node.getStatement().visit(this);
    }

}
