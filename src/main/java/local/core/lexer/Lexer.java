package local.core.lexer;

import local.core.tokens.Token;
import local.core.tokens.TokenType;

import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

public class Lexer {

    private final Map<String, Token> reservedKeywords = new HashMap<String, Token>();

    private final int MAX_LENGTH_ID = 30;

    private final String data;
    private int numberOfLine = 1;
    private int numberOfColumn = 1;
    private int position = 0;

    public Lexer(String data) {
        this.data = (data == null ? "" : data);

        reservedKeywords.put("var", new Token(TokenType.VAR));
        reservedKeywords.put("const", new Token(TokenType.CONST));
        reservedKeywords.put("function", new Token(TokenType.FUNCTION));
        reservedKeywords.put("extension", new Token(TokenType.EXTENSION));
        reservedKeywords.put("for", new Token(TokenType.FOR));
        reservedKeywords.put("if", new Token(TokenType.IF));
        reservedKeywords.put("else", new Token(TokenType.ELSE));
        reservedKeywords.put("while", new Token(TokenType.WHILE));
        reservedKeywords.put("return", new Token(TokenType.RETURN));
        reservedKeywords.put("true", new Token(TokenType.TRUE));
        reservedKeywords.put("false", new Token(TokenType.FALSE));
        reservedKeywords.put("null", new Token(TokenType.NULL));
        reservedKeywords.put("void", new Token(TokenType.VOID));
        reservedKeywords.put("string", new Token(TokenType.STRING));
        reservedKeywords.put("number", new Token(TokenType.NUMBER));
        reservedKeywords.put("boolean", new Token(TokenType.BOOLEAN));
        reservedKeywords.put("list", new Token(TokenType.LIST));
        reservedKeywords.put("struct", new Token(TokenType.STRUCT));
        reservedKeywords.put("anytype", new Token(TokenType.ANYTYPE));
        reservedKeywords.put("nullable", new Token(TokenType.NULLABLE));
        reservedKeywords.put("nothing", new Token(TokenType.NOTHING));
        reservedKeywords.put("break", new Token(TokenType.BREAK));
        reservedKeywords.put("continue", new Token(TokenType.CONTINUE));
        reservedKeywords.put("new", new Token(TokenType.NEW));
    }

