package local.core.ast;

import java.util.LinkedList;
import java.util.List;

public class ProgramNode extends BaseNode {

    private final List<StatementNode> statementNodes = new LinkedList<>();

    public void addStatement(StatementNode statementNode) {
        statementNodes.add(statementNode);
    }

}
