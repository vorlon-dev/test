package com.google.firebase.firestore;

import p000.ua3;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class PersistentCacheIndexManager {
    private FirestoreClientProvider client;

    public PersistentCacheIndexManager(FirestoreClientProvider firestoreClientProvider) {
        this.client = firestoreClientProvider;
    }

    public void deleteAllIndexes() {
        this.client.procedure(new ua3(2));
    }

    public void disableIndexAutoCreation() {
        this.client.procedure(new ua3(1));
    }

    public void enableIndexAutoCreation() {
        this.client.procedure(new ua3(0));
    }
}
