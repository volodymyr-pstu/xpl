package local.core.api;

import local.core.api.functions.BaseFunction;

import java.util.List;

public interface BaseLibrary {

    String getName();

    List<BaseFunction> getFunctions();

}
