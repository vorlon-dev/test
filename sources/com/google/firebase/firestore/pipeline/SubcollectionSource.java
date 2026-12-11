package com.google.firebase.firestore.pipeline;

import com.google.firebase.firestore.UserDataReader;
import com.google.firebase.firestore.model.Values;
import com.google.firestore.p005v1.Value;
import p000.AbstractC2606oe;
import p000.ba0;
import p000.qw3;
import p000.si0;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class SubcollectionSource extends Stage<SubcollectionSource> {
    public static final Companion Companion = new Companion(null);
    private final String path;

    public /* synthetic */ SubcollectionSource(String str, InternalOptions internalOptions, int i, si0 si0Var) {
        this(str, (i & 2) != 0 ? InternalOptions.EMPTY : internalOptions);
    }

    /* JADX INFO: renamed from: of */
    public static final SubcollectionSource m2468of(String str) {
        return Companion.m2469of(str);
    }

    @Override // com.google.firebase.firestore.pipeline.Stage
    public qw3 args$com_google_firebase_firebase_firestore(UserDataReader userDataReader) {
        userDataReader.getClass();
        return AbstractC2606oe.m8078d(new Value[]{Values.encodeValue(this.path)});
    }

    @Override // com.google.firebase.firestore.pipeline.Stage
    public String canonicalId$com_google_firebase_firebase_firestore() {
        StringBuilder sb = new StringBuilder();
        sb.append(getName$com_google_firebase_firebase_firestore());
        sb.append('(');
        return ba0.m1379r(sb, this.path, ')');
    }

    public final String getPath$com_google_firebase_firebase_firestore() {
        return this.path;
    }

    @Override // com.google.firebase.firestore.pipeline.Stage
    public SubcollectionSource self$com_google_firebase_firebase_firestore(InternalOptions internalOptions) {
        internalOptions.getClass();
        return new SubcollectionSource(this.path, internalOptions);
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Companion {
        public /* synthetic */ Companion(si0 si0Var) {
            this();
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: of */
        public final SubcollectionSource m2469of(String str) {
            str.getClass();
            return new SubcollectionSource(str, null, 2, 0 == true ? 1 : 0);
        }

        private Companion() {
        }
    }

    private SubcollectionSource(String str, InternalOptions internalOptions) {
        super("subcollection", internalOptions, null);
        this.path = str;
    }
}
