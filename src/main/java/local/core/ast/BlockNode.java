package local.core.ast;

import java.util.List;

public class BlockNode extends StatementNode {

    final List<StatementNode> statements;

    public BlockNode(List<StatementNode> statements) {
        this.statements = statements;
    }

    public List<StatementNode> getStatements() {
        return statements;
    }

}
