package com.google.firebase.firestore.local;

import android.database.Cursor;
import com.google.firebase.firestore.core.QueryOrPipeline;
import com.google.firebase.firestore.model.MutableDocument;
import com.google.firebase.firestore.util.Function;
import java.util.Set;

/* JADX INFO: renamed from: com.google.firebase.firestore.local.f */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0670f implements Function {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f2747a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f2748b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f2749c;

    public /* synthetic */ C0670f(int i, Object obj, Object obj2) {
        this.f2747a = i;
        this.f2748b = obj;
        this.f2749c = obj2;
    }

    @Override // com.google.firebase.firestore.util.Function
    public final Object apply(Object obj) {
        int i = this.f2747a;
        Object obj2 = this.f2749c;
        Object obj3 = this.f2748b;
        switch (i) {
            case 0:
                return ((SQLiteBundleCache) obj3).lambda$getNamedQuery$1((String) obj2, (Cursor) obj);
            default:
                return SQLiteRemoteDocumentCache.lambda$getDocumentsMatchingQuery$4((QueryOrPipeline) obj3, (Set) obj2, (MutableDocument) obj);
        }
    }
}
