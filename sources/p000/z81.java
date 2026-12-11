package p000;

import android.database.sqlite.SQLiteCursor;
import android.database.sqlite.SQLiteCursorDriver;
import android.database.sqlite.SQLiteQuery;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class z81 extends o52 implements ea1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ oa4 f20380a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z81(oa4 oa4Var) {
        super(4);
        this.f20380a = oa4Var;
    }

    @Override // p000.ea1
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        SQLiteQuery sQLiteQuery = (SQLiteQuery) obj4;
        sQLiteQuery.getClass();
        this.f20380a.mo3865i(new i91(sQLiteQuery));
        return new SQLiteCursor((SQLiteCursorDriver) obj2, (String) obj3, sQLiteQuery);
    }
}
