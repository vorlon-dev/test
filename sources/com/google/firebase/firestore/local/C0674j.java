package com.google.firebase.firestore.local;

import android.database.Cursor;
import android.database.sqlite.SQLiteStatement;
import com.google.firebase.firestore.model.ResourcePath;
import com.google.firebase.firestore.util.Consumer;
import java.util.HashMap;

/* JADX INFO: renamed from: com.google.firebase.firestore.local.j */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0674j implements Consumer {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f2759a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f2760b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f2761c;

    public /* synthetic */ C0674j(int i, Object obj, Object obj2) {
        this.f2759a = i;
        this.f2760b = obj;
        this.f2761c = obj2;
    }

    @Override // com.google.firebase.firestore.util.Consumer
    public final void accept(Object obj) {
        int i = this.f2759a;
        Object obj2 = this.f2761c;
        Object obj3 = this.f2760b;
        switch (i) {
            case 0:
                ((SQLiteIndexManager) obj3).lambda$start$2((HashMap) obj2, (Cursor) obj);
                break;
            case 1:
                SQLiteSchema.lambda$ensurePathLength$14((boolean[]) obj3, (SQLiteStatement) obj2, (Cursor) obj);
                break;
            case 2:
                SQLiteSchema.lambda$createV8CollectionParentsIndex$10((MemoryIndexManager.MemoryCollectionParentIndex) obj3, (SQLiteStatement) obj2, (ResourcePath) obj);
                break;
            case 3:
                ((SQLiteSchema) obj3).lambda$removeAcknowledgedMutations$1((String) obj2, (Cursor) obj);
                break;
            default:
                ((SQLiteTargetCache) obj3).lambda$forEachTarget$1((Consumer) obj2, (Cursor) obj);
                break;
        }
    }
}
