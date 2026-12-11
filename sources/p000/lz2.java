package p000;

import android.database.Cursor;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class lz2 extends o52 implements n91 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ bm3 f10276a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lz2(bm3 bm3Var) {
        super(1);
        this.f10276a = bm3Var;
    }

    @Override // p000.n91
    public final Object invoke(Object obj) {
        bh0 bh0Var = (bh0) obj;
        bh0Var.getClass();
        Cursor cursor = bh0Var.f1537a;
        if (cursor.moveToFirst()) {
            this.f10276a.f1638a = Integer.valueOf(cursor.getInt(cursor.getColumnIndex("android_notification_id")));
        }
        return Unit.INSTANCE;
    }
}
