package local.core.scopes;

import local.core.api.functions.BaseFunction;
import local.core.type.Type;

import java.util.List;

public class GlobalScope extends BaseScope {

    public GlobalScope() {
        super(null);
    }

    @Override
    public String getScopeName() {
        return "global";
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
