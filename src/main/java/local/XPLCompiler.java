package local;

import local.core.api.BaseLibrary;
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
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class XPLCompiler {

    private final FilesReader reader;

    public XPLCompiler(FilesReader reader) {
        this.reader = reader;
    }

    private final Map<String, BaseLibrary> libraries = new HashMap<>();

    public void addLibrary(BaseLibrary library) {
        if (!libraries.containsKey(library.getName())) {
            libraries.put(library.getName(), library);
        }
    }

    public boolean compileFile(String path) {
        try {
            final String content = reader.readFile(path);

            if (content.isBlank()) {
                System.err.println("File does not have content");
                return false;
            }

            return compileCode(content);
        } catch (IOException e) {
            System.err.println("File exception: " + e.getMessage());
        }

        return false;
    }

    public boolean compileCode(String code) {
        try {
            // Lexer
            final Lexer lexer = new Lexer(code);
            final List<Token> tokens = lexer.getTokens();
            // Parser
            final Parser parser = new Parser();
            parser.register(new ExtensionExample());
            final ProgramNode program = parser.parse(tokens);
            // Create global scope and define built-in functions
            TypeChecker typeChecker = new DefaultTypeChecker();
            final GlobalScope globalScope = new GlobalScope();
            for (BaseLibrary library : libraries.values()) {
                globalScope.defineBuiltinFunctions(library.getFunctions());
            }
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
            for (BaseLibrary library : libraries.values()) {
                globalEnvironment.registerBuiltinFunctions(library.getFunctions());
            }
            program.visit(globalEnvironment, interpreterVisitor);

            return true;
        } catch (LexerException e) {
            System.err.println("Lexer exception => " + e.getMessage());
        } catch (ParserException e) {
            System.err.println("Parser exception => " + e.getMessage());
        } catch (SymbolTableException e) {
            System.err.println("Symbol table exception => " + e.getMessage());
        } catch (TypeCheckerException e) {
            System.err.println("Type checker exception => " + e.getMessage());
        } catch (FunctionBuiltInException e) {
            System.err.println("Built-in function exception => " + e.getMessage());
        } catch (RuntimeException e) {
            System.err.println("Runtime exception => " + e.getMessage());
        }

        return false;
    }

}
