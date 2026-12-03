package local.core.api.functions;

import local.core.type.Type;

import java.util.List;

public interface BaseFunction {

    String getName();

    Type getReturnType();

    List<Type> getFormalArgsType();

}
