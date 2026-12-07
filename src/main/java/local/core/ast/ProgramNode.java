package local.core.ast;

import local.core.type.Type;
import local.core.visitors.BaseTypeVisitor;
import local.core.visitors.BaseVisitor;
import local.runtime.RuntimeEnvironment;
import local.runtime.values.RTValue;
import local.runtime.visitors.RuntimeVisitor;

import java.util.LinkedList;
import java.util.List;

public class ProgramNode extends Node {

    private final List<StatementNode> statements;

    public ProgramNode(List<StatementNode> statements) {
        this.statements = statements;
    }

    public List<StatementNode> getStatements() {
        return statements;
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

        for (StatementNode statement : statements) {
            sb.append(statement);
            sb.append("\n");
        }

        return sb.toString();
    }

    public static class Builder {

        private final List<StatementNode> statements = new LinkedList<>();

        public Builder addStatement(StatementNode statementNode) {
            statements.add(statementNode);
            return this;
        }

        public ProgramNode build() {
            return new ProgramNode(statements);
        }

    }

}
