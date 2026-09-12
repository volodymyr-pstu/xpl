package local.core.type;

import local.core.ast.ExpressionNode;

public class ArrayType extends Type {

    private final ExpressionNode numberItems;
    private final Type arrayType;

    public ArrayType(ExpressionNode numberItems, Type arrayType) {
        super(TypeId.ARRAY);
        this.numberItems = numberItems;
        this.arrayType = arrayType;
    }

    public ExpressionNode getNumberItems() {
        return numberItems;
    }

    public Type getArrayType() {
        return arrayType;
    }

}
