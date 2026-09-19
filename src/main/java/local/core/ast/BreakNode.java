package local.core.ast;

import local.core.visitors.BaseVisitor;

public class BreakNode extends StatementNode {

    @Override
    public void visit(BaseVisitor visitor) {
        visitor.visit(this);
    }

}
