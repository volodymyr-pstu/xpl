package local.runtime.visitors;

import local.core.ast.*;
import local.runtime.RuntimeEnvironment;
import local.runtime.values.RTValue;

public interface RuntimeVisitor {

    RTValue visit(RuntimeEnvironment environment, ArrayAccessNode node);
    RTValue visit(RuntimeEnvironment environment, AssignmentExpressionNode node);
    RTValue visit(RuntimeEnvironment environment, AssignmentStatementNode node);
    RTValue visit(RuntimeEnvironment environment, BinaryOperationNode node);
    RTValue visit(RuntimeEnvironment environment, BlockNode node);
    RTValue visit(RuntimeEnvironment environment, BooleanLiteralNode node);
    RTValue visit(RuntimeEnvironment environment, BreakNode node);
    RTValue visit(RuntimeEnvironment environment, CallNode node);
    RTValue visit(RuntimeEnvironment environment, ContinueNode node);
    RTValue visit(RuntimeEnvironment environment, ExtFunctionDefinitionNode node);
    RTValue visit(RuntimeEnvironment environment, FunctionDefinitionNode node);
    RTValue visit(RuntimeEnvironment environment, IdentifierNode node);
    RTValue visit(RuntimeEnvironment environment, IfNode node);
    RTValue visit(RuntimeEnvironment environment, NewOperationNode node);
    RTValue visit(RuntimeEnvironment environment, NothingLiteralNode node);
    RTValue visit(RuntimeEnvironment environment, NullLiteralNode node);
    RTValue visit(RuntimeEnvironment environment, NumberLiteralNode node);
    RTValue visit(RuntimeEnvironment environment, ProgramNode node);
    RTValue visit(RuntimeEnvironment environment, ReturnNode node);
    RTValue visit(RuntimeEnvironment environment, StringLiteralNode node);
    RTValue visit(RuntimeEnvironment environment, StructFieldAccessNode node);
    RTValue visit(RuntimeEnvironment environment, TernaryOperatorNode node);
    RTValue visit(RuntimeEnvironment environment, TypeOperationNode node);
    RTValue visit(RuntimeEnvironment environment, UnaryOperationNode node);
    RTValue visit(RuntimeEnvironment environment, VariableDefinitionNode node);
    RTValue visit(RuntimeEnvironment environment, WhileNode node);

}
