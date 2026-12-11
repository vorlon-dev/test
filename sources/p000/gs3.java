package p000;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.os.SystemClock;
import android.util.Base64;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class gs3 implements Closeable {

    /* JADX INFO: renamed from: f */
    public static final wr0 f6110f = new wr0("proto");

    /* JADX INFO: renamed from: a */
    public final yt3 f6111a;

    /* JADX INFO: renamed from: b */
    public final dl4 f6112b;

    /* JADX INFO: renamed from: c */
    public final dl4 f6113c;

    /* JADX INFO: renamed from: d */
    public final C1319dl f6114d;

    /* JADX INFO: renamed from: e */
    public final th3 f6115e;

    public gs3(dl4 dl4Var, dl4 dl4Var2, C1319dl c1319dl, yt3 yt3Var, th3 th3Var) {
        this.f6111a = yt3Var;
        this.f6112b = dl4Var;
        this.f6113c = dl4Var2;
        this.f6114d = c1319dl;
        this.f6115e = th3Var;
    }

    /* JADX INFO: renamed from: Q */
    public static String m4300Q(Iterable iterable) {
        StringBuilder sb = new StringBuilder("(");
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            sb.append(((C2750rl) it.next()).f14858a);
            if (it.hasNext()) {
                sb.append(',');
            }
        }
        sb.append(')');
        return sb.toString();
    }

    /* JADX INFO: renamed from: S */
    public static Object m4301S(Cursor cursor, es3 es3Var) {
        try {
            return es3Var.apply(cursor);
        } finally {
            cursor.close();
        }
    }

    /* JADX INFO: renamed from: i */
    public static Long m4302i(SQLiteDatabase sQLiteDatabase, C1393em c1393em) {
        StringBuilder sb = new StringBuilder("backend_name = ? and priority = ?");
        ArrayList arrayList = new ArrayList(Arrays.asList(c1393em.f4464a, String.valueOf(xf3.m11288a(c1393em.f4466c))));
        byte[] bArr = c1393em.f4465b;
        if (bArr != null) {
            sb.append(" and extras = ?");
            arrayList.add(Base64.encodeToString(bArr, 0));
        } else {
            sb.append(" and extras is null");
        }
        Cursor cursorQuery = sQLiteDatabase.query("transport_contexts", new String[]{"_id"}, sb.toString(), (String[]) arrayList.toArray(new String[0]), null, null, null);
        try {
            return !cursorQuery.moveToNext() ? null : Long.valueOf(cursorQuery.getLong(0));
        } finally {
            cursorQuery.close();
        }
    }

    /* JADX INFO: renamed from: L */
    public final Object m4303L(ab4 ab4Var) {
        SQLiteDatabase sQLiteDatabaseM4304b = m4304b();
        dl4 dl4Var = this.f6113c;
        long jM3129a = dl4Var.m3129a();
        while (true) {
            try {
                sQLiteDatabaseM4304b.beginTransaction();
                try {
                    Object objMo311a = ab4Var.mo311a();
                    sQLiteDatabaseM4304b.setTransactionSuccessful();
                    return objMo311a;
                } finally {
                    sQLiteDatabaseM4304b.endTransaction();
                }
            } catch (SQLiteDatabaseLockedException e) {
                if (dl4Var.m3129a() >= ((long) this.f6114d.f3771c) + jM3129a) {
                    throw new za4("Timed out while trying to acquire the lock.", e);
                }
                SystemClock.sleep(50L);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final SQLiteDatabase m4304b() {
        yt3 yt3Var = this.f6111a;
        Objects.requireNonNull(yt3Var);
        dl4 dl4Var = this.f6113c;
        long jM3129a = dl4Var.m3129a();
        while (true) {
            try {
                return yt3Var.getWritableDatabase();
            } catch (SQLiteDatabaseLockedException e) {
                if (dl4Var.m3129a() >= ((long) this.f6114d.f3771c) + jM3129a) {
                    throw new za4("Timed out while trying to open db.", e);
                }
                SystemClock.sleep(50L);
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f6111a.close();
    }

    /* JADX INFO: renamed from: o */
    public final Object m4305o(es3 es3Var) {
        SQLiteDatabase sQLiteDatabaseM4304b = m4304b();
        sQLiteDatabaseM4304b.beginTransaction();
        try {
            Object objApply = es3Var.apply(sQLiteDatabaseM4304b);
            sQLiteDatabaseM4304b.setTransactionSuccessful();
            return objApply;
        } finally {
            sQLiteDatabaseM4304b.endTransaction();
        }
    }

    /* JADX INFO: renamed from: p */
    public final ArrayList m4306p(SQLiteDatabase sQLiteDatabase, C1393em c1393em, int i) {
        ArrayList arrayList = new ArrayList();
        Long lM4302i = m4302i(sQLiteDatabase, c1393em);
        if (lM4302i == null) {
            return arrayList;
        }
        m4301S(sQLiteDatabase.query("events", new String[]{"_id", "transport_name", "timestamp_ms", "uptime_ms", "payload_encoding", "payload", "code", "inline", "product_id", "pseudonymous_id", "experiment_ids_clear_blob", "experiment_ids_encrypted_blob"}, "context_id = ?", new String[]{lM4302i.toString()}, null, null, null, String.valueOf(i)), new bd0(this, arrayList, c1393em, 11));
        return arrayList;
    }

    /* JADX INFO: renamed from: z */
    public final void m4307z(long j, wb2 wb2Var, String str) {
        m4305o(new ub0(str, j, wb2Var));
    }
}
