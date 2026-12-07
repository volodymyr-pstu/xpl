package local.core.type;

import java.util.List;

public class DefaultTypeChecker implements TypeChecker {

    @Override
    public boolean checkAssignableTypes(Type dstType, Type srcType) {
        if ((dstType == null) || (srcType == null)) {
            return false;
        }

        if (dstType.getTypeId() == TypeId.ANYTYPE) {
            return true;
        }

        if ((dstType.getTypeId() == TypeId.LIST) && (srcType.getTypeId() == TypeId.LIST)) {
            final ListType listTypeLeft = (ListType) dstType;
            final ListType listTypeRight = (ListType) srcType;
            return checkAssignableTypes(listTypeLeft.getListType(), listTypeRight.getListType());
        }

        if ((dstType.getTypeId() == TypeId.NULLABLE) && (srcType.getTypeId() == TypeId.NULLABLE)) {
            final NullableType nullableTypeLeft = (NullableType) dstType;
            final NullableType nullableTypeRight = (NullableType) srcType;

            // nullable<nullable<T>> is forbidden
            if (nullableTypeLeft.getNullableType().getTypeId() == TypeId.NULLABLE) {
                return false;
            }

            // It is the 'null' value. Null value does not have nullable type.
            if (nullableTypeRight.getNullableType() == null) {
                return true;
            }

            // nullable<nullable<T>> is forbidden
            if (nullableTypeRight.getNullableType().getTypeId() == TypeId.NULLABLE) {
                return false;
            }

            return checkAssignableTypes(nullableTypeLeft.getNullableType(), nullableTypeRight.getNullableType());
        }

        if ((dstType.getTypeId() == TypeId.NULLABLE) && (srcType.getTypeId() != TypeId.NULLABLE)) {
            final NullableType nullableTypeLeft = (NullableType) dstType;
            return checkAssignableTypes(nullableTypeLeft.getNullableType(), srcType);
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
    public boolean checkEqualityTypes(Type dstType, Type srcType) {
        if ((dstType == null) || (srcType == null)) {
            return false;
        }

        if ((dstType.getTypeId() == TypeId.NULLABLE) && (srcType.getTypeId() == TypeId.NULLABLE)) {
            final NullableType nullableTypeLeft = (NullableType) dstType;
            final NullableType nullableTypeRight = (NullableType) srcType;

            // It is the 'null' value. Null value does not have nullable type.
            if ((nullableTypeLeft.getNullableType() != null) && (nullableTypeRight.getNullableType() == null)) {
                return true;
            }

            if ((nullableTypeLeft.getNullableType() == null) && (nullableTypeRight.getNullableType() == null)) {
                return true;
            }

            // nullable<nullable<T>> is forbidden
            if (((nullableTypeLeft.getNullableType() != null) && (nullableTypeLeft.getNullableType().getTypeId() == TypeId.NULLABLE)) ||
                    ((nullableTypeRight.getNullableType() != null) && (nullableTypeRight.getNullableType().getTypeId() == TypeId.NULLABLE))) {
                return false;
            }
        }

        return dstType.equals(srcType);
    }

}
