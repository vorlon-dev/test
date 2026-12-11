package com.google.firebase.firestore.pipeline;

import com.google.firestore.p005v1.Value;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class UnnestOptions extends AbstractOptions<UnnestOptions> {
    public UnnestOptions() {
        this(InternalOptions.EMPTY);
    }

    @Override // com.google.firebase.firestore.pipeline.AbstractOptions
    public UnnestOptions self$com_google_firebase_firebase_firestore(InternalOptions internalOptions) {
        internalOptions.getClass();
        return new UnnestOptions(internalOptions);
    }

    public final UnnestOptions withIndexField(String str) {
        str.getClass();
        Value valueBuild = Value.newBuilder().setFieldReferenceValue(str).build();
        valueBuild.getClass();
        return with("index_field", valueBuild);
    }

    private UnnestOptions(InternalOptions internalOptions) {
        super(internalOptions);
    }
}
