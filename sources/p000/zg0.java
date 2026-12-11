package p000;

import android.content.Context;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.database.DatabaseUtils;
import android.database.SQLException;
import android.database.sqlite.SQLiteCantOpenDatabaseException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteStatement;
import android.os.Build;
import android.util.Log;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class zg0 {

    /* JADX INFO: renamed from: n */
    public static Boolean f20493n;

    /* JADX INFO: renamed from: a */
    public final boolean f20494a;

    /* JADX INFO: renamed from: b */
    public final String f20495b;

    /* JADX INFO: renamed from: c */
    public final int f20496c;

    /* JADX INFO: renamed from: d */
    public final int f20497d;

    /* JADX INFO: renamed from: e */
    public final Context f20498e;

    /* JADX INFO: renamed from: h */
    public fh0 f20501h;

    /* JADX INFO: renamed from: i */
    public SQLiteDatabase f20502i;

    /* JADX INFO: renamed from: l */
    public Integer f20505l;

    /* JADX INFO: renamed from: f */
    public final ArrayList f20499f = new ArrayList();

    /* JADX INFO: renamed from: g */
    public final HashMap f20500g = new HashMap();

    /* JADX INFO: renamed from: j */
    public int f20503j = 0;

    /* JADX INFO: renamed from: k */
    public int f20504k = 0;

    /* JADX INFO: renamed from: m */
    public int f20506m = 0;

    public zg0(Context context, String str, int i, int i2, boolean z) {
        this.f20498e = context;
        this.f20495b = str;
        this.f20494a = z;
        this.f20496c = i;
        this.f20497d = i2;
    }

    /* JADX INFO: renamed from: a */
    public static void m11977a(SQLiteStatement sQLiteStatement, Object[] objArr) {
        int i = 0;
        while (i < objArr.length) {
            Object obj = objArr[i];
            i++;
            if (obj == null) {
                sQLiteStatement.bindNull(i);
            } else if (obj instanceof byte[]) {
                sQLiteStatement.bindBlob(i, (byte[]) obj);
            } else if ((obj instanceof Double) || (obj instanceof Float)) {
                sQLiteStatement.bindDouble(i, ((Number) obj).doubleValue());
            } else if (obj instanceof Number) {
                sQLiteStatement.bindLong(i, ((Number) obj).longValue());
            } else if (obj instanceof Boolean) {
                sQLiteStatement.bindLong(i, ((Boolean) obj).booleanValue() ? 1L : 0L);
            } else {
                sQLiteStatement.bindString(i, obj.toString());
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public static HashMap m11978d(Cursor cursor, Integer num) {
        Object objValueOf;
        HashMap map = null;
        ArrayList arrayList = null;
        int columnCount = 0;
        while (cursor.moveToNext()) {
            if (map == null) {
                arrayList = new ArrayList();
                map = new HashMap();
                columnCount = cursor.getColumnCount();
                map.put("columns", Arrays.asList(cursor.getColumnNames()));
                map.put("rows", arrayList);
            }
            ArrayList arrayList2 = new ArrayList(columnCount);
            for (int i = 0; i < columnCount; i++) {
                int type = cursor.getType(i);
                if (type == 1) {
                    objValueOf = Long.valueOf(cursor.getLong(i));
                } else if (type == 2) {
                    objValueOf = Double.valueOf(cursor.getDouble(i));
                } else if (type != 3) {
                    objValueOf = type != 4 ? null : cursor.getBlob(i);
                } else {
                    objValueOf = cursor.getString(i);
                }
                arrayList2.add(objValueOf);
            }
            arrayList.add(arrayList2);
            if (num != null && arrayList.size() >= num.intValue()) {
                break;
            }
        }
        return map == null ? new HashMap() : map;
    }

    /* JADX INFO: renamed from: b */
    public final void m11979b() {
        HashMap map = this.f20500g;
        if (!map.isEmpty() && this.f20497d >= 1) {
            Log.d("Sqflite", m11986j() + map.size() + " cursor(s) are left opened");
        }
        this.f20502i.close();
    }

    /* JADX INFO: renamed from: c */
    public final void m11980c(b54 b54Var) {
        try {
            int i = b54Var.f1334a;
            if (vx5.m10768g(this.f20497d)) {
                Log.d("Sqflite", m11986j() + "closing cursor " + i);
            }
            this.f20500g.remove(Integer.valueOf(i));
            b54Var.f1336c.close();
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: e */
    public final boolean m11981e(jd1 jd1Var) {
        h54 h54VarM6459M = jd1Var.m6459M();
        if (this.f20497d >= 1) {
            Log.d("Sqflite", m11986j() + h54VarM6459M);
        }
        try {
            SQLiteStatement sQLiteStatementCompileStatement = this.f20502i.compileStatement(h54VarM6459M.f6370a);
            m11977a(sQLiteStatementCompileStatement, h54VarM6459M.m4429b());
            long jExecuteInsert = sQLiteStatementCompileStatement.executeInsert();
            if (jd1Var.mo6457J()) {
                jd1Var.success(null);
                return true;
            }
            jd1Var.success(Long.valueOf(jExecuteInsert));
            return true;
        } catch (Exception e) {
            m11988l(e, jd1Var);
            return false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [h54, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r1v4, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r1v6, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r2v10, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r9v0, types: [jd1] */
    /* JADX INFO: renamed from: f */
    public final boolean m11982f(jd1 jd1Var) throws Throwable {
        Integer num = (Integer) jd1Var.mo6455G("cursorPageSize");
        ?? M6459M = jd1Var.m6459M();
        if (this.f20497d >= 1) {
            Log.d("Sqflite", m11986j() + M6459M);
        }
        b54 b54Var = null;
        try {
            try {
                M6459M = this.f20502i.rawQueryWithFactory(new xg0(M6459M, 1), M6459M.f6370a, tx3.f16546a, null);
                try {
                    HashMap mapM11978d = m11978d(M6459M, num);
                    if (num != null && !M6459M.isLast() && !M6459M.isAfterLast()) {
                        int i = this.f20506m + 1;
                        this.f20506m = i;
                        mapM11978d.put("cursorId", Integer.valueOf(i));
                        b54 b54Var2 = new b54(i, num.intValue(), M6459M);
                        try {
                            this.f20500g.put(Integer.valueOf(i), b54Var2);
                            b54Var = b54Var2;
                        } catch (Exception e) {
                            e = e;
                            b54Var = b54Var2;
                            m11988l(e, jd1Var);
                            if (b54Var != null) {
                                m11980c(b54Var);
                            }
                            if (b54Var != null || M6459M == 0) {
                                return false;
                            }
                            M6459M.close();
                            return false;
                        } catch (Throwable th) {
                            th = th;
                            b54Var = b54Var2;
                            if (b54Var == null && M6459M != 0) {
                                M6459M.close();
                            }
                            throw th;
                        }
                    }
                    jd1Var.success(mapM11978d);
                    if (b54Var == null) {
                        M6459M.close();
                    }
                    return true;
                } catch (Exception e2) {
                    e = e2;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception e3) {
            e = e3;
            M6459M = 0;
        } catch (Throwable th3) {
            th = th3;
            M6459M = 0;
        }
    }

    /* JADX INFO: renamed from: g */
    public final boolean m11983g(jd1 jd1Var) {
        h54 h54VarM6459M = jd1Var.m6459M();
        if (this.f20497d >= 1) {
            Log.d("Sqflite", m11986j() + h54VarM6459M);
        }
        try {
            SQLiteStatement sQLiteStatementCompileStatement = this.f20502i.compileStatement(h54VarM6459M.f6370a);
            m11977a(sQLiteStatementCompileStatement, h54VarM6459M.m4429b());
            int iExecuteUpdateDelete = sQLiteStatementCompileStatement.executeUpdateDelete();
            if (jd1Var.mo6457J()) {
                jd1Var.success(null);
                return true;
            }
            jd1Var.success(Integer.valueOf(iExecuteUpdateDelete));
            return true;
        } catch (Exception e) {
            m11988l(e, jd1Var);
            return false;
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m11984h(h54 h54Var) {
        String str = h54Var.f6370a;
        SQLiteDatabase sQLiteDatabase = this.f20502i;
        try {
            sQLiteDatabase.execSQL(str, h54Var.m4429b());
        } catch (SQLiteException e) {
            String message = e.getMessage();
            if (DatabaseUtils.getSqlStatementType(str) != 7 || message == null || !message.contains("Queries can be performed")) {
                throw e;
            }
            Cursor cursorRawQueryWithFactory = sQLiteDatabase.rawQueryWithFactory(new xg0(h54Var, 0), str, tx3.f16546a, null);
            try {
                cursorRawQueryWithFactory.getCount();
                cursorRawQueryWithFactory.close();
            } catch (Throwable th) {
                if (cursorRawQueryWithFactory != null) {
                    try {
                        cursorRawQueryWithFactory.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public final boolean m11985i(jd1 jd1Var) {
        h54 h54VarM6459M = jd1Var.m6459M();
        if (this.f20497d >= 1) {
            Log.d("Sqflite", m11986j() + h54VarM6459M);
        }
        Object objMo6455G = jd1Var.mo6455G("inTransaction");
        Boolean bool = objMo6455G instanceof Boolean ? (Boolean) objMo6455G : null;
        try {
            m11984h(h54VarM6459M);
            synchronized (this) {
                try {
                    if (Boolean.TRUE.equals(bool)) {
                        this.f20503j++;
                    } else if (Boolean.FALSE.equals(bool)) {
                        this.f20503j--;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return true;
        } catch (Exception e) {
            if (Boolean.FALSE.equals(bool)) {
                String str = h54VarM6459M.f6370a;
                SQLiteDatabase sQLiteDatabase = this.f20502i;
                try {
                    if (!sQLiteDatabase.inTransaction()) {
                        synchronized (this) {
                            this.f20503j = 0;
                            int sqlStatementType = DatabaseUtils.getSqlStatementType(str);
                            if ((sqlStatementType == 5 || sqlStatementType == 6) && (e instanceof SQLException)) {
                                try {
                                    sQLiteDatabase.execSQL(";ROLLBACK");
                                    if (this.f20497d >= 1) {
                                        Log.d("Sqflite", m11986j() + "rolled back the transaction left by the failed " + str);
                                    }
                                } catch (Exception e2) {
                                    if (vx5.m10768g(this.f20497d)) {
                                        Log.d("Sqflite", m11986j() + "no transaction to roll back: " + e2.getMessage());
                                    }
                                }
                            }
                        }
                    }
                } catch (Exception unused) {
                }
            }
            if (bool == null) {
                m11988l(e, jd1Var);
            } else {
                m11987k(e, jd1Var);
            }
            return false;
        }
    }

    /* JADX INFO: renamed from: j */
    public final String m11986j() {
        StringBuilder sb = new StringBuilder("[");
        Thread threadCurrentThread = Thread.currentThread();
        sb.append(this.f20496c + "," + threadCurrentThread.getName() + "(" + AbstractC3071z2.m11865d(threadCurrentThread) + ")");
        sb.append("] ");
        return sb.toString();
    }

    /* JADX INFO: renamed from: k */
    public final void m11987k(Exception exc, jd1 jd1Var) {
        if (exc instanceof SQLiteCantOpenDatabaseException) {
            jd1Var.mo6461a(null, "open_failed " + this.f20495b);
        } else if (exc instanceof SQLException) {
            jd1Var.mo6461a(pd6.m8883w(jd1Var), exc.getMessage());
        } else {
            jd1Var.mo6461a(pd6.m8883w(jd1Var), exc.getMessage());
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m11988l(Exception exc, jd1 jd1Var) {
        if ((exc instanceof SQLException) && !(exc instanceof SQLiteCantOpenDatabaseException)) {
            SQLiteDatabase sQLiteDatabase = this.f20502i;
            try {
                if (sQLiteDatabase.inTransaction()) {
                    sQLiteDatabase.execSQL(";BEGIN");
                    while (sQLiteDatabase.inTransaction()) {
                        try {
                            try {
                                sQLiteDatabase.endTransaction();
                            } catch (SQLException unused) {
                            }
                        } catch (Exception unused2) {
                        }
                    }
                    synchronized (this) {
                        this.f20503j = 0;
                    }
                    this.f20505l = null;
                    if (this.f20497d >= 1) {
                        Log.d("Sqflite", m11986j().concat("transaction rolled back by SQLite"));
                    }
                    HashMap mapM8883w = pd6.m8883w(jd1Var);
                    mapM8883w.put("transactionClosed", Boolean.TRUE);
                    jd1Var.mo6461a(mapM8883w, exc.getMessage());
                    return;
                }
            } catch (Exception unused3) {
            }
        }
        m11987k(exc, jd1Var);
    }

    /* JADX INFO: renamed from: m */
    public final synchronized boolean m11989m() {
        return this.f20503j > 0;
    }

    /* JADX INFO: renamed from: n */
    public final void m11990n() {
        if (f20493n == null) {
            Context context = this.f20498e;
            boolean z = false;
            try {
                String packageName = context.getPackageName();
                if ((Build.VERSION.SDK_INT >= 33 ? context.getPackageManager().getApplicationInfo(packageName, PackageManager.ApplicationInfoFlags.of(128L)) : context.getPackageManager().getApplicationInfo(packageName, 128)).metaData.getBoolean("com.tekartik.sqflite.wal_enabled", false)) {
                    z = true;
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            f20493n = Boolean.valueOf(z);
            if (z && vx5.m10768g(this.f20497d)) {
                Log.d("Sqflite", m11986j().concat("[sqflite] WAL enabled"));
            }
        }
        this.f20502i = SQLiteDatabase.openDatabase(this.f20495b, null, f20493n.booleanValue() ? 805306368 : 268435456);
    }

    /* JADX INFO: renamed from: o */
    public final void m11991o() {
        if (this.f20505l != null || this.f20499f.isEmpty()) {
            return;
        }
        this.f20501h.m3615b(this, new k61(this, 18));
    }

    /* JADX INFO: renamed from: p */
    public final void m11992p(ql2 ql2Var, Runnable runnable) {
        Integer num = (Integer) ql2Var.mo6455G("transactionId");
        Integer num2 = this.f20505l;
        if (num2 == null) {
            runnable.run();
            return;
        }
        if (num == null || !(num.equals(num2) || num.intValue() == -1)) {
            this.f20499f.add(new yj3(runnable));
        } else {
            runnable.run();
            m11991o();
        }
    }
}
