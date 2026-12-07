package local.core.ast;

import local.core.scopes.Scope;
import local.core.scopes.Symbol;
import local.core.type.Type;
import local.core.visitors.BaseTypeVisitor;
import local.core.visitors.BaseVisitor;
import local.runtime.RuntimeEnvironment;
import local.runtime.values.RTValue;
import local.runtime.visitors.RuntimeVisitor;

import java.util.ArrayList;
import java.util.List;
import java.util.StringJoiner;

public class FunctionDefinitionNode extends StatementNode {

    private final IdentifierNode extensionName;
    private final IdentifierNode functionName;
    private final List<FunctionArgument> arguments;
    private final Type returnType;
    private final List<StatementNode> statements;
    private Symbol symbol;
    private Scope bodyScope;

    public FunctionDefinitionNode(IdentifierNode extensionName,
                                  IdentifierNode functionName,
                                  List<FunctionArgument> arguments,
                                  Type returnType,
                                  List<StatementNode> statements,
                                  Symbol symbol) {
        this.extensionName = extensionName;
        this.functionName = functionName;
        this.arguments = arguments;
        this.returnType = returnType;
        this.statements = statements;
        this.symbol = symbol;
    }

    public FunctionDefinitionNode(IdentifierNode extensionName,
                                  IdentifierNode functionName,
                                  List<FunctionArgument> arguments,
                                  Type returnType,
                                  List<StatementNode> statements) {
        this(extensionName, functionName, arguments, returnType, statements, null);
    }

    public IdentifierNode getExtensionName() {
        return extensionName;
    }

    public IdentifierNode getFunctionName() {
        return functionName;
    }

    public List<FunctionArgument> getArguments() {
        return arguments;
    }

    public Type getReturnType() {
        return returnType;
    }

    public List<StatementNode> getStatements() {
        return statements;
    }

    public boolean isExtension() {
        return extensionName != null;
    }

    public Symbol getSymbol() {
        return symbol;
    }

    public void setSymbol(Symbol symbol) {
        this.symbol = symbol;
    }

    public Scope getBodyScope() {
        return bodyScope;
    }

    public void setBodyScope(Scope bodyScope) {
        this.bodyScope = bodyScope;
    }

    @Override
    public void visit(BaseVisitor visitor) {
        visitor.visit(this);
    }

    @Override
    public Type visit(BaseTypeVisitor visitor) {
        return visitor.visit(this);
    }

    @Override
    public RTValue visit(RuntimeEnvironment environment, RuntimeVisitor visitor) {
        return visitor.visit(environment, this);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (extensionName != null) {
            sb.append("use ");
            sb.append(extensionName);
            sb.append(" for ");
        }

        sb.append("function ");
        sb.append(functionName);
        sb.append(" (");
        StringJoiner argsJoiner = new StringJoiner(", ");
        for (FunctionArgument argument : arguments) {
            argsJoiner.add(argument.toString());
        }
        sb.append(argsJoiner);
        sb.append("): ");
        sb.append(returnType);

        sb.append(" {\n");
        for (StatementNode statement : statements) {
            sb.append(statement.toString());
            sb.append("\n");
        }
        sb.append("}");
        return sb.toString();
    }

    public static class Builder {

        private IdentifierNode extensionName;
        private IdentifierNode functionName;
        private final List<FunctionArgument> arguments = new ArrayList<>();
        private Type returnType;
        private final List<StatementNode> statements = new ArrayList<>();

        public Builder setExtensionName(IdentifierNode extensionName) {
            this.extensionName = extensionName;
            return this;
        }

        public Builder setFunctionName(IdentifierNode functionName) {
            this.functionName = functionName;
            return this;
        }

        public Builder addArgument(FunctionArgument argument) {
            arguments.add(argument);
            return this;
        }

        public Builder setReturnType(Type returnType) {
            this.returnType = returnType;
            return this;
        }

        public Builder addArgument(StatementNode statement) {
            statements.add(statement);
            return this;
        }

        public FunctionDefinitionNode build() {
            return new FunctionDefinitionNode(
                    extensionName,
                    functionName,
                    arguments,
                    returnType,
                    statements
            );
        }

    }

}
