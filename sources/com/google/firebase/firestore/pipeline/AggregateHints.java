package com.google.firebase.firestore.pipeline;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class AggregateHints extends AbstractOptions<AggregateHints> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AggregateHints(InternalOptions internalOptions) {
        super(internalOptions);
        internalOptions.getClass();
    }

    @Override // com.google.firebase.firestore.pipeline.AbstractOptions
    public AggregateHints self$com_google_firebase_firebase_firestore(InternalOptions internalOptions) {
        internalOptions.getClass();
        return new AggregateHints(internalOptions);
    }

    public final AggregateHints withForceStreamableEnabled() {
        return with("force_streamable", true);
    }

    public AggregateHints() {
        this(InternalOptions.EMPTY);
    }
}
