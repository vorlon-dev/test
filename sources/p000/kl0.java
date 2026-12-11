package p000;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import java.util.concurrent.Callable;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class kl0 implements ql0, ab4 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f9325a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f9326b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ long f9327c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f9328d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Object f9329e;

    public /* synthetic */ kl0(C2527ml c2527ml, Iterable iterable, C1393em c1393em, long j) {
        this.f9325a = 2;
        this.f9326b = c2527ml;
        this.f9329e = iterable;
        this.f9328d = c1393em;
        this.f9327c = j;
    }

    @Override // p000.ab4
    /* JADX INFO: renamed from: a */
    public Object mo311a() {
        C2527ml c2527ml = (C2527ml) this.f9326b;
        Iterable iterable = (Iterable) this.f9329e;
        C1393em c1393em = (C1393em) this.f9328d;
        gs3 gs3Var = (gs3) c2527ml.f10675f;
        gs3Var.getClass();
        if (iterable.iterator().hasNext()) {
            String strConcat = "UPDATE events SET num_attempts = num_attempts + 1 WHERE _id in ".concat(gs3.m4300Q(iterable));
            SQLiteDatabase sQLiteDatabaseM4304b = gs3Var.m4304b();
            sQLiteDatabaseM4304b.beginTransaction();
            try {
                sQLiteDatabaseM4304b.compileStatement(strConcat).execute();
                Cursor cursorRawQuery = sQLiteDatabaseM4304b.rawQuery("SELECT COUNT(*), transport_name FROM events WHERE num_attempts >= 16 GROUP BY transport_name", null);
                while (cursorRawQuery.moveToNext()) {
                    try {
                        gs3Var.m4307z(cursorRawQuery.getInt(0), wb2.MAX_RETRIES_REACHED, cursorRawQuery.getString(1));
                    } catch (Throwable th) {
                        cursorRawQuery.close();
                        throw th;
                    }
                }
                cursorRawQuery.close();
                sQLiteDatabaseM4304b.compileStatement("DELETE FROM events WHERE num_attempts >= 16").execute();
                sQLiteDatabaseM4304b.setTransactionSuccessful();
                sQLiteDatabaseM4304b.endTransaction();
            } catch (Throwable th2) {
                sQLiteDatabaseM4304b.endTransaction();
                throw th2;
            }
        }
        gs3Var.m4305o(new ds3(((dl4) c2527ml.f10671b).m3129a() + this.f9327c, c1393em));
        return null;
    }

    @Override // p000.ql0
    /* JADX INFO: renamed from: b */
    public ScheduledFuture mo6855b(r55 r55Var) {
        int i = this.f9325a;
        Object obj = this.f9328d;
        long j = this.f9327c;
        Object obj2 = this.f9329e;
        pl0 pl0Var = (pl0) this.f9326b;
        switch (i) {
            case 0:
                return pl0Var.f13520b.schedule(new nl0(pl0Var, (Runnable) obj2, r55Var, 1), j, (TimeUnit) obj);
            default:
                return pl0Var.f13520b.schedule(new ol0(pl0Var, (Callable) obj2, r55Var, 0), j, (TimeUnit) obj);
        }
    }

    public /* synthetic */ kl0(pl0 pl0Var, Object obj, long j, TimeUnit timeUnit, int i) {
        this.f9325a = i;
        this.f9326b = pl0Var;
        this.f9329e = obj;
        this.f9327c = j;
        this.f9328d = timeUnit;
    }
}
