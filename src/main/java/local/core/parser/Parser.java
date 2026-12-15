package local.core.parser;

import local.core.ast.*;
import local.core.extensions.XPLExtension;
import local.core.type.*;
import local.core.tokens.Token;
import local.core.tokens.TokenType;

import java.util.*;

public class Parser {

    private final Map<String, XPLExtension> extensions = new HashMap<>();
    private Token currentToken;
    private Iterator<Token> iterator;
    private boolean insideLoop = false;
    private boolean insideFunction = false;

    public void registerExtension(XPLExtension extension) {
        extensions.put(extension.getName(), extension);
    }

    public ProgramNode parse(List<Token> tokens) throws ParserException {
        final List<Token> listOfTokens = (tokens == null ? new LinkedList<>() : tokens);
        iterator = listOfTokens.iterator();
        moveToNextToken();
        return parseProgram();
    }

    private ProgramNode parseProgram() {
        final List<StatementNode> statements = new ArrayList<>();

        while (!isCurrentToken(TokenType.EOF)) {
             if (isCurrentToken(TokenType.FUNCTION)) {
                 statements.add(parseFunctionDefinition());
             } else if (isCurrentToken(TokenType.EXTENSION)) {
                 statements.add(parseExtFunctionDefinition());
             } else if ((isCurrentToken(TokenType.VAR)) || (isCurrentToken(TokenType.CONST))) {
                 statements.add(parseVariableDefinition());
             } else {
                 statements.add(parseStatement());
             }
        }

        return new ProgramNode(statements);
    }

    private StatementNode parseStatement() {
        if ((isCurrentToken(TokenType.VAR)) || (isCurrentToken(TokenType.CONST))) {
            return parseVariableDefinition();
        } else if (isCurrentToken(TokenType.IF)) {
            return parseIf();
        } else if (isCurrentToken(TokenType.WHILE)) {
            return parseWhile();
        } else if (isCurrentToken(TokenType.L_BRACE)) {
            return parseBlock();
        } else if (isCurrentToken(TokenType.RETURN)) {
            return parseReturn();
        } else if (isCurrentToken(TokenType.BREAK)) {
            return parseBreak();
        } else if (isCurrentToken(TokenType.CONTINUE)) {
            return parseContinue();
        } else {
            return parseAssignmentStatement();
        }
    }

