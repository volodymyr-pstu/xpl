package local.extensions.flow;

import local.core.ast.CallNode;
import local.core.ast.ExpressionNode;
import local.core.ast.IdentifierNode;
import local.core.parser.ParserException;
import local.extensions.flow.tokens.Token;
import local.extensions.flow.tokens.TokenType;

import java.util.*;

public class Parser {

    private final Set<String> reservedSymbols = new HashSet<>();
    private LinkedHashMap<String, String> symbols = new LinkedHashMap<>();
    private Token currentToken;
    private Iterator<Token> iterator;
    private String prevFunction = null;

    public String getSymbol(String functionName) {
        return symbols.get(functionName);
    }

    public List<ExpressionNode> parse(List<Token> tokens) throws ParserException {
        final List<Token> listOfTokens = (tokens == null ? new LinkedList<>() : tokens);
        iterator = listOfTokens.iterator();
        moveToNextToken();
        return parseProgram();
    }

    private List<ExpressionNode> parseProgram() {
        final List<ExpressionNode> expressionNodes = new ArrayList<>();

        while (!isCurrentToken(TokenType.EOF)) {
            expressionNodes.add(parseCall());
            while (isCurrentToken(TokenType.FOLLOW)) {
                moveToNextToken();
            }
        }

        return expressionNodes;
    }

    private ExpressionNode parseCall() {
        if (isCurrentToken(TokenType.L_PARENTHESE)) {
            moveToNextToken();
            final ExpressionNode expression = parsePrimaryExpression();
            CallNode.Builder builder = new CallNode.Builder();
            builder.setCallee(expression);
            while (!isCurrentToken(TokenType.R_PARENTHESE)) {
                builder.addArg(parsePrimaryExpression());
                if (isCurrentToken(TokenType.COMMA)) {
                    moveToNextToken();
                }
            }
            moveToNextToken();
            prevFunction = ((IdentifierNode) expression).getName();
            return builder.build();
        } else {
            throw createUnknownTokenException();
        }
    }

    private ExpressionNode parsePrimaryExpression() {
        if (isCurrentToken(TokenType.ID)) {
            final String value = match(TokenType.ID).getValue();
            return new IdentifierNode.Builder()
                    .setName(value)
                    .build();
        } else if (isCurrentToken(TokenType.COLON)) {
            moveToNextToken();
            final String value = match(TokenType.ID).getValue();
            if (reservedSymbols.contains(value)) {
                throw createParserException("Symbol '" + value + "' is already reserved");
            }
            reservedSymbols.add(value);
            if (prevFunction != null) {
                symbols.put(prevFunction, value);
            } else {
                throw createParserException("Symbol '" + value + "' can't use in this function");
            }
            return new IdentifierNode.Builder()
                    .setName(value)
                    .build();
        }

        throw createUnknownTokenException();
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
        return new ParserException("Extension 'Flow': " + message);
    }

    private ParserException createUnknownTokenException() {
        return createParserException("Unknown token: " + currentToken);
    }

}
