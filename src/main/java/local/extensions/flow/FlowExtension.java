package local.extensions.flow;

import local.core.ast.*;
import local.core.extensions.ExtensionListStatements;
import local.core.extensions.XPLExtension;
import local.core.functions.BaseFunction;
import local.core.parser.ParserException;
import local.core.type.Type;
import local.extensions.flow.functions.FunctionAdd;
import local.extensions.flow.functions.FunctionPow;

import java.util.List;
import java.util.Map;

public class FlowExtension implements XPLExtension {

    @Override
    public String getName() {
        return "flow";
    }

    @Override
    public ExtensionListStatements onParse(Map<String, Type> arguments, Type returnType, String extBody) {
        final Lexer lexer = new Lexer(extBody);
        final Parser parser = new Parser();
        final ExtensionListStatements.Builder builder = new ExtensionListStatements.Builder();
        final List<ExpressionNode> expressionNodes = parser.parse(lexer.getTokens());
        IdentifierNode lastIdentifierNode = null;
        for (int i = 0; i < expressionNodes.size(); i++) {
            final CallNode callNode = (CallNode) expressionNodes.get(i);
            final String functionName = ((IdentifierNode) callNode.getCallee()).getName();
            final VariableDefinitionNode.Builder variableDefinitionNode = new VariableDefinitionNode.Builder();
            final String symbolForFunction = parser.getSymbol(functionName);
            lastIdentifierNode = new IdentifierNode.Builder()
                    .setName(symbolForFunction != null ? symbolForFunction : "$v" + i)
                    .setConst(true)
                    .build();
            variableDefinitionNode.setConst(true);
            variableDefinitionNode.setName(lastIdentifierNode);
            variableDefinitionNode.setType(getReturnTypeOfBuiltInFunction(functionName));
            variableDefinitionNode.setExpression(callNode);
            builder.addStatement(variableDefinitionNode.build());
        }
        if (lastIdentifierNode != null) {
            builder.addStatement(
                    new ReturnNode.Builder()
                            .setExpression(lastIdentifierNode)
                            .build()
            );
        }
        return builder.build();
    }

    @Override
    public List<BaseFunction> getBuiltInFunctions() {
        return List.of(
                new FunctionAdd(),
                new FunctionPow()
        );
    }

    private Type getReturnTypeOfBuiltInFunction(String functionName) {
        for (BaseFunction baseFunction : getBuiltInFunctions()) {
            if (baseFunction.getName().equals(functionName)) {
                return baseFunction.getReturnType();
            }
        }

        throw new ParserException("Extension 'Flow': Can't find the function '" + functionName + "'");
    }

}
