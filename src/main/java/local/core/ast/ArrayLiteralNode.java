package local.core.ast;

import java.util.List;

public class ArrayLiteralNode extends ExpressionNode {

    private final List<ExpressionNode> items;

    public ArrayLiteralNode(List<ExpressionNode> items) {
        this.items = items;
    }

    public List<ExpressionNode> getItems() {
        return items;
    }

}
