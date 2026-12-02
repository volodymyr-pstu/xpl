package local.core.visitors;

import local.core.ast.*;
import local.core.scopes.Scope;
import local.core.scopes.Symbol;

public class SymbolTableResolvingVisitor implements BaseVisitor {

    private Scope currentScope;

    public SymbolTableResolvingVisitor(Scope currentScope) {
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
        currentScope = node.getLocalScope();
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
    public void visit(ExtFunctionDefinitionNode node) {
        Scope scope = currentScope;
        currentScope = node.getBodyScope();
        for (StatementNode statement : node.getStatements()) {
            statement.visit(this);
        }
        currentScope = scope;
    }

    @Override
    public void visit(FunctionDefinitionNode node) {
        Scope scope = currentScope;
        currentScope = node.getBodyScope();
        for (StatementNode statement : node.getStatements()) {
            statement.visit(this);
        }
        currentScope = scope;
    }

    @Override
    public void visit(IdentifierNode node) {
        final String name = node.getName();
        final Symbol symbol = currentScope.resolve(name);
        if (symbol != null) {
            node.setSymbol(symbol);
            return;
        }

        throw new SymbolTableException("Couldn't find '" + name + "'");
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
        node.getExpression().visit(this);
    }

    @Override
    public void visit(WhileNode node) {
        node.getCondition().visit(this);
        node.getStatement().visit(this);
    }

}
