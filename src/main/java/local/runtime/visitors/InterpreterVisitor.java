package local.runtime.visitors;

import local.core.ast.*;
import local.runtime.RuntimeEnvironment;
import local.runtime.values.*;

public class InterpreterVisitor implements RuntimeVisitor {

    @Override
    public RTValue visit(RuntimeEnvironment environment, ArrayAccessNode node) {
        return null;
    }

    @Override
    public RTValue visit(RuntimeEnvironment environment, AssignmentExpressionNode node) {
        RTValue rightValue = node.getRightExpression().visit(environment, this);
        final ExpressionNode leftExpression = node.getLeftExpression();
        if (leftExpression instanceof IdentifierNode) {
            final IdentifierNode identifierNode = (IdentifierNode) leftExpression;
            environment.setValue(identifierNode.getName(), rightValue);
        } else if (leftExpression instanceof ArrayAccessNode) {
            // TODO: Implement this
        } else if (leftExpression instanceof StructFieldAccessNode) {
            // TODO: Implement this
        } else {
            throw new RuntimeException(leftExpression + " is not lvalue");
        }

        return null;
    }

    @Override
    public RTValue visit(RuntimeEnvironment environment, AssignmentStatementNode node) {
        node.getExpression().visit(environment, this);
        return null;
    }

    @Override
    public RTValue visit(RuntimeEnvironment environment, BinaryOperationNode node) {
        return null;
    }

    @Override
    public RTValue visit(RuntimeEnvironment environment, BlockNode node) {
        return null;
    }

    @Override
    public RTValue visit(RuntimeEnvironment environment, BooleanLiteralNode node) {
        return new RTBooleanValue(node.getValue());
    }

    @Override
    public RTValue visit(RuntimeEnvironment environment, BreakNode node) {
        return null;
    }

    @Override
    public RTValue visit(RuntimeEnvironment environment, CallNode node) {
        return null;
    }

    @Override
    public RTValue visit(RuntimeEnvironment environment, ContinueNode node) {
        return null;
    }

    @Override
    public RTValue visit(RuntimeEnvironment environment, ExtFunctionDefinitionNode node) {
        return null;
    }

    @Override
    public RTValue visit(RuntimeEnvironment environment, FunctionDefinitionNode node) {
        return null;
    }

    @Override
    public RTValue visit(RuntimeEnvironment environment, IdentifierNode node) {
        return environment.getValue(node.getName());
    }

    @Override
    public RTValue visit(RuntimeEnvironment environment, IfNode node) {
        return null;
    }

    @Override
    public RTValue visit(RuntimeEnvironment environment, NewOperationNode node) {
        return null;
    }

    @Override
    public RTValue visit(RuntimeEnvironment environment, NothingLiteralNode node) {
        return new RTNothingValue();
    }

    @Override
    public RTValue visit(RuntimeEnvironment environment, NullLiteralNode node) {
        return new RTNullValue();
    }

    @Override
    public RTValue visit(RuntimeEnvironment environment, NumberLiteralNode node) {
        return new RTNumberValue(node.getValue());
    }

    @Override
    public RTValue visit(RuntimeEnvironment environment, ProgramNode node) {
        for (StatementNode statement : node.getStatements()) {
            statement.visit(environment, this);
        }
        return null;
    }

    @Override
    public RTValue visit(RuntimeEnvironment environment, ReturnNode node) {
        return null;
    }

    @Override
    public RTValue visit(RuntimeEnvironment environment, StringLiteralNode node) {
        return new RTStringValue(node.getValue());
    }

    @Override
    public RTValue visit(RuntimeEnvironment environment, StructFieldAccessNode node) {
        return null;
    }

    @Override
    public RTValue visit(RuntimeEnvironment environment, TernaryOperatorNode node) {
        return null;
    }

    @Override
    public RTValue visit(RuntimeEnvironment environment, TypeOperationNode node) {
        return null;
    }

    @Override
    public RTValue visit(RuntimeEnvironment environment, UnaryOperationNode node) {
        return null;
    }

    @Override
    public RTValue visit(RuntimeEnvironment environment, VariableDefinitionNode node) {
        final IdentifierNode name = node.getName();
        final ExpressionNode initValue = node.getExpression();
        environment.setValue(name.getName(), initValue.visit(environment, this));
        return null;
    }

    @Override
    public RTValue visit(RuntimeEnvironment environment, WhileNode node) {
        return null;
    }

}
