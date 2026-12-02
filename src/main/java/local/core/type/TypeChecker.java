package local.core.type;

public interface TypeChecker {

    boolean checkAssignableTypes(Type dstType, Type srcType);

    boolean checkEqualityTypes(Type leftType, Type rightType);

}
