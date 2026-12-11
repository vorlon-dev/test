package p000;

import android.database.sqlite.SQLiteStatement;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class j91 extends i91 implements na4 {

    /* JADX INFO: renamed from: b */
    public final SQLiteStatement f8279b;

    public j91(SQLiteStatement sQLiteStatement) {
        super(sQLiteStatement);
        this.f8279b = sQLiteStatement;
    }

    /* JADX INFO: renamed from: b */
    public final int m6365b() {
        return this.f8279b.executeUpdateDelete();
    }
}
