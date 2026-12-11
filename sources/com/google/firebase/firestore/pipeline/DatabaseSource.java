package com.google.firebase.firestore.pipeline;

import com.google.firebase.firestore.UserDataReader;
import p000.lu2;
import p000.nz1;
import p000.or0;
import p000.qw3;
import p000.si0;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class DatabaseSource extends Stage<DatabaseSource> {
    public /* synthetic */ DatabaseSource(InternalOptions internalOptions, int i, si0 si0Var) {
        this((i & 1) != 0 ? InternalOptions.EMPTY : internalOptions);
    }

    @Override // com.google.firebase.firestore.pipeline.Stage
    public qw3 args$com_google_firebase_firebase_firestore(UserDataReader userDataReader) {
        userDataReader.getClass();
        return or0.f12860a;
    }

    @Override // com.google.firebase.firestore.pipeline.Stage
    public String canonicalId$com_google_firebase_firebase_firestore() {
        throw new lu2("An operation is not implemented: Not yet implemented");
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof DatabaseSource) {
            return nz1.m7903b(getOptions$com_google_firebase_firebase_firestore(), ((DatabaseSource) obj).getOptions$com_google_firebase_firebase_firestore());
        }
        return false;
    }

    public int hashCode() {
        return getOptions$com_google_firebase_firebase_firestore().hashCode();
    }

    @Override // com.google.firebase.firestore.pipeline.Stage
    public DatabaseSource self$com_google_firebase_firebase_firestore(InternalOptions internalOptions) {
        internalOptions.getClass();
        return new DatabaseSource(internalOptions);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public DatabaseSource() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DatabaseSource(InternalOptions internalOptions) {
        super("database", internalOptions, null);
        internalOptions.getClass();
    }
}
