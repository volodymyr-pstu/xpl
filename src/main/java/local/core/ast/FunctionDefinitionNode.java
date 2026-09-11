package local.core.ast;

import local.core.type.Type;

import java.util.List;

public class FunctionDefinitionNode extends StatementNode {

    private final String name;
    private final List<FunctionArgument> arguments;
    private final Type returnType;
    private final List<StatementNode> statements;

    public FunctionDefinitionNode(String name,
                                  List<FunctionArgument> arguments,
                                  Type returnType,
                                  List<StatementNode> statements) {
        this.name = name;
        this.arguments = arguments;
        this.returnType = returnType;
        this.statements = statements;
    }

    public String getName() {
        return name;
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
