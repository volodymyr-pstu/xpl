package local.extensions;

import local.core.ast.AssignmentStatementNode;
import local.core.ast.NumberLiteralNode;
import local.core.ast.StatementNode;
import local.core.external.XPLExtension;

import java.util.ArrayList;
import java.util.List;

public class ExtensionExample implements XPLExtension {

    @Override
    public String getName() {
        return "example";
    }

    @Override
    public List<StatementNode> onParse(String extBody) {
        // Parse extBody and create AST
        List<StatementNode> result = new ArrayList<>();
        result.add(new AssignmentStatementNode(new NumberLiteralNode(123)));
        return result;
    }

}
