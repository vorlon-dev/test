package p000;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ep4 implements ab4 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f4516a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ gs3 f4517b;

    public /* synthetic */ ep4(gs3 gs3Var, int i) {
        this.f4516a = i;
        this.f4517b = gs3Var;
    }

    @Override // p000.ab4
    /* JADX INFO: renamed from: a */
    public final Object mo311a() {
        int i = this.f4516a;
        gs3 gs3Var = this.f4517b;
        boolean z = false;
        switch (i) {
            case 0:
                gs3Var.getClass();
                int i2 = i00.f6881e;
                lb4 lb4Var = new lb4(3, z);
                lb4Var.f9770b = null;
                lb4Var.f9771c = new ArrayList();
                lb4Var.f9772d = null;
                lb4Var.f9773e = "";
                HashMap map = new HashMap();
                SQLiteDatabase sQLiteDatabaseM4304b = gs3Var.m4304b();
                sQLiteDatabaseM4304b.beginTransaction();
                try {
                    i00 i00Var = (i00) gs3.m4301S(sQLiteDatabaseM4304b.rawQuery("SELECT log_source, reason, events_dropped_count FROM log_event_dropped", new String[0]), new bd0(gs3Var, map, lb4Var, 12));
                    sQLiteDatabaseM4304b.setTransactionSuccessful();
                    return i00Var;
                } finally {
                    sQLiteDatabaseM4304b.endTransaction();
                }
            default:
                long jM3129a = gs3Var.f6112b.m3129a() - gs3Var.f6114d.f3772d;
                SQLiteDatabase sQLiteDatabaseM4304b2 = gs3Var.m4304b();
                sQLiteDatabaseM4304b2.beginTransaction();
                try {
                    String[] strArr = {String.valueOf(jM3129a)};
                    Cursor cursorRawQuery = sQLiteDatabaseM4304b2.rawQuery("SELECT COUNT(*), transport_name FROM events WHERE timestamp_ms < ? GROUP BY transport_name", strArr);
                    while (cursorRawQuery.moveToNext()) {
                        try {
                            gs3Var.m4307z(cursorRawQuery.getInt(0), wb2.MESSAGE_TOO_OLD, cursorRawQuery.getString(1));
                        } catch (Throwable th) {
                            cursorRawQuery.close();
                            throw th;
                        }
                    }
                    cursorRawQuery.close();
                    int iDelete = sQLiteDatabaseM4304b2.delete("events", "timestamp_ms < ?", strArr);
                    sQLiteDatabaseM4304b2.setTransactionSuccessful();
                    sQLiteDatabaseM4304b2.endTransaction();
                    return Integer.valueOf(iDelete);
                } catch (Throwable th2) {
                    sQLiteDatabaseM4304b2.endTransaction();
                    throw th2;
                }
        }
    }
}
