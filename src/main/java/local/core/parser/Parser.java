package local.core.parser;

import local.core.ast.*;
import local.core.external.XPLPlugin;
import local.core.type.*;
import local.core.tokens.Token;
import local.core.tokens.TokenType;

import java.util.*;

public class Parser {

    private final Map<String, XPLPlugin> plugins = new HashMap<>();
    private Token currentToken;
    private Iterator<Token> iterator;

    public void register(XPLPlugin plugin) {
        plugins.put(plugin.getName(), plugin);
    }

    public ProgramNode parse(List<Token> tokens) throws ParserException {
        final List<Token> listOfTokens = (tokens == null ? new LinkedList<>() : tokens);
        iterator = listOfTokens.iterator();
        moveToNextToken();
        return parseProgram();
    }

    private ProgramNode parseProgram() throws ParserException {
        final ProgramNode programNode = new ProgramNode();

        while (!isCurrentToken(TokenType.EOF)) {
            programNode.addStatement(parseStatement());
        }

        return programNode;
    }

    private StatementNode parseStatement() throws ParserException {
        if ((isCurrentToken(TokenType.VAR)) || (isCurrentToken(TokenType.CONST))) {
            return parseVariableDefinition();
        } else if (isCurrentToken(TokenType.FUNCTION)) {
            return parseFunctionDefinition();
        } else if (isCurrentToken(TokenType.IF)) {
            return parseIf();
        } else if (isCurrentToken(TokenType.WHILE)) {
            return parseWhile();
        } else if (isCurrentToken(TokenType.FOREACH)) {
            return parseForeach();
        } else if (isCurrentToken(TokenType.L_BRACE)) {
            return parseBlock();
        } else if (isCurrentToken(TokenType.RETURN)) {
            return parseReturn();
        } else if (isCurrentToken(TokenType.BREAK)) {
            return parseBreak();
        } else if (isCurrentToken(TokenType.CONTINUE)) {
            return parseContinue();
        } else if (isCurrentToken(TokenType.USE)) {
            return parseDslFunctionDefinition();
        } else {
            return parseAssignmentStatement();
        }
    }

    private VariableDefinitionNode parseVariableDefinition() throws ParserException {
        final boolean isConst = isCurrentToken(TokenType.CONST);
        moveToNextToken();
        final IdentifierNode name = new IdentifierNode(match(TokenType.ID).getValue());
        match(TokenType.COLON);
        final Type type = parseType();
        match(TokenType.ASSIGN);
        final ExpressionNode initExpression = parseAssignmentExpression();
        match(TokenType.SEMICOLON);
        return new VariableDefinitionNode(isConst, name, type, initExpression);
    }

    private FunctionDefinitionNode parseFunctionDefinition() throws ParserException {
        match(TokenType.FUNCTION);
        final IdentifierNode name = new IdentifierNode(match(TokenType.ID).getValue());
        match(TokenType.L_PARENTHESE);
        final List<FunctionArgument> args = parseFormalArguments();
        match(TokenType.R_PARENTHESE);
        match(TokenType.COLON);
        final Type type = parseType();
        match(TokenType.L_BRACE);
        final List<StatementNode> statements = parseFunctionBody();
        match(TokenType.R_BRACE);
        return new FunctionDefinitionNode(name, args, type, statements);
    }

    private List<FunctionArgument> parseFormalArguments() throws ParserException {
        final List<FunctionArgument> args = new ArrayList<>();

        while (!isCurrentToken(TokenType.R_PARENTHESE)) {
            final IdentifierNode id = new IdentifierNode(match(TokenType.ID).getValue());
            Type type = null;
            if  (isCurrentToken(TokenType.COLON)) {
                moveToNextToken();
                type = parseType();
            }

            args.add(new FunctionArgument(id, type));

            if (isCurrentToken(TokenType.COMMA)) {
                moveToNextToken();
            }
        }

        return args;
    }

    private List<StatementNode> parseFunctionBody() throws ParserException {
        final List<StatementNode> statements = new ArrayList<>();

        while (!isCurrentToken(TokenType.R_BRACE)) {
            statements.add(parseStatement());
        }

        return statements;
    }

