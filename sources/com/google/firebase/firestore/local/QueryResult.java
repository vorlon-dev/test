package com.google.firebase.firestore.local;

import p000.bs1;
import p000.yr1;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public class QueryResult {
    private final yr1 documents;
    private final bs1 remoteKeys;

    public QueryResult(yr1 yr1Var, bs1 bs1Var) {
        this.documents = yr1Var;
        this.remoteKeys = bs1Var;
    }

    public yr1 getDocuments() {
        return this.documents;
    }

    public bs1 getRemoteKeys() {
        return this.remoteKeys;
    }
}
