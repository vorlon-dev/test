package p000;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteStatement;
import java.io.Closeable;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class a91 implements Closeable {
    public static final y81 Companion = new y81();

    /* JADX INFO: renamed from: c */
    public static final String[] f156c = {"", " OR ROLLBACK ", " OR ABORT ", " OR FAIL ", " OR IGNORE ", " OR REPLACE "};

    /* JADX INFO: renamed from: d */
    public static final String[] f157d = new String[0];

    /* JADX INFO: renamed from: a */
    public final SQLiteDatabase f158a;

    /* JADX INFO: renamed from: b */
    public final List f159b;

    public a91(SQLiteDatabase sQLiteDatabase) {
        this.f158a = sQLiteDatabase;
        this.f159b = sQLiteDatabase.getAttachedDbs();
    }

    /* JADX INFO: renamed from: L */
    public final void m225L(Object[] objArr) {
        this.f158a.execSQL("INSERT OR REPLACE INTO `Preference` (`key`, `long_value`) VALUES (@key, @long_value)", objArr);
    }

    /* JADX INFO: renamed from: Q */
    public final boolean m226Q() {
        return this.f158a.inTransaction();
    }

    /* JADX INFO: renamed from: S */
    public final boolean m227S() {
        return this.f158a.isWriteAheadLoggingEnabled();
    }

    /* JADX INFO: renamed from: T */
    public final Cursor m228T(oa4 oa4Var) {
        Cursor cursorRawQueryWithFactory = this.f158a.rawQueryWithFactory(new xg0(new z81(oa4Var), 2), oa4Var.mo3863b(), f157d, null);
        cursorRawQueryWithFactory.getClass();
        return cursorRawQueryWithFactory;
    }

    /* JADX INFO: renamed from: U */
    public final void m229U() {
        this.f158a.setTransactionSuccessful();
    }

    /* JADX INFO: renamed from: b */
    public final void m230b() {
        this.f158a.beginTransaction();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f158a.close();
    }

    /* JADX INFO: renamed from: i */
    public final void m231i() {
        this.f158a.beginTransactionNonExclusive();
    }

    /* JADX INFO: renamed from: o */
    public final j91 m232o(String str) {
        SQLiteStatement sQLiteStatementCompileStatement = this.f158a.compileStatement(str);
        sQLiteStatementCompileStatement.getClass();
        return new j91(sQLiteStatementCompileStatement);
    }

    /* JADX INFO: renamed from: p */
    public final void m233p() {
        this.f158a.endTransaction();
    }

    /* JADX INFO: renamed from: z */
    public final void m234z(String str) {
        this.f158a.execSQL(str);
    }
}
