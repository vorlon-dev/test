package p000;

import android.content.Context;
import android.database.DatabaseErrorHandler;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Log;
import android.util.Pair;
import java.io.File;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class f91 extends SQLiteOpenHelper {
    public static final e91 Companion = new e91();

    /* JADX INFO: renamed from: a */
    public final Context f4896a;

    /* JADX INFO: renamed from: b */
    public final gr3 f4897b;

    /* JADX INFO: renamed from: c */
    public final ia4 f4898c;

    /* JADX INFO: renamed from: d */
    public final boolean f4899d;

    /* JADX INFO: renamed from: e */
    public boolean f4900e;

    /* JADX INFO: renamed from: f */
    public final ig3 f4901f;

    /* JADX INFO: renamed from: v */
    public boolean f4902v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f91(Context context, String str, final gr3 gr3Var, final ia4 ia4Var, boolean z) {
        String string;
        super(context, str, null, ia4Var.f7101a, new DatabaseErrorHandler() { // from class: c91
            @Override // android.database.DatabaseErrorHandler
            public final void onCorruption(SQLiteDatabase sQLiteDatabase) {
                ia4Var.getClass();
                e91 e91Var = f91.Companion;
                sQLiteDatabase.getClass();
                e91Var.getClass();
                gr3 gr3Var2 = gr3Var;
                a91 a91Var = (a91) gr3Var2.f6099b;
                if (a91Var == null || !a91Var.f158a.equals(sQLiteDatabase)) {
                    a91Var = new a91(sQLiteDatabase);
                    gr3Var2.f6099b = a91Var;
                }
                SQLiteDatabase sQLiteDatabase2 = a91Var.f158a;
                Log.e("SupportSQLite", "Corruption reported by sqlite on database: " + a91Var + ".path");
                if (!sQLiteDatabase2.isOpen()) {
                    String path = sQLiteDatabase2.getPath();
                    if (path != null) {
                        ia4.m4887a(path);
                        return;
                    }
                    return;
                }
                List list = null;
                try {
                    try {
                        list = a91Var.f159b;
                    } finally {
                        if (list != null) {
                            Iterator it = list.iterator();
                            while (it.hasNext()) {
                                Object obj = ((Pair) it.next()).second;
                                obj.getClass();
                                ia4.m4887a((String) obj);
                            }
                        } else {
                            String path2 = sQLiteDatabase2.getPath();
                            if (path2 != null) {
                                ia4.m4887a(path2);
                            }
                        }
                    }
                } catch (SQLiteException unused) {
                }
                try {
                    a91Var.close();
                } catch (IOException unused2) {
                }
                if (list != null) {
                    return;
                }
            }
        });
        ia4Var.getClass();
        this.f4896a = context;
        this.f4897b = gr3Var;
        this.f4898c = ia4Var;
        this.f4899d = z;
        if (str == null) {
            string = UUID.randomUUID().toString();
            string.getClass();
        } else {
            string = str;
        }
        File cacheDir = context.getCacheDir();
        cacheDir.getClass();
        this.f4901f = new ig3(string, cacheDir, false);
    }

    /* JADX INFO: renamed from: b */
    public final a91 m3574b(boolean z) {
        ig3 ig3Var = this.f4901f;
        try {
            ig3Var.m4933a((this.f4902v || getDatabaseName() == null) ? false : true);
            this.f4900e = false;
            SQLiteDatabase sQLiteDatabaseM3576o = m3576o(z);
            if (!this.f4900e) {
                return m3575i(sQLiteDatabaseM3576o);
            }
            close();
            return m3574b(z);
        } finally {
            ig3Var.m4934b();
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper, java.lang.AutoCloseable
    public final void close() {
        ig3 ig3Var = this.f4901f;
        try {
            ig3Var.m4933a(ig3Var.f7194a);
            super.close();
            this.f4897b.f6099b = null;
            this.f4902v = false;
        } finally {
            ig3Var.m4934b();
        }
    }

    /* JADX INFO: renamed from: i */
    public final a91 m3575i(SQLiteDatabase sQLiteDatabase) {
        Companion.getClass();
        gr3 gr3Var = this.f4897b;
        gr3Var.getClass();
        a91 a91Var = (a91) gr3Var.f6099b;
        if (a91Var != null && a91Var.f158a.equals(sQLiteDatabase)) {
            return a91Var;
        }
        a91 a91Var2 = new a91(sQLiteDatabase);
        gr3Var.f6099b = a91Var2;
        return a91Var2;
    }

    /* JADX INFO: renamed from: o */
    public final SQLiteDatabase m3576o(boolean z) throws Throwable {
        SQLiteDatabase readableDatabase;
        SQLiteDatabase readableDatabase2;
        File parentFile;
        String databaseName = getDatabaseName();
        Context context = this.f4896a;
        if (databaseName != null && (parentFile = context.getDatabasePath(databaseName).getParentFile()) != null) {
            parentFile.mkdirs();
            if (!parentFile.isDirectory()) {
                Log.w("SupportSQLite", "Invalid database parent file, not a directory: " + parentFile);
            }
        }
        try {
            if (z) {
                SQLiteDatabase writableDatabase = getWritableDatabase();
                writableDatabase.getClass();
                return writableDatabase;
            }
            SQLiteDatabase readableDatabase3 = getReadableDatabase();
            readableDatabase3.getClass();
            return readableDatabase3;
        } catch (Throwable unused) {
            super.close();
            try {
                Thread.sleep(500L);
            } catch (InterruptedException unused2) {
            }
            try {
                if (z) {
                    readableDatabase2 = getWritableDatabase();
                    readableDatabase2.getClass();
                } else {
                    readableDatabase2 = getReadableDatabase();
                    readableDatabase2.getClass();
                }
                return readableDatabase2;
            } catch (Throwable th) {
                super.close();
                if (th instanceof d91) {
                    d91 d91Var = th;
                    int iM1357C = ba0.m1357C(d91Var.f3525a);
                    Throwable th2 = d91Var.f3526b;
                    if (iM1357C == 0 || iM1357C == 1 || iM1357C == 2 || iM1357C == 3 || !(th2 instanceof SQLiteException)) {
                        throw th2;
                    }
                } else if (!(th instanceof SQLiteException) || databaseName == null || !this.f4899d) {
                    throw th;
                }
                context.deleteDatabase(databaseName);
                try {
                    if (z) {
                        readableDatabase = getWritableDatabase();
                        readableDatabase.getClass();
                    } else {
                        readableDatabase = getReadableDatabase();
                        readableDatabase.getClass();
                    }
                    return readableDatabase;
                } catch (d91 e) {
                    throw e.f3526b;
                }
            }
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onConfigure(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.getClass();
        try {
            this.f4898c.mo3170b(m3575i(sQLiteDatabase));
        } catch (Throwable th) {
            throw new d91(1, th);
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onCreate(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.getClass();
        try {
            this.f4898c.mo3171c(m3575i(sQLiteDatabase));
        } catch (Throwable th) {
            throw new d91(2, th);
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onDowngrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        sQLiteDatabase.getClass();
        this.f4900e = true;
        try {
            this.f4898c.mo3172d(m3575i(sQLiteDatabase), i, i2);
        } catch (Throwable th) {
            throw new d91(4, th);
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onOpen(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.getClass();
        if (!this.f4900e) {
            try {
                this.f4898c.mo3173e(m3575i(sQLiteDatabase));
            } catch (Throwable th) {
                throw new d91(5, th);
            }
        }
        this.f4902v = true;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        sQLiteDatabase.getClass();
        this.f4900e = true;
        try {
            this.f4898c.mo3174f(m3575i(sQLiteDatabase), i, i2);
        } catch (Throwable th) {
            throw new d91(3, th);
        }
    }
}
