package local.runtime.visitors;

import local.core.ast.*;
import local.core.extensions.XPLExtension;
import local.core.functions.BaseFunction;
import local.core.functions.Function0;
import local.core.functions.Function1;
import local.core.functions.Function2;
import local.core.scopes.FunctionSymbol;
import local.core.scopes.Symbol;
import local.core.type.*;
import local.runtime.RuntimeEnvironment;
import local.runtime.values.*;

import java.util.LinkedList;
import java.util.List;
import java.util.Map;

public class InterpreterVisitor implements RuntimeVisitor {

    private RuntimeEnvironment globalEnvironment;
    private final Map<String, XPLExtension> extensions;
    private final TypeChecker typeChecker;

    public InterpreterVisitor(Map<String, XPLExtension> extensions, TypeChecker typeChecker) {
        this.extensions = extensions;
        this.typeChecker = typeChecker;
    }

    @Override
    public RTValue visit(RuntimeEnvironment environment, ListAccessNode node) {
        final RTValue value = node.getList().visit(environment, this);
        final RTValue index = node.getIndex().visit(environment, this);
        return ((RTListValue) value).getValue((int) ((RTNumberValue) index).getValue());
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
            ((RTListValue) value).setValue((int) ((RTNumberValue) index).getValue(), rightValue);
        } else if (leftExpression instanceof StructFieldAccessNode) {
            final StructFieldAccessNode structFieldAccessNode = ((StructFieldAccessNode) leftExpression);
            IdentifierNode identifierNode = structFieldAccessNode.getField();
            final RTValue struct = structFieldAccessNode.getStruct().visit(environment, this);
            ((RTStructValue) struct).setValue(identifierNode.getName(), rightValue);
        } else {
            throw new InterpreterException(leftExpression + " is not an lvalue");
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
            } break;
            case AND:
            case OR: {
                switch (operator) {
                    case AND: {
                        final boolean leftBooleanValue = ((RTBooleanValue) leftValue).getValue();
                        if (!leftBooleanValue) {
                            return new RTBooleanValue(false);
                        }
                        final boolean rightBooleanValue = ((RTBooleanValue) rightValue).getValue();
                        if (!rightBooleanValue) {
                            return new RTBooleanValue(false);
                        }
                        return new RTBooleanValue(true);
                    }
                    case OR: {
                        final boolean leftBooleanValue = ((RTBooleanValue) leftValue).getValue();
                        if (leftBooleanValue) {
                            return new RTBooleanValue(true);
                        }
                        final boolean rightBooleanValue = ((RTBooleanValue) rightValue).getValue();
                        if (rightBooleanValue) {
                            return new RTBooleanValue(true);
                        }
                        return new RTBooleanValue(false);
                    }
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
        throw new BreakException();
    }

    @Override
    public RTValue visit(RuntimeEnvironment environment, CallNode node) {
        final ExpressionNode expressionNode = node.getCallee();
        final Symbol symbol = expressionNode.getSymbol();
        final FunctionSymbol functionSymbol = (FunctionSymbol) symbol;
        switch (functionSymbol.getTypeFunctionSymbol()) {
            case GENERAL: {
                final RuntimeEnvironment newEnvironment = new RuntimeEnvironment(globalEnvironment);
                final List<Symbol> formalArgs = functionSymbol.getArguments();
                final List<ExpressionNode> actualArgs = node.getArgs();
                for (int i = 0; i < formalArgs.size(); i++) {
                    newEnvironment.createValue(formalArgs.get(i).getName(), actualArgs.get(i).visit(environment, this));
                }
                final FunctionDefinitionNode functionDefinitionNode = (FunctionDefinitionNode) symbol.getDefinitionNode();
                final RTValue result = callGeneralFunction(newEnvironment, functionDefinitionNode.getStatements());
                if (result == null) {
                    throw new InterpreterException("Function '" + functionSymbol.getName() + "' must return a value");
                }
                return result;
            }
            case BUILTIN: {
                final BaseFunction builtinFunction = environment.getBuiltinFunction(functionSymbol.getName());
                final List<RTValue> args = new LinkedList<>();
                for (ExpressionNode arg : node.getArgs()) {
                    args.add(arg.visit(environment, this));
                }
                final RTValue result = callBuiltinFunction(builtinFunction, args);
                if (result == null) {
                    throw new InterpreterException("Function '" + functionSymbol.getName() + "' must return a value");
                }
                return result;
            }
            case EXTENSION: {
                final RuntimeEnvironment extensionEnvironment = new RuntimeEnvironment();
                final FunctionDefinitionNode functionDefinitionNode = (FunctionDefinitionNode) symbol.getDefinitionNode();
                final String extensionName = functionDefinitionNode.getExtensionName().getName();
                extensionEnvironment.registerBuiltinFunctions(extensions.get(extensionName).getBuiltInFunctions());

                final RuntimeEnvironment newEnvironment = new RuntimeEnvironment(extensionEnvironment);
                final List<Symbol> formalArgs = functionSymbol.getArguments();
                final List<ExpressionNode> actualArgs = node.getArgs();
                for (int i = 0; i < formalArgs.size(); i++) {
                    newEnvironment.createValue(formalArgs.get(i).getName(), actualArgs.get(i).visit(environment, this).copy());
                }

                final RTValue result = callGeneralFunction(newEnvironment, functionDefinitionNode.getStatements());
                if (result == null) {
                    throw new InterpreterException("Function '" + functionSymbol.getName() + "' must return a value");
                }
                return result;
            }
        }
        return null;
    }

    @Override
    public RTValue visit(RuntimeEnvironment environment, ContinueNode node) {
        throw new ContinueException();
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
        final RTValue value = node.getCondition().visit(environment, this);
        final boolean conditionValue = ((RTBooleanValue) value).getValue();

        if (conditionValue) {
            node.getThenStatement().visit(environment, this);
        } else {
            StatementNode elseStatement = node.getElseStatement();
            if (elseStatement != null) {
                elseStatement.visit(environment, this);
            }
        }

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
        return new RTNullableValue();
    }

    @Override
    public RTValue visit(RuntimeEnvironment environment, NumberLiteralNode node) {
        return new RTNumberValue(node.getValue());
    }

    @Override
    public RTValue visit(RuntimeEnvironment environment, ProgramNode node) {
        globalEnvironment = environment;

        try {
            for (StatementNode statement : node.getStatements()) {
                statement.visit(environment, this);
            }
        } catch (BreakException e) {
            throw new InterpreterException("You can't use 'break' outside of 'while' loop");
        } catch (ContinueException e) {
            throw new InterpreterException("You can't use 'continue' outside of 'while' loop");
        } catch (ReturnException e) {
            throw new InterpreterException("You can't use 'return' outside of functions");
        }
        return null;
    }

    @Override
    public RTValue visit(RuntimeEnvironment environment, ReturnNode node) {
        throw new ReturnException(node.getExpression().visit(environment, this));
    }

    @Override
    public RTValue visit(RuntimeEnvironment environment, StringLiteralNode node) {
        return new RTStringValue(node.getValue());
    }

    @Override
    public RTValue visit(RuntimeEnvironment environment, StructFieldAccessNode node) {
        final RTValue struct = node.getStruct().visit(environment, this);
        final IdentifierNode identifierNode = node.getField();
        final RTValue value = ((RTStructValue) struct).getValue(identifierNode.getName());
        if (value != null) {
            return value;
        } else {
            throw new InterpreterException("The field '" + identifierNode.getName() + "' of the structure '" + node.getStruct() + "' is not initialized");
        }
    }

    @Override
    public RTValue visit(RuntimeEnvironment environment, TernaryOperatorNode node) {
        final RTValue conditionValue = node.getCondition().visit(environment, this);
        final boolean condition = ((RTBooleanValue) conditionValue).getValue();
        if (condition) {
            return node.getThenExpression().visit(environment, this);
        } else {
            return node.getElseExpression().visit(environment, this);
        }
    }

    @Override
    public RTValue visit(RuntimeEnvironment environment, UnaryOperationNode node) {
        switch (node.getOperator()) {
            case NOT: {
                final RTValue value = node.getExpression().visit(environment, this);
                final boolean booleanValue = ((RTBooleanValue) value).getValue();
                return new RTBooleanValue(!booleanValue);
            }
            case NEG: {
                final RTValue value = node.getExpression().visit(environment, this);
                final double numberValue = ((RTNumberValue) value).getValue();
                return new RTNumberValue(-numberValue);
            }
        }
        return null;
    }

    @Override
    public RTValue visit(RuntimeEnvironment environment, VariableDefinitionNode node) {
        final IdentifierNode name = node.getName();
        final ExpressionNode initValue = node.getExpression();
        environment.createValue(name.getName(), initValue.visit(environment, this));
        return null;
    }

    @Override
    public RTValue visit(RuntimeEnvironment environment, WhileNode node) {
        RTValue value = node.getCondition().visit(environment, this);

        boolean conditionValue = ((RTBooleanValue) value).getValue();
        while (conditionValue) {
            try {
                node.getStatement().visit(environment, this);
            } catch (BreakException e) {
                break;
            } catch (ContinueException ignored) {
            }

            value = node.getCondition().visit(environment, this);
            conditionValue = ((RTBooleanValue) value).getValue();
        }

        return null;
    }

    @Override
    public RTValue visit(RuntimeEnvironment environment, AppendExpressionNode node) {
        final RTValue list = node.getLeftExpression().visit(environment, this);
        final ListType listType = (ListType) list.getType();
        final RTValue value = node.getRightExpression().visit(environment, this);
        if (typeChecker.checkEqualityTypes(listType.getListType(), value.getType())) {
            ((RTListValue) list).addValue(value);
        } else {
            throw new InterpreterException("You can't append " + value + " to " + list);
        }
        return list;
    }

    private RTValue callBuiltinFunction(BaseFunction function, List<RTValue> args) {
        switch (args.size()) {
            case 0: {
                return ((Function0) function).call();
            }
            case 1: {
                return ((Function1) function).call(args.get(0));
            }
            case 2: {
                return ((Function2) function).call(args.get(0), args.get(1));
            }
            default:
                return null;
        }
    }

    private RTValue callGeneralFunction(RuntimeEnvironment environment, List<StatementNode> statements) {
        try {
            final RuntimeEnvironment newEnvironment = new RuntimeEnvironment(environment);
            for (StatementNode statement : statements) {
                statement.visit(newEnvironment, this);
            }
        } catch (BreakException e) {
            throw new InterpreterException("You can't use 'break' outside of 'while' loop");
        } catch (ContinueException e) {
            throw new InterpreterException("You can't use 'continue' outside of 'while' loop");
        } catch (ReturnException e) {
            return e.getValue();
        }

        return null;
    }

}
