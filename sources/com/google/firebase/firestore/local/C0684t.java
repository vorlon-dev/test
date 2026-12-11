package com.google.firebase.firestore.local;

import android.database.Cursor;
import com.google.firebase.firestore.util.Consumer;

/* JADX INFO: renamed from: com.google.firebase.firestore.local.t */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0684t implements Consumer {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f2789a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ SQLiteSchema f2790b;

    public /* synthetic */ C0684t(SQLiteSchema sQLiteSchema, int i) {
        this.f2789a = i;
        this.f2790b = sQLiteSchema;
    }

    @Override // com.google.firebase.firestore.util.Consumer
    public final void accept(Object obj) {
        int i = this.f2789a;
        SQLiteSchema sQLiteSchema = this.f2790b;
        Cursor cursor = (Cursor) obj;
        switch (i) {
            case 0:
                sQLiteSchema.lambda$removeAcknowledgedMutations$2(cursor);
                break;
            case 1:
                sQLiteSchema.lambda$dropLastLimboFreeSnapshotVersion$6(cursor);
                break;
            default:
                sQLiteSchema.lambda$rewriteCanonicalIds$13(cursor);
                break;
        }
    }
}
