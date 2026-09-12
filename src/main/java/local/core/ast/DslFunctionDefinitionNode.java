package local.core.ast;

import local.core.type.Type;

import java.util.List;

public class DslFunctionDefinitionNode extends StatementNode {

    private final IdentifierNode pluginName;
    private final IdentifierNode functionName;
    private final List<FunctionArgument> arguments;
    private final Type returnType;
    private final List<StatementNode> statements;

    public DslFunctionDefinitionNode(IdentifierNode pluginName,
                                     IdentifierNode functionName,
                                     List<FunctionArgument> arguments,
                                     Type returnType,
                                     List<StatementNode> statements) {
        this.pluginName = pluginName;
        this.functionName = functionName;
        this.arguments = arguments;
        this.returnType = returnType;
        this.statements = statements;
    }

    public IdentifierNode getPluginName() {
        return pluginName;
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

}
