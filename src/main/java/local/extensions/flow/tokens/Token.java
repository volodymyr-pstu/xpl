package local.extensions.flow.tokens;

import java.util.Objects;

public class Token {

    private final TokenType kind;
    private final String value;

    public Token(TokenType kind, String value) {
        this.kind = kind;
        this.value = value;
    }

    public Token(TokenType kind) {
        this(kind, null);
    }

    public TokenType getKind() {
        return kind;
    }

    public String getValue() {
        return value;
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }

        if (!(obj instanceof Token)) {
            return false;
        }

        Token token = (Token) obj;

        return ((kind == token.kind) && ((value == null && token.value == null) || (value != null && token.value != null && value.equals(token.value))));
    }

    @Override
    public int hashCode() {
        return Objects.hash(kind, value);
    }

    @Override
    public String toString() {
        return "<" + kind.name() + "," + value + ">";
    }
}
