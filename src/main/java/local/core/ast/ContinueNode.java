package local.core.ast;

import local.core.visitors.BaseVisitor;

public class ContinueNode extends StatementNode {

    @Override
    public void visit(BaseVisitor visitor) {
        visitor.visit(this);
    }

}
