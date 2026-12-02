package local.core.visitors;

import local.core.ast.*;
import local.core.scopes.FunctionSymbol;
import local.core.scopes.Symbol;
import local.core.type.*;

import java.util.List;

public class TypeCheckerVisitor implements BaseTypeVisitor {

    private final TypeChecker typeChecker;

    public TypeCheckerVisitor(TypeChecker typeChecker) {
        this.typeChecker = typeChecker;
    }

    @Override
    public Type visit(ArrayAccessNode node) {
        Type type = node.getArray().visit(this);
        if (type instanceof ArrayType) {
            return ((ArrayType) type).getArrayType();
        } else {
            throw new TypeCheckerException(node.getArray() + " is not an array");
        }
    }

    @Override
    public Type visit(AssignmentExpressionNode node) {
        final Type leftExpressionType = node.getLeftExpression().visit(this);
        final Type rightExpressionType = node.getLeftExpression().visit(this);
        if (!typeChecker.checkAssignableTypes(leftExpressionType, rightExpressionType)) {
            throw createTypeMismatchException(node, leftExpressionType, rightExpressionType);
        }
        return null;
    }

    @Override
    public Type visit(AssignmentStatementNode node) {
        return node.getExpression().visit(this);
    }

    @Override
    public Type visit(BinaryOperationNode node) {
        final BinaryOperator operator = node.getOperator();

        switch (operator) {
            case ADD:
            case SUB:
            case MUL:
            case DIV:
            case MOD:
            case LESS:
            case LESS_EQ:
            case GREATER:
            case GREATER_EQ:
            case EQ:
            case NOT_EQ: {
                final Type leftExpressionType = node.getLeftExpression().visit(this);
                final Type rightExpressionType = node.getRightExpression().visit(this);
                if ((typeChecker.checkEqualityTypes(leftExpressionType, new NumberType())) &&
                        (typeChecker.checkEqualityTypes(rightExpressionType, new NumberType()))) {
                    return leftExpressionType;
                }
            } break;
            case AND:
            case OR: {
                final Type leftExpressionType = node.getLeftExpression().visit(this);
                final Type rightExpressionType = node.getLeftExpression().visit(this);
                if ((typeChecker.checkEqualityTypes(leftExpressionType, new BooleanType())) &&
                        (typeChecker.checkEqualityTypes(rightExpressionType, new BooleanType()))) {
                    return leftExpressionType;
                }
            } break;
        }
        return null;
    }

    @Override
    public Type visit(BlockNode node) {
        for (StatementNode statement : node.getStatements()) {
            statement.visit(this);
        }
        return null;
    }

    @Override
    public Type visit(BooleanLiteralNode node) {
        return new BooleanType();
    }

    @Override
    public Type visit(BreakNode node) {
        return null;
    }

    @Override
    public Type visit(CallNode node) {
        ExpressionNode expressionNode = node.getCallee();
        if (expressionNode instanceof  IdentifierNode) {
            Symbol symbol = ((IdentifierNode) expressionNode).getSymbol();
            if (symbol instanceof FunctionSymbol) {
                FunctionSymbol functionSymbol = (FunctionSymbol) symbol;
                Node functionDefinitionNode = functionSymbol.getDefinitionNode();
                if (functionDefinitionNode instanceof FunctionDefinitionNode) {
                    List<FunctionArgument> functionArgs = ((FunctionDefinitionNode) functionDefinitionNode).getArguments();
                    List<ExpressionNode> callArgs = node.getArgs();
                    if (functionArgs.size() == callArgs.size()) {
                        for (int i = 0; i < functionArgs.size(); i++) {
                            Type formalArgumentType = functionArgs.get(i).getType();
                            Type actualArgumentType = callArgs.get(i).visit(this);
                            if (!typeChecker.checkAssignableTypes(formalArgumentType, actualArgumentType)) {
                                throw createTypeMismatchException(node, formalArgumentType, actualArgumentType);
                            }
                        }
                    } else {
                        throw new TypeCheckerException("Function " + functionSymbol.getName() + " expects " + functionArgs.size() + " arguments but got " + callArgs.size());
                    }
                }
                return functionSymbol.getReturnType();
            }
        } else {
            throw new TypeCheckerException(expressionNode + " is not a function");
        }

        return null;
    }

