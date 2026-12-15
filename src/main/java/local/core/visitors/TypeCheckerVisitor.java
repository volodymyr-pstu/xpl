package local.core.visitors;

import local.core.ast.*;
import local.core.scopes.FunctionSymbol;
import local.core.scopes.Symbol;
import local.core.type.*;
import local.runtime.visitors.InterpreterException;

import java.util.List;

public class TypeCheckerVisitor implements BaseTypeVisitor {

    private final TypeChecker typeChecker;
    private FunctionSymbol functionSymbol;

    public TypeCheckerVisitor(TypeChecker typeChecker) {
        this.typeChecker = typeChecker;
    }

    @Override
    public Type visit(ListAccessNode node) {
        Type listType = node.getList().visit(this);
        Type indexType = node.getIndex().visit(this);
        if (listType instanceof ListType) {
            if (!typeChecker.checkEqualityTypes(indexType, new NumberType())) {
                throw new InterpreterException("Index for a list must be a number");
            }
            return ((ListType) listType).getListType();
        } else {
            throw new TypeCheckerException(node.getList() + " is not a list");
        }
    }

    @Override
    public Type visit(AssignmentExpressionNode node) {
        ExpressionNode leftExpression = node.getLeftExpression();
        final Type leftExpressionType = leftExpression.visit(this);
        final Type rightExpressionType = node.getRightExpression().visit(this);
        if (leftExpression instanceof ListAccessNode) {
            final ListType listType = (ListType) leftExpressionType;
            if (typeChecker.checkEqualityTypes(listType.getListType(), new AnyType())) {
                throw new TypeCheckerException("You can't assign a value to a list of anytype");
            }
        }
        if (leftExpression instanceof IdentifierNode) {
            final IdentifierNode variableDefinitionNode = (IdentifierNode) leftExpression.getSymbol().getDefinitionNode();
            if (variableDefinitionNode.isConst()) {
                throw new TypeCheckerException("You can't assign a value to a constant");
            }
        }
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
            case MOD: {
                final Type leftExpressionType = node.getLeftExpression().visit(this);
                final Type rightExpressionType = node.getRightExpression().visit(this);
                if ((typeChecker.checkEqualityTypes(leftExpressionType, new NumberType())) &&
                        (typeChecker.checkEqualityTypes(rightExpressionType, new NumberType()))) {
                    return new NumberType();
                }
            }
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
                    return new BooleanType();
                } else {
                    throw new TypeCheckerException(operator + " can compare only numbers");
                }
            }
            case AND:
            case OR: {
                final Type leftExpressionType = node.getLeftExpression().visit(this);
                final Type rightExpressionType = node.getRightExpression().visit(this);
                if ((typeChecker.checkEqualityTypes(leftExpressionType, new BooleanType())) &&
                        (typeChecker.checkEqualityTypes(rightExpressionType, new BooleanType()))) {
                    return new BooleanType();
                } else {
                    throw new TypeCheckerException(operator + " can compare only booleans");
                }
            }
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
        final ExpressionNode expressionNode = node.getCallee();
        if (expressionNode instanceof  IdentifierNode) {
            final Symbol symbol = ((IdentifierNode) expressionNode).getSymbol();
            if (symbol instanceof FunctionSymbol) {
                final FunctionSymbol functionSymbol = (FunctionSymbol) symbol;
                final List<Symbol> functionArgs = functionSymbol.getArguments();
                final List<ExpressionNode> callArgs = node.getArgs();
                if (functionArgs.size() == callArgs.size()) {
                    for (int i = 0; i < functionArgs.size(); i++) {
                        final Type formalArgumentType = functionArgs.get(i).getType();
                        final Type actualArgumentType = callArgs.get(i).visit(this);
                        if (!typeChecker.checkAssignableTypes(formalArgumentType, actualArgumentType)) {
                            throw createTypeMismatchException(node, formalArgumentType, actualArgumentType);
                        }
                    }
                } else {
                    throw new TypeCheckerException("Function " + functionSymbol.getName() + " expects " + functionArgs.size() + " arguments but got " + callArgs.size());
                }
                return functionSymbol.getReturnType();
            } else {
                throw new TypeCheckerException(expressionNode + " is not a function");
            }
        } else {
            throw new TypeCheckerException(expressionNode + " must be an identifier");
        }
    }

    @Override
    public Type visit(ContinueNode node) {
        return null;
    }

    @Override
    public Type visit(FunctionDefinitionNode node) {
        functionSymbol = (FunctionSymbol) node.getSymbol();
        for (StatementNode statement : node.getStatements()) {
            statement.visit(this);
        }
        functionSymbol = null;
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
        StatementNode elseStatement = node.getElseStatement();
        if (elseStatement != null) {
            elseStatement.visit(this);
        }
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
        Type type = node.getExpression().visit(this);
        if (typeChecker.checkAssignableTypes(functionSymbol.getReturnType(), type)) {
            return type;
        } else {
            throw new TypeCheckerException("Function '" + functionSymbol.getName() + "' can't return value of type " + type);
        }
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

        Type thenExpressionType = node.getThenExpression().visit(this);
        Type elseExpressionType = node.getElseExpression().visit(this);
        Type returnType = thenExpressionType;

        if ((thenExpressionType.getTypeId() != TypeId.NULLABLE) &&
                (elseExpressionType.getTypeId() == TypeId.NULLABLE)) {
            if (((NullableType) elseExpressionType).getNullableType() == null) {
                elseExpressionType = new NullableType(thenExpressionType);
            }
            thenExpressionType = new NullableType(thenExpressionType);
            returnType = thenExpressionType;
        } else if ((thenExpressionType.getTypeId() == TypeId.NULLABLE) &&
                (elseExpressionType.getTypeId() != TypeId.NULLABLE)) {
            if (((NullableType) thenExpressionType).getNullableType() == null) {
                thenExpressionType = new NullableType(elseExpressionType);
            }
            elseExpressionType = new NullableType(elseExpressionType);
            returnType = elseExpressionType;
        } else if ((thenExpressionType.getTypeId() == TypeId.NULLABLE) &&
                (elseExpressionType.getTypeId() == TypeId.NULLABLE)) {
            if (((NullableType) thenExpressionType).getNullableType() == null) {
                thenExpressionType = new NullableType(((NullableType) elseExpressionType).getNullableType());
                returnType = thenExpressionType;
            } else if (((NullableType) elseExpressionType).getNullableType() == null) {
                elseExpressionType = new NullableType(((NullableType) thenExpressionType).getNullableType());
                returnType = elseExpressionType;
            }
        }

        if (!typeChecker.checkEqualityTypes(thenExpressionType, elseExpressionType)) {
            throw new TypeCheckerException(thenExpressionType + " and " + elseExpressionType + " are not equal in " + node);
        }
        return returnType;
    }

    @Override
    public Type visit(UnaryOperationNode node) {
        Type typeExpression = node.getExpression().visit(this);

        switch (node.getOperator()) {
            case NOT: {
                if (typeChecker.checkEqualityTypes(typeExpression, new BooleanType())) {
                    return new BooleanType();
                } else {
                    throw createTypeMismatchException(node, typeExpression, new BooleanType());
                }
            }
            case NEG: {
                if (typeChecker.checkEqualityTypes(typeExpression, new NumberType())) {
                    return new NumberType();
                } else {
                    throw createTypeMismatchException(node, typeExpression, new NumberType());
                }
            }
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

    @Override
    public Type visit(AppendExpressionNode node) {
        final ExpressionNode leftExpression = node.getLeftExpression();
        final ExpressionNode rightExpression = node.getRightExpression();
        final Type leftExpressionType = leftExpression.visit(this);
        final Type rightExpressionType = rightExpression.visit(this);
        if (leftExpressionType.getTypeId() == TypeId.LIST) {
            final Type listType = ((ListType) leftExpressionType).getListType();
            if (typeChecker.checkEqualityTypes(listType, new AnyType())) {
                throw new TypeCheckerException("You can't append a value to a list of anytype");
            }
            if (!typeChecker.checkAssignableTypes(listType, rightExpressionType)) {
                throw createTypeMismatchException(node, leftExpressionType, rightExpressionType);
            }
            return leftExpressionType;
        } else {
            throw new TypeCheckerException("Left operand must be a list => " + node);
        }
    }

    private TypeCheckerException createTypeMismatchException(Node node, Type leftType, Type rightType) {
        return new TypeCheckerException("Type mismatch (" + leftType + " and " + rightType + ") => " + node);
    }

}
