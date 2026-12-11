package com.google.firebase.firestore.model.mutation;

import com.google.firebase.firestore.model.Values;
import com.google.firestore.p005v1.Value;
import p000.gf4;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public class NumericMaximumTransformOperation extends NumericTransformOperation {
    public NumericMaximumTransformOperation(Value value) {
        super(value);
    }

    @Override // com.google.firebase.firestore.model.mutation.TransformOperation
    public Value applyToLocalView(Value value, gf4 gf4Var) {
        if (!Values.isNumber(value)) {
            return this.operand;
        }
        if (Values.isInteger(value) && Values.isInteger(this.operand)) {
            return Value.newBuilder().setIntegerValue(Math.max(value.getIntegerValue(), operandAsLong())).build();
        }
        double integerValue = Values.isInteger(value) ? value.getIntegerValue() : value.getDoubleValue();
        double dOperandAsDouble = operandAsDouble();
        if (!Double.isNaN(integerValue)) {
            if (Double.isNaN(dOperandAsDouble)) {
                return this.operand;
            }
            return (integerValue != dOperandAsDouble && integerValue <= dOperandAsDouble) ? this.operand : value;
        }
        return value;
    }
}
