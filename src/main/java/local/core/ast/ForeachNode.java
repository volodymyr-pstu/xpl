package local.core.ast;

public class ForeachNode extends StatementNode {

    private final String itemName;
    private final ExpressionNode arrayExpression;

    public  ForeachNode(String itemName, ExpressionNode arrayExpression) {
        this.itemName = itemName;
        this.arrayExpression = arrayExpression;
    }

    public String getItemName() {
        return itemName;
    }

    public ExpressionNode getArrayExpression() {
        return arrayExpression;
    }

}
