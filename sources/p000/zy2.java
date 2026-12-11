package p000;

import android.database.Cursor;
import java.io.IOException;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class zy2 extends o52 implements n91 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f20843a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f20844b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ yy2 f20845c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zy2(int i, int i2, yy2 yy2Var) {
        super(1);
        this.f20843a = i;
        this.f20844b = i2;
        this.f20845c = yy2Var;
    }

    @Override // p000.n91
    public final Object invoke(Object obj) throws IOException {
        bh0 bh0Var = (bh0) obj;
        bh0Var.getClass();
        Cursor cursor = bh0Var.f1537a;
        int count = (cursor.getCount() - this.f20843a) + this.f20844b;
        if (count >= 1) {
            while (cursor.moveToNext()) {
                yy2.m11807a(this.f20845c, cursor.getInt(cursor.getColumnIndex("android_notification_id")), true);
                count--;
                if (count <= 0) {
                    break;
                }
            }
        }
        return Unit.INSTANCE;
    }
}
