package local.core.parser;

import local.core.ast.*;
import local.core.type.*;
import local.tokens.Token;
import local.tokens.TokenType;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

public class Parser {

    private Token currentToken;
    private Iterator<Token> iterator;

    public ProgramNode parse(List<Token> tokens) throws ParserException {
        List<Token> listOfTokens = (tokens == null ? new LinkedList<>() : tokens);
        iterator = listOfTokens.iterator();
        moveToNextToken();
        return parseProgram();
    }

    private ProgramNode parseProgram() throws ParserException {
        ProgramNode programNode = new ProgramNode();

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
        } else {
            throw createUnknownTokenException();
        }
    }

    private VariableDefinitionNode parseVariableDefinition() throws ParserException {
        final boolean isConst = isCurrentToken(TokenType.CONST);
        moveToNextToken();
        String name = match(TokenType.ID).getValue();
        match(TokenType.COLON);
        Type type = parseType();
        match(TokenType.ASSIGN);
        ExpressionNode initExpression = parseExpression();
        match(TokenType.SEMICOLON);
        return new VariableDefinitionNode(isConst, name, type, initExpression);
    }

    private FunctionDefinitionNode parseFunctionDefinition() throws ParserException {
        match(TokenType.FUNCTION);
        String name = match(TokenType.ID).getValue();
        match(TokenType.L_PARENTHESE);
        List<FunctionArgument> args = parseFormalArguments();
        match(TokenType.R_PARENTHESE);
        match(TokenType.COLON);
        final Type type = parseType();
        match(TokenType.L_BRACE);
        final List<StatementNode> statements = parseFunctionBody();
        match(TokenType.R_BRACE);
        return new FunctionDefinitionNode(name, args, type, statements);
    }

    private List<FunctionArgument> parseFormalArguments() throws ParserException {
        List<FunctionArgument> args = new ArrayList<>();

        while (!isCurrentToken(TokenType.R_PARENTHESE)) {
            String id = match(TokenType.ID).getValue();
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
        List<StatementNode> statements = new ArrayList<>();

        while (!isCurrentToken(TokenType.R_BRACE)) {
            statements.add(parseStatement());
        }

        return statements;
    }

    private IfNode parseIf() throws ParserException {
        match(TokenType.IF);
        match(TokenType.L_PARENTHESE);
        ExpressionNode condition = parseExpression();
        match(TokenType.R_PARENTHESE);
        StatementNode thenStatement = parseStatement();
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
        ExpressionNode condition = parseExpression();
        match(TokenType.R_PARENTHESE);
        StatementNode statement = parseStatement();
        return new WhileNode(condition, statement);
    }

    private ForeachNode parseForeach() throws ParserException {
        match(TokenType.FOREACH);
        match(TokenType.L_PARENTHESE);
        String id = match(TokenType.ID).getValue();
        match(TokenType.COLON);
        ExpressionNode expression = parseExpression();
        match(TokenType.R_PARENTHESE);
        return new ForeachNode(id, expression);
    }

    private Type parseType() throws ParserException {
        if (isCurrentToken(TokenType.NULLABLE)) {
            moveToNextToken();
            match(TokenType.LESS);
            Type type = parseType();
            match(TokenType.GREATER);
            return new NullableType(type);
        }

        if (isCurrentToken(TokenType.ARRAY)) {
            moveToNextToken();
            match(TokenType.LESS);
            Type type = parseType();
            match(TokenType.GREATER);
            return new ArrayType(type);
        }

        if (isCurrentToken(TokenType.STRUCT)) {
            moveToNextToken();
            match(TokenType.LESS);
            StructType structType = parseStructType();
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

        List<StructField> fields = new LinkedList<>();

        while (!isCurrentToken(TokenType.GREATER)) {
            String id = match(TokenType.ID).getValue();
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

    private ExpressionNode parseExpression() {
        moveToNextToken();
        return null;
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
