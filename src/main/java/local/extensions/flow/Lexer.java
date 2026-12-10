package local.extensions.flow;

import local.core.lexer.LexerException;
import local.extensions.flow.tokens.Token;
import local.extensions.flow.tokens.TokenType;

import java.util.LinkedList;
import java.util.List;

public class Lexer {

    private final int MAX_LENGTH_ID = 30;

    private final String data;
    private int numberOfLine = 1;
    private int numberOfColumn = 1;
    private int position = 0;

    public Lexer(String data) {
        this.data = (data == null ? "" : data);
    }

    public List<Token> getTokens() {
        final List<Token> tokens = new LinkedList<>();

        while (!isEnd()) {
            if ((isCurrentCharLetter()) || (isCurrentCharUnderscore())) {
                final StringBuilder lexeme = new StringBuilder();

                do {
                    lexeme.append(getCurrentChar());
                    moveToNextChar();
                } while (isCurrentCharLetterOrDigit() || isCurrentCharUnderscore());

                final String strLexeme = lexeme.toString();
                if (strLexeme.length() <= MAX_LENGTH_ID) {
                    tokens.add(new Token(TokenType.ID, strLexeme));
                } else {
                    throw createLexerException("Too long identifier (max size " + MAX_LENGTH_ID + " symbols)");
                }
            } else if (isCurrentChar(':')) {
                tokens.add(new Token(TokenType.COLON));
                moveToNextChar();
            }else if (isCurrentChar('-')) {
                moveToNextChar();
                if (isCurrentChar('>')) {
                    tokens.add(new Token(TokenType.FOLLOW));
                    moveToNextChar();
                } else {
                    throw createUnexpectedCharacterException();
                }
            } else if (isCurrentChar('(')) {
                tokens.add(new Token(TokenType.L_PARENTHESE));
                moveToNextChar();
            } else if (isCurrentChar(')')) {
                tokens.add(new Token(TokenType.R_PARENTHESE));
                moveToNextChar();
            } else if (isCurrentChar(',')) {
                tokens.add(new Token(TokenType.COMMA));
                moveToNextChar();
            } else if (isCurrentCharSpace()) {
                do {
                    moveToNextChar();
                } while (isCurrentCharSpace());
            } else {
                throw createUnknownCharacterException();
            }
        }

        tokens.add(new Token(TokenType.EOF));

        return tokens;
    }

    private boolean isCurrentChar(char ch) {
        return ((!isEnd()) && (getCurrentChar() == ch));
    }

    private boolean isCurrentCharDigit() {
        return ((!isEnd()) && Character.isDigit(getCurrentChar()));
    }

    private boolean isCurrentCharSpace() {
        return ((!isEnd()) && (Character.isSpaceChar(getCurrentChar())));
    }

    private boolean isCurrentCharLetter() {
        return ((!isEnd()) && (Character.isLetter(getCurrentChar())));
    }

    private boolean isCurrentCharUnderscore() {
        return ((!isEnd()) && (getCurrentChar() == '_'));
    }

    private boolean isCurrentCharLetterOrDigit() {
        return ((!isEnd()) && (Character.isLetterOrDigit(getCurrentChar())));
    }

    private void moveToNextChar() {
        if (isCurrentChar('\n')) {
            numberOfLine++;
            numberOfColumn = 1;
        }

        if (!isEnd()) {
            numberOfColumn++;
            position++;
        }
    }

    private boolean isEnd() {
        return position >= data.length();
    }

    private char getCurrentChar() {
        if (!isEnd()) {
            return data.charAt(position);
        } else {
            return 0;
        }
    }

    private LexerException createLexerException(String message) {
        return new LexerException(message + " at (" + numberOfLine + ":" + numberOfColumn + ")");
    }

    private LexerException createUnexpectedCharacterException() {
        return createLexerException("Unexpected character '" + getCurrentChar() + "'");
    }

    private LexerException createUnknownCharacterException() {
        return createLexerException("Unknown character '" + getCurrentChar() + "'");
    }

}
