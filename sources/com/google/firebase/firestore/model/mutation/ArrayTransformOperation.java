package com.google.firebase.firestore.model.mutation;

import com.google.firebase.firestore.model.Values;
import com.google.firestore.p005v1.ArrayValue;
import com.google.firestore.p005v1.Value;
import java.util.Collections;
import java.util.List;
import p000.gf4;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ArrayTransformOperation implements TransformOperation {
    private final List<Value> elements;

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static class Remove extends ArrayTransformOperation {
        public Remove(List<Value> list) {
            super(list);
        }

        @Override // com.google.firebase.firestore.model.mutation.ArrayTransformOperation
        public Value apply(Value value) {
            ArrayValue.Builder builderCoercedFieldValuesArray = ArrayTransformOperation.coercedFieldValuesArray(value);
            for (Value value2 : getElements()) {
                int i = 0;
                while (i < builderCoercedFieldValuesArray.getValuesCount()) {
                    if (builderCoercedFieldValuesArray.getValues(i).equals(value2)) {
                        builderCoercedFieldValuesArray.removeValues(i);
                    } else {
                        i++;
                    }
                }
            }
            return Value.newBuilder().setArrayValue(builderCoercedFieldValuesArray).build();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static class Union extends ArrayTransformOperation {
        public Union(List<Value> list) {
            super(list);
        }

        @Override // com.google.firebase.firestore.model.mutation.ArrayTransformOperation
        public Value apply(Value value) {
            ArrayValue.Builder builderCoercedFieldValuesArray = ArrayTransformOperation.coercedFieldValuesArray(value);
            for (Value value2 : getElements()) {
                if (!Values.contains(builderCoercedFieldValuesArray, value2)) {
                    builderCoercedFieldValuesArray.addValues(value2);
                }
            }
            return Value.newBuilder().setArrayValue(builderCoercedFieldValuesArray).build();
        }
    }

    public ArrayTransformOperation(List<Value> list) {
        this.elements = Collections.unmodifiableList(list);
    }

    public static ArrayValue.Builder coercedFieldValuesArray(Value value) {
        return Values.isArray(value) ? value.getArrayValue().toBuilder() : ArrayValue.newBuilder();
    }

    public abstract Value apply(Value value);

    @Override // com.google.firebase.firestore.model.mutation.TransformOperation
    public Value applyToLocalView(Value value, gf4 gf4Var) {
        return apply(value);
    }

    @Override // com.google.firebase.firestore.model.mutation.TransformOperation
    public Value applyToRemoteDocument(Value value, Value value2) {
        return apply(value);
    }

    @Override // com.google.firebase.firestore.model.mutation.TransformOperation
    public Value computeBaseValue(Value value) {
        return null;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return this.elements.equals(((ArrayTransformOperation) obj).elements);
    }

    public List<Value> getElements() {
        return this.elements;
    }

    public int hashCode() {
        return this.elements.hashCode() + (getClass().hashCode() * 31);
    }
}
