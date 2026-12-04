package local.core.api.functions;

import local.runtime.values.RTValue;

public abstract class Function2 implements BaseFunction {

    public abstract RTValue call(RTValue arg1, RTValue arg2);

}
