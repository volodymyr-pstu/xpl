package local.extensions;

import local.core.ast.*;
import local.core.extensions.ExtensionListStatements;
import local.core.extensions.XPLExtension;
import local.core.functions.BaseFunction;
import local.core.type.Type;
import local.stdlib.functions.FunctionPrintln;

import java.util.List;
import java.util.Map;

public class ExampleExtension implements XPLExtension {

    @Override
    public String getName() {
        return "example";
    }

    @Override
    public ExtensionListStatements onParse(Map<String, Type> arguments, Type returnType, String extBody) {
        System.out.println("Parse this code: '" + extBody + "' and build AST");
        return new ExtensionListStatements.Builder()
                .addStatement(
                        new AssignmentStatementNode.Builder()
                                .setExpression(
                                        new CallNode.Builder()
                                                .setCallee(new IdentifierNode("println"))
                                                .addArg(
                                                        new StringLiteralNode.Builder()
                                                                .setValue("Hello, World!")
                                                                .build()
                                                ).build()
                                ).build()
                )
                .addStatement(
                        new ReturnNode.Builder()
                                .setExpression(new NothingLiteralNode())
                                .build()
                ).build();
    }

    @Override
    public List<BaseFunction> getBuiltInFunctions() {
        return List.of(
                new FunctionPrintln()
        );
    }

}
