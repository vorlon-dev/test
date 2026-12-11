package com.google.firebase.firestore.local;

import android.database.Cursor;
import com.google.firebase.firestore.util.Consumer;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.google.firebase.firestore.local.m */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0677m implements Consumer {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f2768a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ SQLiteMutationQueue f2769b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ ArrayList f2770c;

    public /* synthetic */ C0677m(SQLiteMutationQueue sQLiteMutationQueue, ArrayList arrayList, int i) {
        this.f2768a = i;
        this.f2769b = sQLiteMutationQueue;
        this.f2770c = arrayList;
    }

    @Override // com.google.firebase.firestore.util.Consumer
    public final void accept(Object obj) {
        int i = this.f2768a;
        ArrayList arrayList = this.f2770c;
        SQLiteMutationQueue sQLiteMutationQueue = this.f2769b;
        Cursor cursor = (Cursor) obj;
        switch (i) {
            case 0:
                sQLiteMutationQueue.lambda$getAllMutationBatchesAffectingDocumentKey$7(arrayList, cursor);
                break;
            default:
                sQLiteMutationQueue.lambda$getAllMutationBatches$6(arrayList, cursor);
                break;
        }
    }
}
