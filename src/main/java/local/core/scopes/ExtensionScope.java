package local.core.scopes;

import local.core.functions.BaseFunction;
import local.core.type.Type;

import java.util.List;

public class ExtensionScope extends BaseScope {

    private final String extensionName;

    public ExtensionScope(String extensionName) {
        super(null);
        this.extensionName = extensionName;
    }

    @Override
    public String getScopeName() {
        return extensionName;
    }

    public void defineBuiltinFunctions(List<BaseFunction> functions) {
        for (BaseFunction function : functions) {
            defineBuiltinFunction(function);
        }
    }

    public void defineBuiltinFunction(BaseFunction function) {
        FunctionSymbol functionSymbol = new FunctionSymbol(
                function.getName(),
                function.getReturnType(),
                this,
                null,
                TypeFunctionSymbol.BUILTIN
        );
        List<Type> formalArgsTypes = function.getFormalArgsType();
        for (int i = 0; i < formalArgsTypes.size(); i++) {
            functionSymbol.define(new Symbol("arg" + i, formalArgsTypes.get(i)));
        }
        define(functionSymbol);
    }

}
