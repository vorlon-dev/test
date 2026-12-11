package com.google.firebase.firestore.pipeline.evaluation;

import com.google.firestore.p005v1.Value;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class EvaluateResultError extends EvaluateResult {
    public static final EvaluateResultError INSTANCE = new EvaluateResultError();
    private static final boolean isError = true;
    private static final boolean isSuccess = false;
    private static final boolean isUnset = false;
    private static final Value value = null;

    private EvaluateResultError() {
        super(null);
    }

    @Override // com.google.firebase.firestore.pipeline.evaluation.EvaluateResult
    public Value getValue() {
        return value;
    }

    @Override // com.google.firebase.firestore.pipeline.evaluation.EvaluateResult
    public boolean isError() {
        return isError;
    }

    @Override // com.google.firebase.firestore.pipeline.evaluation.EvaluateResult
    public boolean isSuccess() {
        return isSuccess;
    }

    @Override // com.google.firebase.firestore.pipeline.evaluation.EvaluateResult
    public boolean isUnset() {
        return isUnset;
    }
}
