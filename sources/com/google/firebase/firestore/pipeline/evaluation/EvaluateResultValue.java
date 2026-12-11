package com.google.firebase.firestore.pipeline.evaluation;

import com.google.firestore.p005v1.Value;
import p000.nz1;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class EvaluateResultValue extends EvaluateResult {
    private final boolean isError;
    private final boolean isSuccess;
    private final boolean isUnset;
    private final Value value;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EvaluateResultValue(Value value) {
        super(null);
        value.getClass();
        this.value = value;
        this.isSuccess = true;
    }

    public static /* synthetic */ EvaluateResultValue copy$default(EvaluateResultValue evaluateResultValue, Value value, int i, Object obj) {
        if ((i & 1) != 0) {
            value = evaluateResultValue.value;
        }
        return evaluateResultValue.copy(value);
    }

    public final Value component1() {
        return this.value;
    }

    public final EvaluateResultValue copy(Value value) {
        value.getClass();
        return new EvaluateResultValue(value);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof EvaluateResultValue) && nz1.m7903b(this.value, ((EvaluateResultValue) obj).value);
    }

    @Override // com.google.firebase.firestore.pipeline.evaluation.EvaluateResult
    public Value getValue() {
        return this.value;
    }

    public int hashCode() {
        return this.value.hashCode();
    }

    @Override // com.google.firebase.firestore.pipeline.evaluation.EvaluateResult
    public boolean isError() {
        return this.isError;
    }

    @Override // com.google.firebase.firestore.pipeline.evaluation.EvaluateResult
    public boolean isSuccess() {
        return this.isSuccess;
    }

    @Override // com.google.firebase.firestore.pipeline.evaluation.EvaluateResult
    public boolean isUnset() {
        return this.isUnset;
    }

    public String toString() {
        return "EvaluateResultValue(value=" + this.value + ')';
    }
}
