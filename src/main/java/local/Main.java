package local;

import local.core.ast.ProgramNode;
import local.core.lexer.Lexer;
import local.core.lexer.LexerException;
import local.core.parser.Parser;
import local.core.parser.ParserException;
import local.core.scopes.GlobalScope;
import local.core.tokens.Token;
import local.core.visitors.SymbolTablePopulatingAndResolvingVisitor;
import local.core.visitors.TypeCheckerVisitor;
import local.plugins.PluginExample;
import local.utils.FilesReader;

import java.io.IOException;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        try {
            if (args.length == 0) {
                System.err.println("File not found");
                return;
            }

            final FilesReader reader = new FilesReader();
            final String content = reader.readFile(args[0]);

            if (content.isBlank()) {
                System.err.println("File does not have content");
                return;
            }

            final Lexer lexer = new Lexer(content);
            final List<Token> tokens = lexer.getTokens();
            final Parser parser = new Parser();
            parser.register(new PluginExample());
            final ProgramNode program = parser.parse(tokens);
            final GlobalScope globalScope = new GlobalScope();
            final SymbolTablePopulatingAndResolvingVisitor symbolTablePopulatingAndResolvingVisitor = new SymbolTablePopulatingAndResolvingVisitor(globalScope);
            program.visit(symbolTablePopulatingAndResolvingVisitor);
            final TypeCheckerVisitor typeCheckerVisitor = new TypeCheckerVisitor();
            program.visit(typeCheckerVisitor);
            System.out.println();
        } catch (IOException e) {
            System.err.println("File exception: " + e.getMessage());
        } catch (LexerException e) {
            System.err.println("Lexer exception: " + e.getMessage());
        } catch (ParserException e) {
            System.err.println("Parser exception: " + e.getMessage());
        } catch (RuntimeException e) {
            System.err.println("Runtime exception: " + e.getMessage());
        }
    }
}