package com.google.firebase.firestore.model.mutation;

import com.google.firebase.firestore.model.Values;
import com.google.firebase.firestore.util.Assert;
import com.google.firestore.p005v1.Value;
import p000.gf4;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public class NumericIncrementTransformOperation extends NumericTransformOperation {
    public NumericIncrementTransformOperation(Value value) {
        super(value);
    }

    private long safeIncrement(long j, long j2) {
        long j3 = j + j2;
        if (((j ^ j3) & (j2 ^ j3)) >= 0) {
            return j3;
        }
        return j3 >= 0 ? Long.MIN_VALUE : Long.MAX_VALUE;
    }

    @Override // com.google.firebase.firestore.model.mutation.TransformOperation
    public Value applyToLocalView(Value value, gf4 gf4Var) {
        Value valueComputeBaseValue = computeBaseValue(value);
        if (Values.isInteger(valueComputeBaseValue) && Values.isInteger(this.operand)) {
            return Value.newBuilder().setIntegerValue(safeIncrement(valueComputeBaseValue.getIntegerValue(), operandAsLong())).build();
        }
        if (Values.isInteger(valueComputeBaseValue)) {
            return Value.newBuilder().setDoubleValue(operandAsDouble() + valueComputeBaseValue.getIntegerValue()).build();
        }
        Assert.hardAssert(Values.isDouble(valueComputeBaseValue), "Expected NumberValue to be of type DoubleValue, but was ", value.getClass().getCanonicalName());
        return Value.newBuilder().setDoubleValue(operandAsDouble() + valueComputeBaseValue.getDoubleValue()).build();
    }

    @Override // com.google.firebase.firestore.model.mutation.NumericTransformOperation, com.google.firebase.firestore.model.mutation.TransformOperation
    public Value computeBaseValue(Value value) {
        return Values.isNumber(value) ? value : Value.newBuilder().setIntegerValue(0L).build();
    }
}
