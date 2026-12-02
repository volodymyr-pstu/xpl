package local.core.visitors;

import local.core.ast.*;

public interface BaseVisitor {

    void visit(ArrayAccessNode node);
    void visit(AssignmentExpressionNode node);
    void visit(AssignmentStatementNode node);
    void visit(BinaryOperationNode node);
    void visit(BlockNode node);
    void visit(BooleanLiteralNode node);
    void visit(BreakNode node);
    void visit(CallNode node);
    void visit(ContinueNode node);
    void visit(ExtFunctionDefinitionNode node);
    void visit(FunctionDefinitionNode node);
    void visit(IdentifierNode node);
    void visit(IfNode node);
    void visit(NewOperationNode node);
    void visit(NothingLiteralNode node);
    void visit(NullLiteralNode node);
    void visit(NumberLiteralNode node);
    void visit(ProgramNode node);
    void visit(ReturnNode node);
    void visit(StringLiteralNode node);
    void visit(StructFieldAccessNode node);
    void visit(TernaryOperatorNode node);
    void visit(TypeOperationNode node);
    void visit(UnaryOperationNode node);
    void visit(VariableDefinitionNode node);
    void visit(WhileNode node);

}
