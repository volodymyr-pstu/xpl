package local.core.ast;

import local.core.scopes.Scope;
import local.core.type.Type;
import local.core.visitors.BaseTypeVisitor;
import local.core.visitors.BaseVisitor;
import local.runtime.RuntimeEnvironment;
import local.runtime.values.RTValue;
import local.runtime.visitors.RuntimeVisitor;

import java.util.ArrayList;
import java.util.List;

public class BlockNode extends StatementNode {

    private final List<StatementNode> statements;
    private Scope localScope;

    public BlockNode(List<StatementNode> statements) {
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

    public Scope getLocalScope() {
        return localScope;
    }

    public void setLocalScope(Scope localScope) {
        this.localScope = localScope;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("{\n");
        for (StatementNode statement : statements) {
            sb.append(statement.toString());
            sb.append("\n");
        }
        sb.append("}");
        return sb.toString();
    }

    public static class Builder {

        private final List<StatementNode> statements = new ArrayList<>();

        public Builder addStatement(StatementNode statement) {
            statements.add(statement);
            return this;
        }

        public BlockNode build() {
            return new BlockNode(statements);
        }

    }

}
