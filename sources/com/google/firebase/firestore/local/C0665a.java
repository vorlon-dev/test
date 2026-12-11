package com.google.firebase.firestore.local;

import com.google.firebase.firestore.model.FieldIndex;
import com.google.firebase.firestore.model.mutation.MutationBatch;
import java.util.Comparator;

/* JADX INFO: renamed from: com.google.firebase.firestore.local.a */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0665a implements Comparator {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f2737a;

    public /* synthetic */ C0665a(int i) {
        this.f2737a = i;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f2737a) {
            case 0:
                return DocumentReference.lambda$static$0((DocumentReference) obj, (DocumentReference) obj2);
            case 1:
                return DocumentReference.lambda$static$1((DocumentReference) obj, (DocumentReference) obj2);
            case 2:
                return LruGarbageCollector.RollingSequenceNumberBuffer.lambda$static$0((Long) obj, (Long) obj2);
            case 3:
                return SQLiteIndexManager.lambda$new$0((FieldIndex) obj, (FieldIndex) obj2);
            default:
                return SQLiteMutationQueue.lambda$getAllMutationBatchesAffectingDocumentKeys$9((MutationBatch) obj, (MutationBatch) obj2);
        }
    }
}
