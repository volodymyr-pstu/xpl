package local.plugins;

import local.core.ast.AssignmentStatementNode;
import local.core.ast.NumberLiteralNode;
import local.core.ast.StatementNode;
import local.core.external.XPLPlugin;

import java.util.ArrayList;
import java.util.List;

public class PluginExample implements XPLPlugin {

    @Override
    public String getName() {
        return "example";
    }

    @Override
    public List<StatementNode> onParse(String dslBody) {
        // Parse dslBody and create AST
        List<StatementNode> result = new ArrayList<>();
        result.add(new AssignmentStatementNode(new NumberLiteralNode(123)));
        return result;
    }

}
