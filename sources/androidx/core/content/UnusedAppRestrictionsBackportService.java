package androidx.core.content;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import p000.vp1;
import p000.wo4;
import p000.xo4;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class UnusedAppRestrictionsBackportService extends Service {
    public static final String ACTION_UNUSED_APP_RESTRICTIONS_BACKPORT_CONNECTION = "android.support.unusedapprestrictions.action.CustomUnusedAppRestrictionsBackportService";
    private vp1 mBinder = new xo4(this);

    public abstract void isPermissionRevocationEnabled(wo4 wo4Var);

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return this.mBinder;
    }
}
