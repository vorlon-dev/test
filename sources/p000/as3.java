package p000;

import android.database.Cursor;
import com.google.firebase.firestore.local.SQLiteDocumentOverlayCache;
import com.google.firebase.firestore.util.BackgroundQueue;
import com.google.firebase.firestore.util.Consumer;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class as3 implements Consumer {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f1076a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ SQLiteDocumentOverlayCache f1077b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ BackgroundQueue f1078c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Map f1079d;

    public /* synthetic */ as3(SQLiteDocumentOverlayCache sQLiteDocumentOverlayCache, BackgroundQueue backgroundQueue, Map map, int i) {
        this.f1076a = i;
        this.f1077b = sQLiteDocumentOverlayCache;
        this.f1078c = backgroundQueue;
        this.f1079d = map;
    }

    @Override // com.google.firebase.firestore.util.Consumer
    public final void accept(Object obj) {
        int i = this.f1076a;
        Map map = this.f1079d;
        BackgroundQueue backgroundQueue = this.f1078c;
        SQLiteDocumentOverlayCache sQLiteDocumentOverlayCache = this.f1077b;
        switch (i) {
            case 0:
                sQLiteDocumentOverlayCache.lambda$getOverlays$2(backgroundQueue, (HashMap) map, (Cursor) obj);
                break;
            case 1:
                sQLiteDocumentOverlayCache.lambda$getOverlays$4(backgroundQueue, (HashMap) map, (Cursor) obj);
                break;
            default:
                sQLiteDocumentOverlayCache.lambda$processSingleCollection$1(backgroundQueue, map, (Cursor) obj);
                break;
        }
    }
}
