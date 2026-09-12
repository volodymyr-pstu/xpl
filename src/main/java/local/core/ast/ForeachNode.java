package local.core.ast;

public class ForeachNode extends StatementNode {

    private final IdentifierNode itemName;
    private final ExpressionNode arrayExpression;

    public  ForeachNode(IdentifierNode itemName, ExpressionNode arrayExpression) {
        this.itemName = itemName;
        this.arrayExpression = arrayExpression;
    }

    public IdentifierNode getItemName() {
        return itemName;
    }

    public ExpressionNode getArrayExpression() {
        return arrayExpression;
    }

}
