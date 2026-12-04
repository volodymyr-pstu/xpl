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
import local.runtime.FunctionBuiltInException;
import local.runtime.RuntimeEnvironment;
import local.runtime.visitors.InterpreterVisitor;
import local.stdlib.*;
import local.utils.FilesReader;

import java.io.IOException;
import java.util.List;

public class XPLCompiler {

    private final FilesReader reader;

    public XPLCompiler(FilesReader reader) {
        this.reader = reader;
    }

    public boolean compileFile(String path) {
        try {
            final String content = reader.readFile(path);

            if (content.isBlank()) {
                System.err.println("File does not have content");
                return false;
            }

            // Lexer
            final Lexer lexer = new Lexer(content);
            final List<Token> tokens = lexer.getTokens();
            // Parser
            final Parser parser = new Parser();
            parser.register(new ExtensionExample());
            final ProgramNode program = parser.parse(tokens);
            // Create global scope and define built-in functions
            TypeChecker typeChecker = new DefaultTypeChecker();
            final GlobalScope globalScope = new GlobalScope();
            globalScope.defineBuiltinFunction(new FunctionPrint());
            globalScope.defineBuiltinFunction(new FunctionPrintln());
            globalScope.defineBuiltinFunction(new FunctionSquare());
            globalScope.defineBuiltinFunction(new FunctionLength());
            globalScope.defineBuiltinFunction(new FunctionAppend(typeChecker));
            // 1st pass for symbol table visitor
            final SymbolTablePopulatingVisitor symbolTablePopulatingVisitor = new SymbolTablePopulatingVisitor(globalScope);
            program.visit(symbolTablePopulatingVisitor);
            // 2nd pass for symbol table visitor
            final SymbolTableResolvingVisitor symbolTableResolvingVisitor = new SymbolTableResolvingVisitor(globalScope);
            program.visit(symbolTableResolvingVisitor);
            // Type checking
            final TypeCheckerVisitor typeCheckerVisitor = new TypeCheckerVisitor(typeChecker);
            program.visit(typeCheckerVisitor);
            // Run tree-based interpreter
            final InterpreterVisitor interpreterVisitor = new InterpreterVisitor(typeChecker);
            final RuntimeEnvironment globalEnvironment = new RuntimeEnvironment();
            globalEnvironment.registerBuiltinFunction(new FunctionPrint());
            globalEnvironment.registerBuiltinFunction(new FunctionPrintln());
            globalEnvironment.registerBuiltinFunction(new FunctionSquare());
            globalEnvironment.registerBuiltinFunction(new FunctionLength());
            globalEnvironment.registerBuiltinFunction(new FunctionAppend(typeChecker));
            program.visit(globalEnvironment, interpreterVisitor);

            return true;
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
        } catch (FunctionBuiltInException e) {
            System.err.println("Built-in function exception: " + e.getMessage());
        } catch (RuntimeException e) {
            System.err.println("Runtime exception: " + e.getMessage());
        }

        return false;
    }

}
