package com.google.firebase.firestore.pipeline;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class CollectionHints extends AbstractOptions<CollectionHints> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CollectionHints(InternalOptions internalOptions) {
        super(internalOptions);
        internalOptions.getClass();
    }

    @Override // com.google.firebase.firestore.pipeline.AbstractOptions
    public CollectionHints self$com_google_firebase_firebase_firestore(InternalOptions internalOptions) {
        internalOptions.getClass();
        return new CollectionHints(internalOptions);
    }

    public final CollectionHints withForceIndex(String str) {
        str.getClass();
        return with("force_index", str);
    }

    public final CollectionHints withIgnoreIndexFields(String... strArr) {
        strArr.getClass();
        return with("ignore_index_fields", (String[]) Arrays.copyOf(strArr, strArr.length));
    }

    public CollectionHints() {
        this(InternalOptions.EMPTY);
    }
}
