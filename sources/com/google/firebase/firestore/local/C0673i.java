package com.google.firebase.firestore.local;

import android.database.Cursor;
import android.util.SparseArray;
import com.google.firebase.firestore.core.TargetOrPipeline;
import com.google.firebase.firestore.model.DocumentKey;
import com.google.firebase.firestore.model.FieldIndex;
import com.google.firebase.firestore.util.BackgroundQueue;
import com.google.firebase.firestore.util.Consumer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.TreeSet;

/* JADX INFO: renamed from: com.google.firebase.firestore.local.i */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0673i implements Consumer {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f2755a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f2756b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f2757c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f2758d;

    public /* synthetic */ C0673i(Object obj, Object obj2, Object obj3, int i) {
        this.f2755a = i;
        this.f2756b = obj;
        this.f2757c = obj2;
        this.f2758d = obj3;
    }

    @Override // com.google.firebase.firestore.util.Consumer
    public final void accept(Object obj) {
        int i = this.f2755a;
        Object obj2 = this.f2758d;
        Object obj3 = this.f2757c;
        Object obj4 = this.f2756b;
        switch (i) {
            case 0:
                SQLiteIndexManager.lambda$getExistingIndexEntries$6((TreeSet) obj4, (FieldIndex) obj3, (DocumentKey) obj2, (Cursor) obj);
                break;
            case 1:
                ((SQLiteMutationQueue) obj4).lambda$getAllMutationBatchesAffectingDocumentKeys$8((HashSet) obj3, (ArrayList) obj2, (Cursor) obj);
                break;
            case 2:
                ((SQLiteRemoteDocumentCache) obj4).lambda$getAll$0((BackgroundQueue) obj3, (HashMap) obj2, (Cursor) obj);
                break;
            case 3:
                ((SQLiteTargetCache) obj4).lambda$removeQueries$2((SparseArray) obj3, (int[]) obj2, (Cursor) obj);
                break;
            default:
                ((SQLiteTargetCache) obj4).lambda$getTargetData$3((TargetOrPipeline) obj3, (SQLiteTargetCache.TargetDataHolder) obj2, (Cursor) obj);
                break;
        }
    }
}
