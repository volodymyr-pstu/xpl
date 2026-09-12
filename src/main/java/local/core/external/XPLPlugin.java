package local.core.external;

import local.core.ast.StatementNode;

import java.util.List;

public interface XPLPlugin {

    String getName();

    List<StatementNode> onParse(String dslBody);

}
