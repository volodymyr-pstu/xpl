package local.core.visitors;

import local.core.ast.*;
import local.core.type.Type;

public interface BaseTypeVisitor {

    Type visit(ArrayAccessNode node);
    Type visit(AssignmentExpressionNode node);
    Type visit(AssignmentStatementNode node);
    Type visit(BinaryOperationNode node);
    Type visit(BlockNode node);
    Type visit(BooleanLiteralNode node);
    Type visit(BreakNode node);
    Type visit(CallNode node);
    Type visit(ContinueNode node);
    Type visit(ExtFunctionDefinitionNode node);
    Type visit(FunctionDefinitionNode node);
    Type visit(IdentifierNode node);
    Type visit(IfNode node);
    Type visit(NewOperationNode node);
    Type visit(NothingLiteralNode node);
    Type visit(NullLiteralNode node);
    Type visit(NumberLiteralNode node);
    Type visit(ProgramNode node);
    Type visit(ReturnNode node);
    Type visit(StringLiteralNode node);
    Type visit(StructFieldAccessNode node);
    Type visit(TernaryOperatorNode node);
    Type visit(TypeOperationNode node);
    Type visit(UnaryOperationNode node);
    Type visit(VariableDefinitionNode node);
    Type visit(WhileNode node);

}
