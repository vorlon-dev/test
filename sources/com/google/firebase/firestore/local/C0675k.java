package com.google.firebase.firestore.local;

import android.database.Cursor;
import com.google.firebase.firestore.model.ResourcePath;
import com.google.firebase.firestore.util.BackgroundQueue;
import com.google.firebase.firestore.util.Consumer;
import com.google.firebase.firestore.util.Function;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: renamed from: com.google.firebase.firestore.local.k */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0675k implements Consumer {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f2762a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f2763b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f2764c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f2765d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Object f2766e;

    public /* synthetic */ C0675k(Object obj, Object obj2, Object obj3, Object obj4, int i) {
        this.f2762a = i;
        this.f2763b = obj;
        this.f2764c = obj2;
        this.f2765d = obj3;
        this.f2766e = obj4;
    }

    @Override // com.google.firebase.firestore.util.Consumer
    public final void accept(Object obj) {
        int i = this.f2762a;
        Object obj2 = this.f2766e;
        Object obj3 = this.f2765d;
        Object obj4 = this.f2764c;
        Object obj5 = this.f2763b;
        switch (i) {
            case 0:
                ((SQLiteLruReferenceDelegate) obj5).lambda$removeOrphanedDocuments$2((int[]) obj4, (ArrayList) obj3, (ResourcePath[]) obj2, (Cursor) obj);
                break;
            default:
                ((SQLiteRemoteDocumentCache) obj5).lambda$getAll$2((BackgroundQueue) obj4, (HashMap) obj3, (Function) obj2, (Cursor) obj);
                break;
        }
    }
}
