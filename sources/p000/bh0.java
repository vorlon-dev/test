package p000;

import android.database.Cursor;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class bh0 {

    /* JADX INFO: renamed from: a */
    public final Cursor f1537a;

    public bh0(Cursor cursor) {
        cursor.getClass();
        this.f1537a = cursor;
    }

    /* JADX INFO: renamed from: a */
    public final String m1464a(String str) {
        Cursor cursor = this.f1537a;
        int columnIndex = cursor.getColumnIndex(str);
        if (cursor.isNull(columnIndex)) {
            return null;
        }
        return cursor.getString(columnIndex);
    }

    /* JADX INFO: renamed from: b */
    public final String m1465b(String str) {
        Cursor cursor = this.f1537a;
        String string = cursor.getString(cursor.getColumnIndex(str));
        string.getClass();
        return string;
    }
}
