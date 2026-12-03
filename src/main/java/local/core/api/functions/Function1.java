package local.core.api.functions;

import local.runtime.values.RTValue;

public abstract class Function1 implements BaseFunction {

    public abstract RTValue call(RTValue arg1);

}