    public List<Token> getTokens() {
        final List<Token> tokens = new LinkedList<>();

        while (!isEnd()) {
            if (isCurrentCharDigit()) {
                final StringBuilder lexeme = new StringBuilder();

                do {
                    lexeme.append(getCurrentChar());
                    moveToNextChar();
                } while (isCurrentCharDigit());

                if (isCurrentChar('.')) {
                    lexeme.append(getCurrentChar());

                    moveToNextChar();

                    if (isCurrentCharDigit()) {
                        do {
                            lexeme.append(getCurrentChar());
                            moveToNextChar();
                        } while (isCurrentCharDigit());

                        tokens.add(new Token(TokenType.NUMBER_LITERAL, lexeme.toString()));
                    } else {
                        throw createLexerException("An invalid number literal");
                    }
                } else {
                    if (isCurrentCharLetter() || isCurrentCharUnderscore()) {
                        throw createLexerException("An invalid number literal");
                    } else {
                        tokens.add(new Token(TokenType.NUMBER_LITERAL, lexeme.toString()));
                    }
                }
            } else if ((isCurrentCharLetter()) || (isCurrentCharUnderscore())) {
                final StringBuilder lexeme = new StringBuilder();

                do {
                    lexeme.append(getCurrentChar());
                    moveToNextChar();
                } while (isCurrentCharLetterOrDigit() || isCurrentCharUnderscore());

                final String strLexeme = lexeme.toString();
                if (reservedKeywords.containsKey(strLexeme)) {
                    tokens.add(reservedKeywords.get(strLexeme));
                } else {
                    if (strLexeme.length() <= MAX_LENGTH_ID) {
                        tokens.add(new Token(TokenType.ID, strLexeme));
                    } else {
                        throw createLexerException("Too long identifier (max size " + MAX_LENGTH_ID + " symbols)");
                    }
                }
            } else if (isCurrentChar(':')) {
                tokens.add(new Token(TokenType.COLON));
                moveToNextChar();
            } else if (isCurrentChar('=')) {
                moveToNextChar();
                if (isCurrentChar('=')) {
                    tokens.add(new Token(TokenType.EQ));
                    moveToNextChar();
                } else {
                    tokens.add(new Token(TokenType.ASSIGN));
                }
            } else if (isCurrentChar('!')) {
                moveToNextChar();
                if (isCurrentChar('=')) {
                    tokens.add(new Token(TokenType.NOT_EQ));
                    moveToNextChar();
                } else {
                    tokens.add(new Token(TokenType.NOT));
                }
            } else if (isCurrentChar('<')) {
                moveToNextChar();
                if (isCurrentChar('=')) {
                    tokens.add(new Token(TokenType.LESS_EQ));
                    moveToNextChar();
                } else if (isCurrentChar('-')) {
                    tokens.add(new Token(TokenType.APPEND));
                    moveToNextChar();
                } else if (isCurrentChar('#')) {
                    moveToNextChar();
                    final StringBuilder lexeme = new StringBuilder();
                    do {
                        if (isCurrentChar('#')) {
                            moveToNextChar();
                            if (isCurrentChar('>')) {
                                moveToNextChar();
                                break;
                            }
                        }

                        lexeme.append(getCurrentChar());

                        moveToNextChar();

                        if (isEnd()) {
                            throw new LexerException("Lexer does not see the end of the extension");
                        }
                    } while (true);
                    tokens.add(new Token(TokenType.EXT_BODY, lexeme.toString()));
                } else {
                    tokens.add(new Token(TokenType.LESS));
                }
            } else if (isCurrentChar('>')) {
                moveToNextChar();
                if (isCurrentChar('=')) {
                    tokens.add(new Token(TokenType.GREATER_EQ));
                    moveToNextChar();
                } else {
                    tokens.add(new Token(TokenType.GREATER));
                }
            } else if (isCurrentChar(';')) {
                tokens.add(new Token(TokenType.SEMICOLON));
                moveToNextChar();
            } else if (isCurrentChar('(')) {
                moveToNextChar();
                if (isCurrentChar('*')) {
                    do {
                        if (isCurrentChar('(')) {
                            moveToNextChar();
                            if (isCurrentChar('*')) {
                                throw createLexerException("Nested comments aren't supported");
                            }
                        }
                        if (isCurrentChar('*')) {
                            moveToNextChar();
                            if (isCurrentChar(')')) {
                                moveToNextChar();
                                break;
                            }
                        }
                        moveToNextChar();

                        if (isEnd()) {
                            throw new LexerException("Lexer does not see the end of the comment");
                        }
                    } while (true);
                } else {
                    tokens.add(new Token(TokenType.L_PARENTHESE));
                }
            } else if (isCurrentChar(')')) {
                tokens.add(new Token(TokenType.R_PARENTHESE));
                moveToNextChar();
            } else if (isCurrentChar('{')) {
                tokens.add(new Token(TokenType.L_BRACE));
                moveToNextChar();
            } else if (isCurrentChar('}')) {
                tokens.add(new Token(TokenType.R_BRACE));
                moveToNextChar();
            } else if (isCurrentChar('?')) {
                tokens.add(new Token(TokenType.QUEST_MARK));
                moveToNextChar();
            } else if (isCurrentChar('|')) {
                moveToNextChar();
                if (isCurrentChar('|')) {
                    tokens.add(new Token(TokenType.OR));
                    moveToNextChar();
                } else {
                    throw createUnexpectedCharacterException();
                }
            } else if (isCurrentChar('&')) {
                moveToNextChar();
                if (isCurrentChar('&')) {
                    tokens.add(new Token(TokenType.AND));
                    moveToNextChar();
                } else {
                    throw createUnexpectedCharacterException();
                }
            } else if (isCurrentChar('+')) {
                tokens.add(new Token(TokenType.PLUS));
                moveToNextChar();
            } else if (isCurrentChar('-')) {
                tokens.add(new Token(TokenType.MINUS));
                moveToNextChar();
            } else if (isCurrentChar('*')) {
                tokens.add(new Token(TokenType.MUL));
                moveToNextChar();
            } else if (isCurrentChar('/')) {
                tokens.add(new Token(TokenType.DIV));
                moveToNextChar();
            } else if (isCurrentChar('%')) {
                tokens.add(new Token(TokenType.MOD));
                moveToNextChar();
            } else if (isCurrentChar('[')) {
                tokens.add(new Token(TokenType.L_SQUARE_BRACKET));
                moveToNextChar();
            } else if (isCurrentChar(']')) {
                tokens.add(new Token(TokenType.R_SQUARE_BRACKET));
                moveToNextChar();
            } else if (isCurrentChar('.')) {
                tokens.add(new Token(TokenType.PERIOD));
                moveToNextChar();
            } else if (isCurrentChar(',')) {
                tokens.add(new Token(TokenType.COMMA));
                moveToNextChar();
            } else if (isCurrentChar('"')) {
                final StringBuilder str = new StringBuilder();

                moveToNextChar();

                do {
                    if (isEnd()) {
                        throw createLexerException("An invalid string literal");
                    }
                    if (isCurrentChar('\\')) {
                        moveToNextChar();
                        if (isCurrentChar('\n')) {
                            str.append('\n');
                        } else if (isCurrentChar('\t')) {
                            str.append('\t');
                        } else if (isCurrentChar('\r')) {
                            str.append('\r');
                        } else if (isCurrentChar('\b')) {
                            str.append('\b');
                        } else if (isCurrentChar('\f')) {
                            str.append('\f');
                        } else if (isCurrentChar('\\')) {
                            str.append('\\');
                        } else if (isCurrentChar('\"')) {
                            str.append('\"');
                        } else {
                            throw createLexerException("An illegal escape character '" + getCurrentChar() + "' inside string literal");
                        }
                        moveToNextChar();
                    }
                    if (!isCurrentChar('"')) {
                        str.append(getCurrentChar());
                        moveToNextChar();
                    }
                } while (!isCurrentChar('"'));

                tokens.add(new Token(TokenType.STRING_LITERAL, str.toString()));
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

