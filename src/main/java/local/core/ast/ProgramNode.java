package local.core.ast;

import local.core.visitors.BaseVisitor;

import java.util.LinkedList;
import java.util.List;

public class ProgramNode extends Node {

    private final List<StatementNode> statements = new LinkedList<>();

    public void addStatement(StatementNode statementNode) {
        statements.add(statementNode);
    }

    public List<StatementNode> getStatements() {
        return statements;
    }

    @Override
    public void visit(BaseVisitor visitor) {
        visitor.visit(this);
    }
}
