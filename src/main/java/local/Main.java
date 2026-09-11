package local;

import local.core.ast.ProgramNode;
import local.core.lexer.Lexer;
import local.core.lexer.LexerException;
import local.core.parser.Parser;
import local.core.parser.ParserException;
import local.tokens.Token;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        try {
            final Lexer lexer = new Lexer("while (true) var x: number = 1;");
            final List<Token> tokens = lexer.getTokens();
            Parser parser = new Parser();
            ProgramNode programNode = parser.parse(tokens);
            System.out.println();
        } catch (LexerException e) {
            System.err.println("Lexer exception: " + e.getMessage());
        } catch (ParserException e) {
            System.err.println("Parser exception: " + e.getMessage());
        }
    }
}