package local.core.visitors;

import local.core.ast.*;
import local.core.type.*;

import java.util.List;

public class TypeCheckerVisitor implements BaseTypeVisitor {

    @Override
    public Type visit(ArrayAccessNode node) {
        Type type = node.getArray().visit(this);
        if (type instanceof ArrayType) {
            final ArrayType arrayType = (ArrayType) type;
            return arrayType.getArrayType();
        } else {
            throw new RuntimeException(node.getArray() + " is not an array");
        }
    }

    @Override
    public Type visit(AssignmentExpressionNode node) {
        final Type leftExpressionType = node.getLeftExpression().visit(this);
        final Type rightExpressionType = node.getLeftExpression().visit(this);
        if (!checkAssignableTypes(leftExpressionType, rightExpressionType)) {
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
                final Type rightExpressionType = node.getLeftExpression().visit(this);
                if ((checkEqualityTypes(leftExpressionType, new NumberType())) &&
                        (checkEqualityTypes(rightExpressionType, new NumberType()))) {
                    return leftExpressionType;
                }
            } break;
            case AND:
            case OR: {
                final Type leftExpressionType = node.getLeftExpression().visit(this);
                final Type rightExpressionType = node.getLeftExpression().visit(this);
                if ((checkEqualityTypes(leftExpressionType, new BooleanType())) &&
                        (checkEqualityTypes(rightExpressionType, new BooleanType()))) {
                    return leftExpressionType;
                }
            } break;
        }
        return null;
    }

    @Override
    public Type visit(BlockNode node) {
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
        return node.getCallee().visit(this);
    }

    @Override
    public Type visit(ContinueNode node) {
        return null;
    }

    @Override
    public Type visit(DslFunctionDefinitionNode node) {
        return null;
    }

    @Override
    public Type visit(FunctionDefinitionNode node) {
        return null;
    }

    @Override
    public Type visit(IdentifierNode node) {
        return node.getSymbol().getType();
    }

    @Override
    public Type visit(IfNode node) {
        final Type conditionType = node.getCondition().visit(this);
        if (!checkEqualityTypes(conditionType, new BooleanType())) {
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
                throw new RuntimeException(structType + " does not have the field '" + fieldName + "'");
            }
        } else {
            throw new RuntimeException(node.getStruct() + " is not a struct");
        }
    }

    @Override
    public Type visit(TernaryOperatorNode node) {
        final Type conditionType = node.getCondition().visit(this);
        if (!checkEqualityTypes(conditionType, new BooleanType())) {
            throw createTypeMismatchException(node, conditionType, new BooleanType());
        }
        final Type thenExpressionType = node.getThenExpression().visit(this);
        final Type elseExpressionType = node.getElseExpression().visit(this);
        if (!checkEqualityTypes(thenExpressionType, elseExpressionType)) {
            throw new RuntimeException(thenExpressionType + " and " + elseExpressionType + " are not equal in " + node);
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
        if (!checkEqualityTypes(typeExpression, new BooleanType())) {
            throw createTypeMismatchException(node, typeExpression, new BooleanType());
        }
        return typeExpression;
    }

    @Override
    public Type visit(VariableDefinitionNode node) {
        Type typeOfIdentifier = node.getName().visit(this);
        Type typeOfExpression = node.getExpression().visit(this);
        if (!checkAssignableTypes(typeOfIdentifier, typeOfExpression)) {
            throw createTypeMismatchException(node, typeOfIdentifier, typeOfExpression);
        }
        return null;
    }

    @Override
    public Type visit(WhileNode node) {
        final Type conditionType = node.getCondition().visit(this);
        if (!checkEqualityTypes(conditionType, new BooleanType())) {
            throw createTypeMismatchException(node, conditionType, new BooleanType());
        }
        node.getStatement().visit(this);
        return null;
    }

    private boolean checkAssignableTypes(Type leftType, Type rightType) {
        if ((leftType == null) || (rightType == null)) {
            throw new RuntimeException("Unknown type");
        }

        if (leftType.getTypeId() == TypeId.ANYTYPE) {
            return true;
        }

        if ((leftType.getTypeId() == TypeId.ARRAY) && (rightType.getTypeId() == TypeId.ARRAY)) {
            final ArrayType arrayTypeLeft = (ArrayType) leftType;
            final ArrayType arrayTypeRight = (ArrayType) rightType;
            return checkAssignableTypes(arrayTypeLeft.getArrayType(), arrayTypeRight.getArrayType());
        }

        if ((leftType.getTypeId() == TypeId.NULLABLE) && (rightType.getTypeId() == TypeId.NULLABLE)) {
            final NullableType nullableTypeLeft = (NullableType) leftType;
            final NullableType nullableTypeRight = (NullableType) rightType;
            if (
                (nullableTypeLeft.getNullableType().getTypeId() == TypeId.NULLABLE) ||
                (nullableTypeRight.getNullableType().getTypeId() == TypeId.NULLABLE)
            ) {
                return false;
            }
            return checkAssignableTypes(nullableTypeLeft.getNullableType(), nullableTypeRight.getNullableType());
        }

        if (
            ((leftType.getTypeId() == TypeId.STRING) && (rightType.getTypeId() == TypeId.STRING)) ||
            ((leftType.getTypeId() == TypeId.NUMBER) && (rightType.getTypeId() == TypeId.NUMBER)) ||
            ((leftType.getTypeId() == TypeId.BOOLEAN) && (rightType.getTypeId() == TypeId.BOOLEAN)) ||
            ((leftType.getTypeId() == TypeId.VOID) && (rightType.getTypeId() == TypeId.VOID))
        ) {
            return true;
        }

        if ((leftType.getTypeId() == TypeId.STRUCT) && (rightType.getTypeId() == TypeId.STRUCT)) {
            final StructType structTypeLeft = (StructType) leftType;
            final StructType structTypeRight = (StructType) rightType;
            final List<StructField> structTypeLeftFields = structTypeLeft.getFields();
            final List<StructField> structTypeRightFields = structTypeRight.getFields();
            if (structTypeLeftFields.size() == structTypeRightFields.size()) {
                for (int i = 0; i < structTypeLeftFields.size(); i++) {
                    StructField fieldLeft = structTypeLeftFields.get(i);
                    StructField fieldRight = structTypeRightFields.get(i);
                    boolean isValidField = ((fieldLeft.getName().equals(fieldRight.getName())) && (checkAssignableTypes(fieldLeft.getType(), fieldRight.getType())));
                    if (!isValidField) {
                        return false;
                    }
                }
                return true;
            } else {
                return structTypeLeftFields.isEmpty();
            }
        }

        return false;
    }

    private boolean checkEqualityTypes(Type leftType, Type rightType) {
        if ((leftType == null) || (rightType == null)) {
            throw new RuntimeException("Unknown type");
        }

        if ((leftType.getTypeId() == TypeId.ARRAY) && (rightType.getTypeId() == TypeId.ARRAY)) {
            final ArrayType arrayTypeLeft = (ArrayType) leftType;
            final ArrayType arrayTypeRight = (ArrayType) rightType;
            return checkEqualityTypes(arrayTypeLeft.getArrayType(), arrayTypeRight.getArrayType());
        }

        if ((leftType.getTypeId() == TypeId.NULLABLE) && (rightType.getTypeId() == TypeId.NULLABLE)) {
            final NullableType nullableTypeLeft = (NullableType) leftType;
            final NullableType nullableTypeRight = (NullableType) rightType;
            if (
                    (nullableTypeLeft.getNullableType().getTypeId() == TypeId.NULLABLE) ||
                    (nullableTypeRight.getNullableType().getTypeId() == TypeId.NULLABLE)
            ) {
                return false;
            }
            return checkEqualityTypes(nullableTypeLeft.getNullableType(), nullableTypeRight.getNullableType());
        }

        if (
                ((leftType.getTypeId() == TypeId.STRING) && (rightType.getTypeId() == TypeId.STRING)) ||
                ((leftType.getTypeId() == TypeId.NUMBER) && (rightType.getTypeId() == TypeId.NUMBER)) ||
                ((leftType.getTypeId() == TypeId.BOOLEAN) && (rightType.getTypeId() == TypeId.BOOLEAN)) ||
                ((leftType.getTypeId() == TypeId.VOID) && (rightType.getTypeId() == TypeId.VOID)) ||
                ((leftType.getTypeId() == TypeId.ANYTYPE) && (rightType.getTypeId() == TypeId.ANYTYPE))
        ) {
            return true;
        }

        if ((leftType.getTypeId() == TypeId.STRUCT) && (rightType.getTypeId() == TypeId.STRUCT)) {
            final StructType structTypeLeft = (StructType) leftType;
            final StructType structTypeRight = (StructType) rightType;
            final List<StructField> structTypeLeftFields = structTypeLeft.getFields();
            final List<StructField> structTypeRightFields = structTypeRight.getFields();
            if (structTypeLeftFields.size() == structTypeRightFields.size()) {
                for (int i = 0; i < structTypeLeftFields.size(); i++) {
                    StructField fieldLeft = structTypeLeftFields.get(i);
                    StructField fieldRight = structTypeRightFields.get(i);
                    boolean isValidField = ((fieldLeft.getName().equals(fieldRight.getName())) && (checkEqualityTypes(fieldLeft.getType(), fieldRight.getType())));
                    if (!isValidField) {
                        return false;
                    }
                }
                return true;
            }
        }

        return false;
    }

    private RuntimeException createTypeMismatchException(Node node, Type leftType, Type rightType) {
        return new RuntimeException("Type mismatch (" + leftType + " and " + rightType + ") => " + node);
    }

}
