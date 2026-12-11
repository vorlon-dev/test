package com.google.firebase.firestore.local;

import android.database.Cursor;
import com.google.firebase.firestore.util.Consumer;
import java.util.HashMap;

/* JADX INFO: renamed from: com.google.firebase.firestore.local.d */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0668d implements Consumer {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f2743a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f2744b;

    public /* synthetic */ C0668d(Object obj, int i) {
        this.f2743a = i;
        this.f2744b = obj;
    }

    @Override // com.google.firebase.firestore.util.Consumer
    public final void accept(Object obj) {
        int i = this.f2743a;
        Object obj2 = this.f2744b;
        switch (i) {
            case 0:
                MemoryLruReferenceDelegate.lambda$getSequenceNumberCount$0((long[]) obj2, (Long) obj);
                break;
            case 1:
                SQLiteIndexManager.lambda$start$1((HashMap) obj2, (Cursor) obj);
                break;
            case 2:
                SQLiteLruReferenceDelegate.lambda$forEachOrphanedDocumentSequenceNumber$1((Consumer) obj2, (Cursor) obj);
                break;
            case 3:
                SQLiteTargetCache.lambda$getMatchingKeysForTargetId$4((SQLiteTargetCache.DocumentKeysHolder) obj2, (Cursor) obj);
                break;
            default:
                ((SQLiteTargetCache) obj2).lambda$start$0((Cursor) obj);
                break;
        }
    }
}
