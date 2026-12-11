package p000;

import android.app.NotificationManager;
import android.database.Cursor;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class zz2 extends o52 implements n91 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ NotificationManager f20866a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zz2(NotificationManager notificationManager) {
        super(1);
        this.f20866a = notificationManager;
    }

    @Override // p000.n91
    public final Object invoke(Object obj) {
        bh0 bh0Var = (bh0) obj;
        bh0Var.getClass();
        Cursor cursor = bh0Var.f1537a;
        while (cursor.moveToNext()) {
            int i = cursor.getInt(cursor.getColumnIndex("android_notification_id"));
            if (i != -1) {
                this.f20866a.cancel(i);
            }
        }
        return Unit.INSTANCE;
    }
}
