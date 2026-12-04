package local.runtime.visitors;

import local.core.api.functions.BaseFunction;
import local.core.api.functions.Function0;
import local.core.api.functions.Function1;
import local.core.api.functions.Function2;
import local.core.ast.*;
import local.core.scopes.FunctionSymbol;
import local.core.scopes.Symbol;
import local.core.type.ListType;
import local.core.type.StructType;
import local.core.type.Type;
import local.runtime.RuntimeEnvironment;
import local.runtime.values.*;

import java.util.LinkedList;
import java.util.List;

public class InterpreterVisitor implements RuntimeVisitor {

    @Override
    public RTValue visit(RuntimeEnvironment environment, ListAccessNode node) {
        final RTValue value = node.getList().visit(environment, this);
        final RTValue index = node.getIndex().visit(environment, this);
        if ((value instanceof RTListValue) && (index instanceof RTNumberValue)) {
            return ((RTListValue) value).getValue((int) ((RTNumberValue) index).getValue());
        } else {
            throw new InterpreterException(node.getList() + " is not an list");
        }
    }

    @Override
    public RTValue visit(RuntimeEnvironment environment, AssignmentExpressionNode node) {
        final RTValue rightValue = node.getRightExpression().visit(environment, this);
        final ExpressionNode leftExpression = node.getLeftExpression();
        if (leftExpression instanceof IdentifierNode) {
            final IdentifierNode identifierNode = (IdentifierNode) leftExpression;
            environment.setValue(identifierNode.getName(), rightValue);
        } else if (leftExpression instanceof ListAccessNode) {
            final ListAccessNode listAccessNode = (ListAccessNode) leftExpression;
            final RTValue value = listAccessNode.getList().visit(environment, this);
            final RTValue index = listAccessNode.getIndex().visit(environment, this);
            if ((value instanceof RTListValue) && (index instanceof RTNumberValue)) {
                ((RTListValue) value).setValue((int) ((RTNumberValue) index).getValue(), rightValue);
            } else {
                throw new InterpreterException("Index for an array must be a number");
            }
        } else if (leftExpression instanceof StructFieldAccessNode) {
            final StructFieldAccessNode structFieldAccessNode = ((StructFieldAccessNode) leftExpression);
            IdentifierNode identifierNode = structFieldAccessNode.getField();
            final RTValue struct = structFieldAccessNode.getStruct().visit(environment, this);
            if (struct instanceof RTStructValue) {
                ((RTStructValue) struct).setValue(identifierNode.getName(), rightValue);
            } else {
                throw new InterpreterException(structFieldAccessNode.getStruct() + " is not a structure");
            }
        } else {
            throw new InterpreterException(leftExpression + " is not lvalue");
        }

        return rightValue;
    }

    @Override
    public RTValue visit(RuntimeEnvironment environment, AssignmentStatementNode node) {
        node.getExpression().visit(environment, this);
        return null;
    }

