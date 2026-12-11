package com.google.firebase.firestore.model.mutation;

import com.google.firebase.firestore.model.Values;
import com.google.firebase.firestore.util.Assert;
import com.google.firestore.p005v1.Value;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class NumericTransformOperation implements TransformOperation {
    protected final Value operand;

    public NumericTransformOperation(Value value) {
        Assert.hardAssert(Values.isNumber(value), "NumericTransformOperation expects a NumberValue operand", new Object[0]);
        this.operand = value;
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
        return this.operand.equals(((NumericTransformOperation) obj).operand);
    }

    public Value getOperand() {
        return this.operand;
    }

    public int hashCode() {
        return this.operand.hashCode() + (getClass().hashCode() * 31);
    }

    public double operandAsDouble() {
        boolean zIsDouble = Values.isDouble(this.operand);
        Value value = this.operand;
        if (zIsDouble) {
            return value.getDoubleValue();
        }
        boolean zIsInteger = Values.isInteger(value);
        Value value2 = this.operand;
        if (zIsInteger) {
            return value2.getIntegerValue();
        }
        throw Assert.fail("Expected 'operand' to be of Number type, but was " + value2.getClass().getCanonicalName(), new Object[0]);
    }

    public long operandAsLong() {
        boolean zIsDouble = Values.isDouble(this.operand);
        Value value = this.operand;
        if (zIsDouble) {
            return (long) value.getDoubleValue();
        }
        boolean zIsInteger = Values.isInteger(value);
        Value value2 = this.operand;
        if (zIsInteger) {
            return value2.getIntegerValue();
        }
        throw Assert.fail("Expected 'operand' to be of Number type, but was " + value2.getClass().getCanonicalName(), new Object[0]);
    }

    @Override // com.google.firebase.firestore.model.mutation.TransformOperation
    public Value applyToRemoteDocument(Value value, Value value2) {
        return value2;
    }
}
