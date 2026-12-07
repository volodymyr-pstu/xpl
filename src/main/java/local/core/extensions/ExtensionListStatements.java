package local.core.extensions;

import local.core.ast.StatementNode;

import java.util.ArrayList;
import java.util.List;

public class ExtensionListStatements {

    private final List<StatementNode> statements;

    public ExtensionListStatements(List<StatementNode> statements) {
        this.statements = statements;
    }

    public List<StatementNode> getStatements() {
        return statements;
    }

    public static class Builder {

        private final List<StatementNode> statements = new ArrayList<>();

        public Builder addStatement(StatementNode statement) {
            statements.add(statement);
            return this;
        }

        public ExtensionListStatements build() {
            return new ExtensionListStatements(statements);
        }

    }

}
