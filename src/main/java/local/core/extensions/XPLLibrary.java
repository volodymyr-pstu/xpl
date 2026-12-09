package local.core.extensions;

import local.core.functions.BaseFunction;

import java.util.List;

public abstract class XPLLibrary {

    private final String libraryPrefix;

    public XPLLibrary(String libraryPrefix) {
        this.libraryPrefix = libraryPrefix;
    }

    public String getLibraryPrefix() {
        return libraryPrefix;
    }

    public abstract String getName();

    public abstract List<BaseFunction> getFunctions();

}