    @Override
    public Type visit(ContinueNode node) {
        return null;
    }

    @Override
    public Type visit(ExtFunctionDefinitionNode node) {
        for (StatementNode statement : node.getStatements()) {
            statement.visit(this);
        }
        return null;
    }

    @Override
    public Type visit(FunctionDefinitionNode node) {
        for (StatementNode statement : node.getStatements()) {
            statement.visit(this);
        }
        return null;
    }

    @Override
    public Type visit(IdentifierNode node) {
        return node.getSymbol().getType();
    }

    @Override
    public Type visit(IfNode node) {
        final Type conditionType = node.getCondition().visit(this);
        if (!typeChecker.checkEqualityTypes(conditionType, new BooleanType())) {
            throw createTypeMismatchException(node, conditionType, new BooleanType());
        }
        node.getThenStatement().visit(this);
        node.getElseStatement().visit(this);
        return null;
    }

    @Override
    public Type visit(NewOperationNode node) {
        return node.getType();
    }

    @Override
    public Type visit(NothingLiteralNode node) {
        return new VoidType();
    }

    @Override
    public Type visit(NullLiteralNode node) {
        return new NullableType(null);
    }

    @Override
    public Type visit(NumberLiteralNode node) {
        return new NumberType();
    }

    @Override
    public Type visit(ProgramNode node) {
        for (StatementNode statement : node.getStatements()) {
            statement.visit(this);
        }
        return null;
    }

    @Override
    public Type visit(ReturnNode node) {
        return node.getExpression().visit(this);
    }

    @Override
    public Type visit(StringLiteralNode node) {
        return new StringType();
    }

    @Override
    public Type visit(StructFieldAccessNode node) {
        Type type = node.getStruct().visit(this);
        if (type instanceof StructType) {
            final StructType structType = (StructType) type;
            final String fieldName = node.getField().getName();
            if (structType.hasField(fieldName)) {
                return structType.getField(fieldName).getType();
            } else {
                throw new TypeCheckerException(structType + " does not have the field '" + fieldName + "'");
            }
        } else {
            throw new TypeCheckerException(node.getStruct() + " is not a struct");
        }
    }

    @Override
    public Type visit(TernaryOperatorNode node) {
        final Type conditionType = node.getCondition().visit(this);
        if (!typeChecker.checkEqualityTypes(conditionType, new BooleanType())) {
            throw createTypeMismatchException(node, conditionType, new BooleanType());
        }
        final Type thenExpressionType = node.getThenExpression().visit(this);
        final Type elseExpressionType = node.getElseExpression().visit(this);
        if (!typeChecker.checkEqualityTypes(thenExpressionType, elseExpressionType)) {
            throw new TypeCheckerException(thenExpressionType + " and " + elseExpressionType + " are not equal in " + node);
        }
        return thenExpressionType;
    }

    @Override
    public Type visit(TypeOperationNode node) {
        final TypeOperator operator = node.getOperator();
        switch (operator) {
            case IS:
                return new BooleanType();
            case AS:
                return node.getType();
        }
        return null;
    }

    @Override
    public Type visit(UnaryOperationNode node) {
        Type typeExpression = node.getExpression().visit(this);
        if (!typeChecker.checkEqualityTypes(typeExpression, new BooleanType())) {
            throw createTypeMismatchException(node, typeExpression, new BooleanType());
        }
        return typeExpression;
    }

    @Override
    public Type visit(VariableDefinitionNode node) {
        Type typeOfIdentifier = node.getName().visit(this);
        Type typeOfExpression = node.getExpression().visit(this);
        if (!typeChecker.checkAssignableTypes(typeOfIdentifier, typeOfExpression)) {
            throw createTypeMismatchException(node, typeOfIdentifier, typeOfExpression);
        }
        return null;
    }

    @Override
    public Type visit(WhileNode node) {
        final Type conditionType = node.getCondition().visit(this);
        if (!typeChecker.checkEqualityTypes(conditionType, new BooleanType())) {
            throw createTypeMismatchException(node, conditionType, new BooleanType());
        }
        node.getStatement().visit(this);
        return null;
    }

    private TypeCheckerException createTypeMismatchException(Node node, Type leftType, Type rightType) {
        return new TypeCheckerException("Type mismatch (" + leftType + " and " + rightType + ") => " + node);
    }

}
