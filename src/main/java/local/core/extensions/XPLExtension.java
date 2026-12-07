package local.core.extensions;

import local.core.functions.BaseFunction;
import local.core.type.Type;

import java.util.List;
import java.util.Map;

public interface XPLExtension {

    String getName();

    ExtensionListStatements onParse(Map<String, Type> arguments, Type returnType, String extBody);

    List<BaseFunction> getBuiltInFunctions();

}
