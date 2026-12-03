package local;

import local.core.ast.ProgramNode;
import local.core.lexer.Lexer;
import local.core.lexer.LexerException;
import local.core.parser.Parser;
import local.core.parser.ParserException;
import local.core.scopes.GlobalScope;
import local.core.tokens.Token;
import local.core.type.DefaultTypeChecker;
import local.core.type.TypeChecker;
import local.core.visitors.*;
import local.extensions.ExtensionExample;
import local.runtime.RuntimeEnvironment;
import local.runtime.visitors.InterpreterVisitor;
import local.stdlib.FunctionPrint;
import local.stdlib.FunctionSquare;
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
            parser.register(new ExtensionExample());
            final ProgramNode program = parser.parse(tokens);
            final GlobalScope globalScope = new GlobalScope();
            globalScope.defineBuiltinFunction(new FunctionPrint());
            globalScope.defineBuiltinFunction(new FunctionSquare());
            final SymbolTablePopulatingVisitor symbolTablePopulatingVisitor = new SymbolTablePopulatingVisitor(globalScope);
            program.visit(symbolTablePopulatingVisitor);
            final SymbolTableResolvingVisitor symbolTableResolvingVisitor = new SymbolTableResolvingVisitor(globalScope);
            program.visit(symbolTableResolvingVisitor);
            TypeChecker typeChecker = new DefaultTypeChecker();
            final TypeCheckerVisitor typeCheckerVisitor = new TypeCheckerVisitor(typeChecker);
            program.visit(typeCheckerVisitor);
            final InterpreterVisitor interpreterVisitor = new InterpreterVisitor();
            final RuntimeEnvironment globalEnvironment = new RuntimeEnvironment();
            globalEnvironment.registerBuiltinFunction(new FunctionPrint());
            globalEnvironment.registerBuiltinFunction(new FunctionSquare());
            program.visit(globalEnvironment, interpreterVisitor);
            System.out.println();
        } catch (IOException e) {
            System.err.println("File exception: " + e.getMessage());
        } catch (LexerException e) {
            System.err.println("Lexer exception: " + e.getMessage());
        } catch (ParserException e) {
            System.err.println("Parser exception: " + e.getMessage());
        } catch (SymbolTableException e) {
            System.err.println("Symbol table exception: " + e.getMessage());
        } catch (TypeCheckerException e) {
            System.err.println("Type checker exception: " + e.getMessage());
        } catch (RuntimeException e) {
            System.err.println("Runtime exception: " + e.getMessage());
        }
    }
}