package com.google.firebase.firestore.local;

import android.database.Cursor;
import com.google.firebase.firestore.util.Function;

/* JADX INFO: renamed from: com.google.firebase.firestore.local.e */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0669e implements Function {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f2745a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f2746b;

    public /* synthetic */ C0669e(Object obj, int i) {
        this.f2745a = i;
        this.f2746b = obj;
    }

    @Override // com.google.firebase.firestore.util.Function
    public final Object apply(Object obj) {
        int i = this.f2745a;
        Object obj2 = this.f2746b;
        switch (i) {
            case 0:
                return SQLiteBundleCache.lambda$getBundleMetadata$0((String) obj2, (Cursor) obj);
            default:
                return ((SQLiteMutationQueue) obj2).lambda$getNextMutationBatchAfterBatchId$4((Cursor) obj);
        }
    }
}