    private DslFunctionDefinitionNode parseDslFunctionDefinition() throws ParserException {
        match(TokenType.USE);
        final IdentifierNode pluginName = new IdentifierNode(match(TokenType.ID).getValue());
        match(TokenType.FOR);
        match(TokenType.FUNCTION);
        final IdentifierNode functionName = new IdentifierNode(match(TokenType.ID).getValue());
        match(TokenType.L_PARENTHESE);
        final List<FunctionArgument> args = parseFormalArguments();
        match(TokenType.R_PARENTHESE);
        match(TokenType.COLON);
        final Type type = parseType();
        match(TokenType.L_BRACE);
        if (!plugins.containsKey(pluginName.getName())) {
            throw new ParserException("Plugin not found");
        }
        XPLPlugin plugin = plugins.get(pluginName.getName());
        final List<StatementNode> body = plugin.onParse(match(TokenType.DSL_BODY).getValue());
        match(TokenType.R_BRACE);
        return new DslFunctionDefinitionNode(pluginName, functionName, args, type, body);
    }

    private IfNode parseIf() throws ParserException {
        match(TokenType.IF);
        match(TokenType.L_PARENTHESE);
        final ExpressionNode condition = parseAssignmentExpression();
        match(TokenType.R_PARENTHESE);
        final StatementNode thenStatement = parseStatement();
        StatementNode elseStatement = null;
        if (isCurrentToken(TokenType.ELSE)) {
            moveToNextToken();
            elseStatement = parseStatement();
        }
        return new IfNode(condition, thenStatement, elseStatement);
    }

    private WhileNode parseWhile() throws ParserException {
        match(TokenType.WHILE);
        match(TokenType.L_PARENTHESE);
        final ExpressionNode condition = parseAssignmentExpression();
        match(TokenType.R_PARENTHESE);
        final StatementNode statement = parseStatement();
        return new WhileNode(condition, statement);
    }

    private ForeachNode parseForeach() throws ParserException {
        match(TokenType.FOREACH);
        match(TokenType.L_PARENTHESE);
        final IdentifierNode id = new IdentifierNode(match(TokenType.ID).getValue());
        match(TokenType.COLON);
        final ExpressionNode expression = parseAssignmentExpression();
        match(TokenType.R_PARENTHESE);
        return new ForeachNode(id, expression);
    }

    private BlockNode parseBlock() throws ParserException {
        final List<StatementNode> statements = new ArrayList<>();
        match(TokenType.L_BRACE);
        while (!isCurrentToken(TokenType.R_BRACE)) {
            statements.add(parseStatement());
        }
        match(TokenType.R_BRACE);
        return new BlockNode(statements);
    }

    private StatementNode parseReturn() throws ParserException {
        match(TokenType.RETURN);
        final ExpressionNode expression = parseAssignmentExpression();
        match(TokenType.SEMICOLON);
        return new ReturnNode(expression);
    }

    private StatementNode parseBreak() throws ParserException {
        match(TokenType.BREAK);
        return new BreakNode();
    }

    private StatementNode parseContinue() throws ParserException {
        match(TokenType.CONTINUE);
        return new ContinueNode();
    }

    private StatementNode parseAssignmentStatement() throws ParserException {
        final ExpressionNode expression = parseAssignmentExpression();
        match(TokenType.SEMICOLON);
        return new AssignmentStatementNode(expression);
    }

    private ExpressionNode parseAssignmentExpression() throws ParserException {
        final ExpressionNode leftExpression = parseTernaryExpression();
        if (isCurrentToken(TokenType.ASSIGN)) {
            moveToNextToken();
            return new AssignmentExpressionNode(leftExpression, parseTernaryExpression());
        }
        return leftExpression;
    }

    private ExpressionNode parseTernaryExpression() throws ParserException {
        final ExpressionNode condition = parseLogicalOrExpression();
        if (isCurrentToken(TokenType.QUEST_MARK)) {
            moveToNextToken();
            final ExpressionNode thenStatement = parseTernaryExpression();
            match(TokenType.COLON);
            final ExpressionNode elseStatement = parseTernaryExpression();
            return new TernaryNode(condition, thenStatement, elseStatement);
        }
        return condition;
    }

    private ExpressionNode parseLogicalOrExpression() throws ParserException {
        ExpressionNode expression = parseLogicalAndExpression();
        while (isCurrentToken(TokenType.OR)) {
            moveToNextToken();
            expression = new BinaryOperationNode(BinaryOperator.OR, expression, parseLogicalAndExpression());
        }
        return expression;
    }

    private ExpressionNode parseLogicalAndExpression() throws ParserException {
        ExpressionNode expression = parseEqualityExpression();
        while (isCurrentToken(TokenType.AND)) {
            moveToNextToken();
            expression = new BinaryOperationNode(BinaryOperator.AND, expression, parseEqualityExpression());
        }
        return expression;
    }

