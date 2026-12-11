package com.google.firebase.firestore.local;

import android.database.Cursor;
import com.google.firebase.firestore.util.Function;

/* JADX INFO: renamed from: com.google.firebase.firestore.local.l */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0676l implements Function {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f2767a;

    public /* synthetic */ C0676l(int i) {
        this.f2767a = i;
    }

    @Override // com.google.firebase.firestore.util.Function
    public final Object apply(Object obj) {
        Cursor cursor = (Cursor) obj;
        switch (this.f2767a) {
            case 0:
                return SQLiteLruReferenceDelegate.lambda$getSequenceNumberCount$0(cursor);
            case 1:
                return SQLiteMutationQueue.lambda$getHighestUnacknowledgedBatchId$5(cursor);
            case 2:
                return SQLiteRemoteDocumentCache.lambda$fetchMassiveDocumentInChunks$1(cursor);
            default:
                return SQLiteSchema.lambda$ensureSequenceNumbers$7(cursor);
        }
    }
}