    private VariableDefinitionNode parseVariableDefinition() {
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

    private FunctionDefinitionNode parseFunctionDefinition() {
        match(TokenType.FUNCTION);
        final IdentifierNode name = new IdentifierNode(match(TokenType.ID).getValue());
        match(TokenType.L_PARENTHESE);
        final List<FunctionArgument> args = parseFormalArguments();
        match(TokenType.R_PARENTHESE);
        match(TokenType.COLON);
        final Type type = parseType();
        match(TokenType.L_BRACE);
        insideFunction = true;
        final List<StatementNode> statements = parseFunctionBody();
        insideFunction = false;
        match(TokenType.R_BRACE);
        return new FunctionDefinitionNode(null, name, args, type, statements);
    }

    private List<FunctionArgument> parseFormalArguments() {
        final List<FunctionArgument> args = new ArrayList<>();

        while (!isCurrentToken(TokenType.R_PARENTHESE)) {
            final IdentifierNode id = new IdentifierNode(match(TokenType.ID).getValue());

            match(TokenType.COLON);

            final Type type = parseType();

            args.add(new FunctionArgument(id, type));

            if (isCurrentToken(TokenType.COMMA)) {
                moveToNextToken();
            }
        }

        return args;
    }

    private List<StatementNode> parseFunctionBody() {
        final List<StatementNode> statements = new ArrayList<>();

        while (!isCurrentToken(TokenType.R_BRACE)) {
            statements.add(parseStatement());
        }

        return statements;
    }

    private FunctionDefinitionNode parseExtFunctionDefinition() {
        match(TokenType.EXTENSION);
        final IdentifierNode extensionName = new IdentifierNode(match(TokenType.ID).getValue());
        match(TokenType.FOR);
        match(TokenType.FUNCTION);
        final IdentifierNode functionName = new IdentifierNode(match(TokenType.ID).getValue());
        match(TokenType.L_PARENTHESE);
        final List<FunctionArgument> args = parseFormalArguments();
        match(TokenType.R_PARENTHESE);
        match(TokenType.COLON);
        final Type type = parseType();
        match(TokenType.L_BRACE);
        if (!extensions.containsKey(extensionName.getName())) {
            throw new ParserException("Extension not found");
        }
        XPLExtension extension = extensions.get(extensionName.getName());
        final String extBody = match(TokenType.EXT_BODY).getValue();
        Map<String, Type> extArgs = new HashMap<>();
        for (FunctionArgument arg : args) {
            extArgs.put(arg.getName().getName(), arg.getType());
        }
        final List<StatementNode> body = extension.onParse(extArgs, type, extBody).getStatements();
        match(TokenType.R_BRACE);
        return new FunctionDefinitionNode(extensionName, functionName, args, type, body);
    }

    private IfNode parseIf() {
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

    private WhileNode parseWhile() {
        match(TokenType.WHILE);
        match(TokenType.L_PARENTHESE);
        final ExpressionNode condition = parseAssignmentExpression();
        match(TokenType.R_PARENTHESE);
        insideLoop = true;
        final StatementNode statement = parseStatement();
        insideLoop = false;
        return new WhileNode(condition, statement);
    }

    private BlockNode parseBlock() {
        final List<StatementNode> statements = new ArrayList<>();
        match(TokenType.L_BRACE);
        while (!isCurrentToken(TokenType.R_BRACE)) {
            statements.add(parseStatement());
        }
        match(TokenType.R_BRACE);
        return new BlockNode(statements);
    }

    private StatementNode parseReturn() {
        match(TokenType.RETURN);
        if (!insideFunction) {
            throw createParserException("return must be used inside a function");
        }
        final ExpressionNode expression = parseAssignmentExpression();
        match(TokenType.SEMICOLON);
        return new ReturnNode(expression);
    }

    private StatementNode parseBreak() {
        match(TokenType.BREAK);
        if (!insideLoop) {
            throw createParserException("break must be used inside a loop");
        }
        match(TokenType.SEMICOLON);
        return new BreakNode();
    }

    private StatementNode parseContinue() {
        match(TokenType.CONTINUE);
        if (!insideLoop) {
            throw createParserException("break must be used inside a loop");
        }
        match(TokenType.SEMICOLON);
        return new ContinueNode();
    }

    private StatementNode parseAssignmentStatement() {
        final ExpressionNode expression = parseAssignmentExpression();
        match(TokenType.SEMICOLON);
        return new AssignmentStatementNode(expression);
    }

    private ExpressionNode parseAssignmentExpression() {
        final ExpressionNode leftExpression = parseAppend();
        if (isCurrentToken(TokenType.ASSIGN)) {
            moveToNextToken();
            return new AssignmentExpressionNode(leftExpression, parseTernaryExpression());
        }
        return leftExpression;
    }

    private ExpressionNode parseAppend() {
        ExpressionNode leftExpression = parseTernaryExpression();
        while (isCurrentToken(TokenType.APPEND)) {
            moveToNextToken();
            leftExpression = new AppendExpressionNode(leftExpression, parseTernaryExpression());
        }
        return leftExpression;
    }

    private ExpressionNode parseTernaryExpression() {
        final ExpressionNode condition = parseLogicalOrExpression();
        if (isCurrentToken(TokenType.QUEST_MARK)) {
            moveToNextToken();
            final ExpressionNode thenStatement = parseTernaryExpression();
            match(TokenType.COLON);
            final ExpressionNode elseStatement = parseTernaryExpression();
            return new TernaryOperatorNode(condition, thenStatement, elseStatement);
        }
        return condition;
    }

    private ExpressionNode parseLogicalOrExpression() {
        ExpressionNode expression = parseLogicalAndExpression();
        while (isCurrentToken(TokenType.OR)) {
            moveToNextToken();
            expression = new BinaryOperationNode(BinaryOperator.OR, expression, parseLogicalAndExpression());
        }
        return expression;
    }

    private ExpressionNode parseLogicalAndExpression() {
        ExpressionNode expression = parseEqualityExpression();
        while (isCurrentToken(TokenType.AND)) {
            moveToNextToken();
            expression = new BinaryOperationNode(BinaryOperator.AND, expression, parseEqualityExpression());
        }
        return expression;
    }

    private ExpressionNode parseEqualityExpression() {
        ExpressionNode expression = parseRelationalExpression();
        while ((isCurrentToken(TokenType.EQ)) || (isCurrentToken(TokenType.NOT_EQ))) {
            final BinaryOperator operator = isCurrentToken(TokenType.EQ) ? BinaryOperator.EQ : BinaryOperator.NOT_EQ;
            moveToNextToken();
            expression = new BinaryOperationNode(operator, expression, parseRelationalExpression());
        }
        return expression;
    }

    private ExpressionNode parseRelationalExpression() {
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

    private ExpressionNode parseAddExpression() {
        ExpressionNode expression = parseMulExpression();
        while ((isCurrentToken(TokenType.PLUS)) || (isCurrentToken(TokenType.MINUS))) {
            final BinaryOperator operator = isCurrentToken(TokenType.PLUS) ? BinaryOperator.ADD : BinaryOperator.SUB;
            moveToNextToken();
            expression = new BinaryOperationNode(operator, expression, parseMulExpression());
        }
        return expression;
    }

    private ExpressionNode parseMulExpression() {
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

    private ExpressionNode parseUnaryExpression() {
        if ((isCurrentToken(TokenType.MINUS)) || (isCurrentToken(TokenType.NOT))) {
            final UnaryOperator operator = isCurrentToken(TokenType.MINUS) ? UnaryOperator.NEG : UnaryOperator.NOT;
            moveToNextToken();
            return new UnaryOperationNode(operator, parseUnaryExpression());
        }
        return parseCallExpression();
    }

    private ExpressionNode parseCallExpression() {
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
            return new CallNode(expression, expressions);
        }
        return expression;
    }

    private ExpressionNode parseAccessExpression() {
        ExpressionNode expression = parsePrimaryExpression();
        if ((isCurrentToken(TokenType.L_SQUARE_BRACKET)) || (isCurrentToken(TokenType.PERIOD))) {
            do {
                if (isCurrentToken(TokenType.L_SQUARE_BRACKET)) {
                    moveToNextToken();
                    ExpressionNode index = parseAssignmentExpression();
                    match(TokenType.R_SQUARE_BRACKET);
                    expression = new ListAccessNode(expression, index);
                } else {
                    moveToNextToken();
                    IdentifierNode id = new IdentifierNode(match(TokenType.ID).getValue());
                    expression = new StructFieldAccessNode(expression, id);
                }
            } while ((isCurrentToken(TokenType.L_SQUARE_BRACKET)) || (isCurrentToken(TokenType.PERIOD)));
        }
        return expression;
    }

    private ExpressionNode parsePrimaryExpression() {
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
        } else if (isCurrentToken(TokenType.NULL)) {
            moveToNextToken();
            return new NullLiteralNode();
        } else if (isCurrentToken(TokenType.NOTHING)) {
            moveToNextToken();
            return new NothingLiteralNode();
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

    private Type parseType() {
        if (isCurrentToken(TokenType.NULLABLE)) {
            moveToNextToken();
            match(TokenType.LESS);
            final Type type = parseType();
            match(TokenType.GREATER);
            if (type instanceof NullableType) {
                throw createParserException("It is not possible to create nullable<nullable<...>>");
            }
            return new NullableType(type);
        }

        if (isCurrentToken(TokenType.LIST)) {
            moveToNextToken();
            match(TokenType.LESS);
            final Type type = parseType();
            match(TokenType.GREATER);
            return new ListType(type);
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

        if (isCurrentToken(TokenType.ANYTYPE)) {
            moveToNextToken();
            return new AnyType();
        }

        if (isCurrentToken(TokenType.VOID)) {
            moveToNextToken();
            return new VoidType();
        }

        throw createUnknownTokenException();
    }

    private StructType parseStructType() {
        if (isCurrentToken(TokenType.GREATER)) {
            throw createParserException("Structure must have list of fields or * between angle brackets");
        }

        if (isCurrentToken(TokenType.MUL)) {
            moveToNextToken();
            return new StructType();
        }

        final List<StructField> fields = new LinkedList<>();
        final Set<String> fieldNames = new HashSet<>();

        while (!isCurrentToken(TokenType.GREATER)) {
            final String id = match(TokenType.ID).getValue();

            if (fieldNames.contains(id)) {
                throw createParserException("Structure can't have two fields with the same name. The field '" + id + "' is already exist!");
            } else {
                fieldNames.add(id);
            }

            match(TokenType.COLON);

            final Type type = parseType();

            fields.add(new StructField(id, type));

            if (isCurrentToken(TokenType.COMMA)) {
                moveToNextToken();
            }
        }

        return new StructType(fields);
    }

    private Token match(TokenType tokenType) {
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
