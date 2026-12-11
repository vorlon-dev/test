package com.google.firebase.firestore.pipeline;

import p000.si0;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class RawOptions extends AbstractOptions<RawOptions> {
    public static final Companion Companion = new Companion(null);
    public static final RawOptions DEFAULT = new RawOptions(InternalOptions.EMPTY);

    private RawOptions(InternalOptions internalOptions) {
        super(internalOptions);
    }

    @Override // com.google.firebase.firestore.pipeline.AbstractOptions
    public RawOptions self$com_google_firebase_firebase_firestore(InternalOptions internalOptions) {
        internalOptions.getClass();
        return new RawOptions(internalOptions);
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Companion {
        public /* synthetic */ Companion(si0 si0Var) {
            this();
        }

        private Companion() {
        }
    }
}
