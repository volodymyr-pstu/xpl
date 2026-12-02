package local.core.type;

import java.util.List;

public class DefaultTypeChecker implements TypeChecker {

    @Override
    public boolean checkAssignableTypes(Type dstType, Type srcType) {
        if ((dstType == null) || (srcType == null)) {
            throw new RuntimeException("Unknown type");
        }

        if (dstType.getTypeId() == TypeId.ANYTYPE) {
            return true;
        }

        if ((dstType.getTypeId() == TypeId.ARRAY) && (srcType.getTypeId() == TypeId.ARRAY)) {
            final ArrayType arrayTypeLeft = (ArrayType) dstType;
            final ArrayType arrayTypeRight = (ArrayType) srcType;
            return checkAssignableTypes(arrayTypeLeft.getArrayType(), arrayTypeRight.getArrayType());
        }

        if ((dstType.getTypeId() == TypeId.NULLABLE) && (srcType.getTypeId() == TypeId.NULLABLE)) {
            final NullableType nullableTypeLeft = (NullableType) dstType;
            final NullableType nullableTypeRight = (NullableType) srcType;
            if (
                    (nullableTypeLeft.getNullableType().getTypeId() == TypeId.NULLABLE) ||
                            (nullableTypeRight.getNullableType().getTypeId() == TypeId.NULLABLE)
            ) {
                return false;
            }
            return checkAssignableTypes(nullableTypeLeft.getNullableType(), nullableTypeRight.getNullableType());
        }

        if (
                ((dstType.getTypeId() == TypeId.STRING) && (srcType.getTypeId() == TypeId.STRING)) ||
                        ((dstType.getTypeId() == TypeId.NUMBER) && (srcType.getTypeId() == TypeId.NUMBER)) ||
                        ((dstType.getTypeId() == TypeId.BOOLEAN) && (srcType.getTypeId() == TypeId.BOOLEAN)) ||
                        ((dstType.getTypeId() == TypeId.VOID) && (srcType.getTypeId() == TypeId.VOID))
        ) {
            return true;
        }

        if ((dstType.getTypeId() == TypeId.STRUCT) && (srcType.getTypeId() == TypeId.STRUCT)) {
            final StructType structTypeLeft = (StructType) dstType;
            final StructType structTypeRight = (StructType) srcType;
            final List<StructField> structTypeLeftFields = structTypeLeft.getFields();
            final List<StructField> structTypeRightFields = structTypeRight.getFields();
            if (structTypeLeftFields.size() == structTypeRightFields.size()) {
                for (int i = 0; i < structTypeLeftFields.size(); i++) {
                    StructField fieldLeft = structTypeLeftFields.get(i);
                    StructField fieldRight = structTypeRightFields.get(i);
                    boolean isValidField = ((fieldLeft.getName().equals(fieldRight.getName())) && (checkAssignableTypes(fieldLeft.getType(), fieldRight.getType())));
                    if (!isValidField) {
                        return false;
                    }
                }
                return true;
            } else {
                return structTypeLeftFields.isEmpty();
            }
        }

        return false;
    }

    @Override
    public boolean checkEqualityTypes(Type leftType, Type rightType) {
        if ((leftType == null) || (rightType == null)) {
            throw new RuntimeException("Unknown type");
        }

        if ((leftType.getTypeId() == TypeId.ARRAY) && (rightType.getTypeId() == TypeId.ARRAY)) {
            final ArrayType arrayTypeLeft = (ArrayType) leftType;
            final ArrayType arrayTypeRight = (ArrayType) rightType;
            return checkEqualityTypes(arrayTypeLeft.getArrayType(), arrayTypeRight.getArrayType());
        }

        if ((leftType.getTypeId() == TypeId.NULLABLE) && (rightType.getTypeId() == TypeId.NULLABLE)) {
            final NullableType nullableTypeLeft = (NullableType) leftType;
            final NullableType nullableTypeRight = (NullableType) rightType;
            if (
                    (nullableTypeLeft.getNullableType().getTypeId() == TypeId.NULLABLE) ||
                            (nullableTypeRight.getNullableType().getTypeId() == TypeId.NULLABLE)
            ) {
                return false;
            }
            return checkEqualityTypes(nullableTypeLeft.getNullableType(), nullableTypeRight.getNullableType());
        }

        if (
                ((leftType.getTypeId() == TypeId.STRING) && (rightType.getTypeId() == TypeId.STRING)) ||
                        ((leftType.getTypeId() == TypeId.NUMBER) && (rightType.getTypeId() == TypeId.NUMBER)) ||
                        ((leftType.getTypeId() == TypeId.BOOLEAN) && (rightType.getTypeId() == TypeId.BOOLEAN)) ||
                        ((leftType.getTypeId() == TypeId.VOID) && (rightType.getTypeId() == TypeId.VOID)) ||
                        ((leftType.getTypeId() == TypeId.ANYTYPE) && (rightType.getTypeId() == TypeId.ANYTYPE))
        ) {
            return true;
        }

        if ((leftType.getTypeId() == TypeId.STRUCT) && (rightType.getTypeId() == TypeId.STRUCT)) {
            final StructType structTypeLeft = (StructType) leftType;
            final StructType structTypeRight = (StructType) rightType;
            final List<StructField> structTypeLeftFields = structTypeLeft.getFields();
            final List<StructField> structTypeRightFields = structTypeRight.getFields();
            if (structTypeLeftFields.size() == structTypeRightFields.size()) {
                for (int i = 0; i < structTypeLeftFields.size(); i++) {
                    StructField fieldLeft = structTypeLeftFields.get(i);
                    StructField fieldRight = structTypeRightFields.get(i);
                    boolean isValidField = ((fieldLeft.getName().equals(fieldRight.getName())) && (checkEqualityTypes(fieldLeft.getType(), fieldRight.getType())));
                    if (!isValidField) {
                        return false;
                    }
                }
                return true;
            }
        }

        return false;
    }

}
