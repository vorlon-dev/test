package p000;

import android.database.sqlite.SQLiteProgram;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public class i91 implements na4 {

    /* JADX INFO: renamed from: a */
    public final SQLiteProgram f7058a;

    public i91(SQLiteProgram sQLiteProgram) {
        sQLiteProgram.getClass();
        this.f7058a = sQLiteProgram;
    }

    @Override // p000.na4
    /* JADX INFO: renamed from: B */
    public final void mo3859B(int i, String str) {
        str.getClass();
        this.f7058a.bindString(i, str);
    }

    @Override // p000.na4
    /* JADX INFO: renamed from: G */
    public final void mo3860G(int i, long j) {
        this.f7058a.bindLong(i, j);
    }

    @Override // p000.na4
    /* JADX INFO: renamed from: H */
    public final void mo3861H(int i, byte[] bArr) {
        this.f7058a.bindBlob(i, bArr);
    }

    @Override // p000.na4
    /* JADX INFO: renamed from: N */
    public final void mo3862N(int i) {
        this.f7058a.bindNull(i);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f7058a.close();
    }

    @Override // p000.na4
    /* JADX INFO: renamed from: g */
    public final void mo3864g(int i, double d) {
        this.f7058a.bindDouble(i, d);
    }
}
