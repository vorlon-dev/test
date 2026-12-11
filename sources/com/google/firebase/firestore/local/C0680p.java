package com.google.firebase.firestore.local;

import android.database.Cursor;
import com.google.firebase.firestore.util.Consumer;

/* JADX INFO: renamed from: com.google.firebase.firestore.local.p */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0680p implements Consumer {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f2776a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ SQLiteMutationQueue f2777b;

    public /* synthetic */ C0680p(SQLiteMutationQueue sQLiteMutationQueue, int i) {
        this.f2776a = i;
        this.f2777b = sQLiteMutationQueue;
    }

    @Override // com.google.firebase.firestore.util.Consumer
    public final void accept(Object obj) {
        int i = this.f2776a;
        SQLiteMutationQueue sQLiteMutationQueue = this.f2777b;
        Cursor cursor = (Cursor) obj;
        switch (i) {
            case 0:
                sQLiteMutationQueue.lambda$start$0(cursor);
                break;
            default:
                sQLiteMutationQueue.lambda$loadNextBatchIdAcrossAllUsers$2(cursor);
                break;
        }
    }
}
