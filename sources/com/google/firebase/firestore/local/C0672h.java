package com.google.firebase.firestore.local;

import android.database.Cursor;
import com.google.firebase.firestore.util.Consumer;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.google.firebase.firestore.local.h */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0672h implements Consumer {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f2753a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ArrayList f2754b;

    public /* synthetic */ C0672h(int i, ArrayList arrayList) {
        this.f2753a = i;
        this.f2754b = arrayList;
    }

    @Override // com.google.firebase.firestore.util.Consumer
    public final void accept(Object obj) {
        int i = this.f2753a;
        ArrayList arrayList = this.f2754b;
        Cursor cursor = (Cursor) obj;
        switch (i) {
            case 0:
                SQLiteIndexManager.lambda$getCollectionParents$3(arrayList, cursor);
                break;
            case 1:
                SQLiteIndexManager.lambda$getDocumentsMatchingTarget$7(arrayList, cursor);
                break;
            case 2:
                SQLiteMutationQueue.lambda$performConsistencyCheck$11(arrayList, cursor);
                break;
            default:
                SQLiteMutationQueue.lambda$loadNextBatchIdAcrossAllUsers$1(arrayList, cursor);
                break;
        }
    }
}