    private ExpressionNode parseEqualityExpression() throws ParserException {
        ExpressionNode expression = parseRelationalExpression();
        while ((isCurrentToken(TokenType.EQ)) || (isCurrentToken(TokenType.NOT_EQ))) {
            final BinaryOperator operator = isCurrentToken(TokenType.EQ) ? BinaryOperator.EQ : BinaryOperator.NOT_EQ;
            moveToNextToken();
            expression = new BinaryOperationNode(operator, expression, parseRelationalExpression());
        }
        return expression;
    }

    private ExpressionNode parseRelationalExpression() throws ParserException {
        ExpressionNode expression = parseAddExpression();
        while ((isCurrentToken(TokenType.LESS)) ||
                (isCurrentToken(TokenType.GREATER)) ||
                (isCurrentToken(TokenType.LESS_EQ)) ||
                (isCurrentToken(TokenType.GREATER_EQ))) {
            BinaryOperator operator;
            if (isCurrentToken(TokenType.LESS)) {
                operator = BinaryOperator.LESS;
            } else if (isCurrentToken(TokenType.GREATER)) {
                operator = BinaryOperator.GREATER;
            } else if (isCurrentToken(TokenType.LESS_EQ)) {
                operator = BinaryOperator.LESS_EQ;
            } else {
                operator = BinaryOperator.GREATER_EQ;
            }
            moveToNextToken();
            expression = new BinaryOperationNode(operator, expression, parseAddExpression());
        }
        return expression;
    }

    private ExpressionNode parseAddExpression() throws ParserException {
        ExpressionNode expression = parseMulExpression();
        while ((isCurrentToken(TokenType.PLUS)) || (isCurrentToken(TokenType.MINUS))) {
            final BinaryOperator operator = isCurrentToken(TokenType.PLUS) ? BinaryOperator.ADD : BinaryOperator.SUB;
            moveToNextToken();
            expression = new BinaryOperationNode(operator, expression, parseMulExpression());
        }
        return expression;
    }

    private ExpressionNode parseMulExpression() throws ParserException {
        ExpressionNode expression = parseUnaryExpression();
        while ((isCurrentToken(TokenType.MUL)) ||
                (isCurrentToken(TokenType.DIV)) ||
                (isCurrentToken(TokenType.MOD))) {
            BinaryOperator operator;
            if (isCurrentToken(TokenType.MUL)) {
                operator = BinaryOperator.MUL;
            } else if (isCurrentToken(TokenType.DIV)) {
                operator = BinaryOperator.DIV;
            } else {
                operator = BinaryOperator.MOD;
            }
            moveToNextToken();
            expression = new BinaryOperationNode(operator, expression, parseUnaryExpression());
        }
        return expression;
    }

    private ExpressionNode parseUnaryExpression() throws ParserException {
        if ((isCurrentToken(TokenType.MINUS)) || (isCurrentToken(TokenType.EXCL_MARK))) {
            final UnaryOperator operator = isCurrentToken(TokenType.MINUS) ? UnaryOperator.NEG : UnaryOperator.NOT;
            moveToNextToken();
            return new UnaryOperationNode(operator, parseUnaryExpression());
        }
        return parseTypeExpression();
    }

    private ExpressionNode parseTypeExpression() throws ParserException {
        final ExpressionNode expression = parseCallExpression();

        if ((isCurrentToken(TokenType.IS)) || (isCurrentToken(TokenType.AS))) {
            final TypeOperator operator = isCurrentToken(TokenType.IS) ? TypeOperator.IS : TypeOperator.AS;
            moveToNextToken();
            return new TypeOperationNode(operator, expression, parseType());
        }

        return expression;
    }

    private ExpressionNode parseCallExpression() throws ParserException {
        final ExpressionNode expression = parseAccessExpression();
        if (isCurrentToken(TokenType.L_PARENTHESE)) {
            moveToNextToken();
            final List<ExpressionNode> expressions = new ArrayList<>();
            while (!isCurrentToken(TokenType.R_PARENTHESE)) {
                expressions.add(parseAssignmentExpression());
                if (isCurrentToken(TokenType.COMMA)) {
                    moveToNextToken();
                }
            }
            moveToNextToken();
            return new CallExpression(expression, expressions);
        }
        return expression;
    }

    private ExpressionNode parseAccessExpression() throws ParserException {
        ExpressionNode expression = parsePrimaryExpression();
        if ((isCurrentToken(TokenType.L_SQUARE_BRACKET)) || (isCurrentToken(TokenType.PERIOD))) {
            do {
                if (isCurrentToken(TokenType.L_SQUARE_BRACKET)) {
                    moveToNextToken();
                    ExpressionNode index = parseAssignmentExpression();
                    match(TokenType.R_SQUARE_BRACKET);
                    expression = new ArrayAccessNode(expression, index);
                } else {
                    moveToNextToken();
                    ExpressionNode id = new IdentifierNode(match(TokenType.ID).getValue());
                    expression = new StructFieldAccessNode(expression, id);
                }
            } while ((isCurrentToken(TokenType.L_SQUARE_BRACKET)) || (isCurrentToken(TokenType.PERIOD)));
        }
        return expression;
    }