    @Override
    public RTValue visit(RuntimeEnvironment environment, BinaryOperationNode node) {
        final RTValue leftValue = node.getLeftExpression().visit(environment, this);
        final RTValue rightValue = node.getRightExpression().visit(environment, this);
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
                if ((leftValue instanceof RTNumberValue) && (rightValue instanceof RTNumberValue)) {
                    final double leftNumberValue = ((RTNumberValue) leftValue).getValue();
                    final double rightNumberValue = ((RTNumberValue) rightValue).getValue();
                    switch (operator) {
                        case ADD:
                            return new RTNumberValue(leftNumberValue + rightNumberValue);
                        case SUB:
                            return new RTNumberValue(leftNumberValue - rightNumberValue);
                        case MUL:
                            return new RTNumberValue(leftNumberValue * rightNumberValue);
                        case DIV:
                            return new RTNumberValue(leftNumberValue / rightNumberValue);
                        case MOD:
                            return new RTNumberValue(leftNumberValue % rightNumberValue);
                        case LESS:
                            return new RTBooleanValue(leftNumberValue < rightNumberValue);
                        case LESS_EQ:
                            return new RTBooleanValue(leftNumberValue <= rightNumberValue);
                        case GREATER:
                            return new RTBooleanValue(leftNumberValue > rightNumberValue);
                        case GREATER_EQ:
                            return new RTBooleanValue(leftNumberValue >= rightNumberValue);
                        case EQ:
                            return new RTBooleanValue(leftNumberValue == rightNumberValue);
                        case NOT_EQ:
                            return new RTBooleanValue(leftNumberValue != rightNumberValue);
                    }
                } else {
                    throw new InterpreterException(node.getLeftExpression() + " or " + node.getRightExpression() + " is not a number");
                }
            } break;
            case AND:
            case OR: {
                if ((leftValue instanceof RTBooleanValue) && (rightValue instanceof RTBooleanValue)) {
                    final boolean leftBooleanValue = ((RTBooleanValue) leftValue).getValue();
                    final boolean rightBooleanValue = ((RTBooleanValue) rightValue).getValue();
                    switch (operator) {
                        case AND:
                            return new RTBooleanValue(leftBooleanValue && rightBooleanValue);
                        case OR:
                            return new RTBooleanValue(leftBooleanValue || rightBooleanValue);
                    }
                } else {
                    throw new InterpreterException(node.getLeftExpression() + " or " + node.getRightExpression() + " is not a number");
                }
            } break;
            default:
                throw new InterpreterException("Unknown binary operator");
        }

        return null;
    }

    @Override
    public RTValue visit(RuntimeEnvironment environment, BlockNode node) {
        final RuntimeEnvironment newEnvironment = new RuntimeEnvironment(environment);
        for (StatementNode statement : node.getStatements()) {
            statement.visit(newEnvironment, this);
        }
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
        final ExpressionNode expressionNode = node.getCallee();
        final Symbol symbol = expressionNode.getSymbol();
        final FunctionSymbol functionSymbol = (FunctionSymbol) symbol;
        switch (functionSymbol.getTypeFunctionSymbol()) {
            case GENERAL: {
                RuntimeEnvironment newEnvironment = new RuntimeEnvironment(environment);
                List<Symbol> formalArgs = functionSymbol.getArguments();
                List<ExpressionNode> actualArgs = node.getArgs();
                for (int i = 0; i < formalArgs.size(); i++) {
                    newEnvironment.setValue(formalArgs.get(i).getName(), actualArgs.get(i).visit(environment, this));
                }
                FunctionDefinitionNode functionDefinitionNode = (FunctionDefinitionNode) symbol.getDefinitionNode();
                return callGeneralFunction(newEnvironment, functionDefinitionNode.getStatements());
            }
            case BUILTIN: {
                BaseFunction builtinFunction = environment.getBuiltinFunction(functionSymbol.getName());
                List<RTValue> args = new LinkedList<>();
                for (ExpressionNode arg : node.getArgs()) {
                    args.add(arg.visit(environment, this));
                }
                return callBuiltinFunction(builtinFunction, args);
            }
            case EXTENSION: {
                // TODO: Implement this
            } break;
        }
        return null;
    }

    @Override
    public RTValue visit(RuntimeEnvironment environment, ContinueNode node) {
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
        final Type type = node.getType();
        switch (type.getTypeId()) {
            case LIST: {
                return new RTListValue((ListType) type);
            }
            case STRUCT: {
                return new RTStructValue((StructType) type);
            }
            default:
                throw new InterpreterException("You can apply 'new' only for list or structure");
        }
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
        return node.getExpression().visit(environment, this);
    }

    @Override
    public RTValue visit(RuntimeEnvironment environment, StringLiteralNode node) {
        return new RTStringValue(node.getValue());
    }

    @Override
    public RTValue visit(RuntimeEnvironment environment, StructFieldAccessNode node) {
        final RTValue struct = node.getStruct().visit(environment, this);
        IdentifierNode identifierNode = node.getField();
        if (struct instanceof RTStructValue) {
            RTValue value = ((RTStructValue) struct).getValue(identifierNode.getName());
            if (value != null) {
                return value;
            } else {
                throw new InterpreterException("The field '" + identifierNode.getName() + "' of the structure '" + node.getStruct() + "' is not initialized");
            }
        } else {
            throw new InterpreterException(node.getStruct() + " is not a structure");
        }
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

    private RTValue callBuiltinFunction(BaseFunction function, List<RTValue> args) {
        if (args.size() == 0) {
            return ((Function0) function).call();
        }

        if (args.size() == 1) {
            return ((Function1) function).call(args.get(0));
        }

        if (args.size() == 2) {
            return ((Function2) function).call(args.get(0), args.get(1));
        }

        return null;
    }

    private RTValue callGeneralFunction(RuntimeEnvironment environment, List<StatementNode> statements) {
        final RuntimeEnvironment newEnvironment = new RuntimeEnvironment(environment);
        RTValue result = null;
        for (StatementNode statement : statements) {
            result = statement.visit(newEnvironment, this);
        }
        return result;
    }

}
