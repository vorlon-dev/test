package p000;

import android.database.Cursor;
import com.google.firebase.firestore.local.SQLiteOverlayMigrationManager;
import com.google.firebase.firestore.util.Consumer;
import java.util.HashSet;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class hs3 implements Consumer {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f6774a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f6775b;

    public /* synthetic */ hs3(Object obj, int i) {
        this.f6774a = i;
        this.f6775b = obj;
    }

    @Override // com.google.firebase.firestore.util.Consumer
    public final void accept(Object obj) {
        int i = this.f6774a;
        Object obj2 = this.f6775b;
        switch (i) {
            case 0:
                SQLiteOverlayMigrationManager.lambda$hasPendingOverlayMigration$2((Boolean[]) obj2, (Cursor) obj);
                break;
            default:
                SQLiteOverlayMigrationManager.lambda$getAllUserIds$1((HashSet) obj2, (Cursor) obj);
                break;
        }
    }
}