    private ExpressionNode parsePrimaryExpression() throws ParserException {
        if (isCurrentToken(TokenType.NUMBER_LITERAL)) {
            final String value = match(TokenType.NUMBER_LITERAL).getValue();
            return new NumberLiteralNode(Double.parseDouble(value));
        } else if (isCurrentToken(TokenType.STRING_LITERAL)) {
            final String value = match(TokenType.STRING_LITERAL).getValue();
            return new StringLiteralNode(value);
        } else if (isCurrentToken(TokenType.NEW)) {
            moveToNextToken();
            return new NewOperationNode(parseType());
        } else if (isCurrentToken(TokenType.TRUE)) {
            moveToNextToken();
            return new BooleanLiteralNode(true);
        } else if (isCurrentToken(TokenType.FALSE)) {
            moveToNextToken();
            return new BooleanLiteralNode(false);
        } else if (isCurrentToken(TokenType.ID)) {
            final String value = match(TokenType.ID).getValue();
            return new IdentifierNode(value);
        } else if (isCurrentToken(TokenType.L_PARENTHESE)) {
            moveToNextToken();
            ExpressionNode expression = parseAssignmentExpression();
            match(TokenType.R_PARENTHESE);
            return expression;
        }

        throw createUnknownTokenException();
    }

    private Type parseType() throws ParserException {
        if (isCurrentToken(TokenType.NULLABLE)) {
            moveToNextToken();
            match(TokenType.LESS);
            final Type type = parseType();
            match(TokenType.GREATER);
            return new NullableType(type);
        }

        if (isCurrentToken(TokenType.ARRAY)) {
            moveToNextToken();
            match(TokenType.LESS);
            final ExpressionNode numberItems = parseAssignmentExpression();
            match(TokenType.COMMA);
            final Type type = parseType();
            match(TokenType.GREATER);
            return new ArrayType(numberItems, type);
        }

        if (isCurrentToken(TokenType.STRUCT)) {
            moveToNextToken();
            match(TokenType.LESS);
            final StructType structType = parseStructType();
            match(TokenType.GREATER);
            return structType;
        }

        if (isCurrentToken(TokenType.STRING)) {
            moveToNextToken();
            return new StringType();
        }

        if (isCurrentToken(TokenType.NUMBER)) {
            moveToNextToken();
            return new NumberType();
        }

        if (isCurrentToken(TokenType.BOOLEAN)) {
            moveToNextToken();
            return new BooleanType();
        }

        if (isCurrentToken(TokenType.ANY)) {
            moveToNextToken();
            return new AnyType();
        }

        if (isCurrentToken(TokenType.VOID)) {
            moveToNextToken();
            return new VoidType();
        }

        throw createUnknownTokenException();
    }

    private StructType parseStructType() throws ParserException {
        if (isCurrentToken(TokenType.GREATER)) {
            throw createParserException("Structure must have list of fields or * between angle brackets");
        }

        if (isCurrentToken(TokenType.MUL)) {
            moveToNextToken();
            return new StructType();
        }

        final List<StructField> fields = new LinkedList<>();

        while (!isCurrentToken(TokenType.GREATER)) {
            final String id = match(TokenType.ID).getValue();
            Type type = null;
            if  (isCurrentToken(TokenType.COLON)) {
                moveToNextToken();
                type = parseType();
            }

            fields.add(new StructField(id, type));

            if (isCurrentToken(TokenType.COMMA)) {
                moveToNextToken();
            }
        }

        return new StructType(fields);
    }

    private Token match(TokenType tokenType) throws ParserException {
        if ((currentToken == null) || (currentToken.getKind() != tokenType)) {
            throw createParserException("Unexpected token: " + currentToken);
        }
        final Token token = currentToken;
        moveToNextToken();
        return token;
    }

    private boolean isCurrentToken(TokenType tokenType) {
        return tokenType == currentToken.getKind();
    }

    private void moveToNextToken() {
        currentToken = iterator.hasNext() ? iterator.next() : null;
    }

    private ParserException createParserException(String message) {
        return new ParserException(message);
    }

    private ParserException createUnknownTokenException() {
        return createParserException("Unknown token: " + currentToken);
    }

}
