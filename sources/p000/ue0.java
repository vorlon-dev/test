package p000;

import android.app.PendingIntent;
import android.os.IBinder;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class ue0 {

    /* JADX INFO: renamed from: a */
    public final pk1 f16931a;

    /* JADX INFO: renamed from: b */
    public final PendingIntent f16932b;

    public ue0(pk1 pk1Var, PendingIntent pendingIntent) {
        if (pk1Var == null && pendingIntent == null) {
            C0522cg.m1953m("CustomTabsSessionToken must have either a session id or a callback (or both).");
            throw null;
        }
        this.f16931a = pk1Var;
        this.f16932b = pendingIntent;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ue0) {
            ue0 ue0Var = (ue0) obj;
            PendingIntent pendingIntent = ue0Var.f16932b;
            PendingIntent pendingIntent2 = this.f16932b;
            if ((pendingIntent2 == null) == (pendingIntent == null)) {
                if (pendingIntent2 != null) {
                    return pendingIntent2.equals(pendingIntent);
                }
                pk1 pk1Var = this.f16931a;
                if (pk1Var == null) {
                    C0522cg.m1953m("CustomTabSessionToken must have valid binder or pending session");
                    return false;
                }
                IBinder iBinderAsBinder = pk1Var.asBinder();
                pk1 pk1Var2 = ue0Var.f16931a;
                if (pk1Var2 != null) {
                    return iBinderAsBinder.equals(pk1Var2.asBinder());
                }
                C0522cg.m1953m("CustomTabSessionToken must have valid binder or pending session");
                return false;
            }
        }
        return false;
    }

    public final int hashCode() {
        PendingIntent pendingIntent = this.f16932b;
        if (pendingIntent != null) {
            return pendingIntent.hashCode();
        }
        pk1 pk1Var = this.f16931a;
        if (pk1Var != null) {
            return pk1Var.asBinder().hashCode();
        }
        C0522cg.m1953m("CustomTabSessionToken must have valid binder or pending session");
        return 0;
    }
}
