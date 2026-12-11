package com.google.firebase.firestore.pipeline;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class CollectionGroupOptions extends AbstractOptions<CollectionGroupOptions> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CollectionGroupOptions(InternalOptions internalOptions) {
        super(internalOptions);
        internalOptions.getClass();
    }

    @Override // com.google.firebase.firestore.pipeline.AbstractOptions
    public CollectionGroupOptions self$com_google_firebase_firebase_firestore(InternalOptions internalOptions) {
        internalOptions.getClass();
        return new CollectionGroupOptions(internalOptions);
    }

    public final CollectionGroupOptions withHints(CollectionHints collectionHints) {
        collectionHints.getClass();
        return adding(collectionHints);
    }

    public CollectionGroupOptions() {
        this(InternalOptions.EMPTY);
    }
}
