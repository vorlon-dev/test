package p000;

import android.app.PendingIntent;
import android.os.IBinder;

/* JADX INFO: renamed from: ug */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C2872ug {

    /* JADX INFO: renamed from: a */
    public final ek1 f16997a;

    /* JADX INFO: renamed from: b */
    public final PendingIntent f16998b;

    public C2872ug(ek1 ek1Var, PendingIntent pendingIntent) {
        if (ek1Var == null && pendingIntent == null) {
            C0522cg.m1953m("AuthTabSessionToken must have either a session id or a callback (or both).");
            throw null;
        }
        this.f16997a = ek1Var;
        this.f16998b = pendingIntent;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C2872ug) {
            C2872ug c2872ug = (C2872ug) obj;
            PendingIntent pendingIntent = c2872ug.f16998b;
            PendingIntent pendingIntent2 = this.f16998b;
            if ((pendingIntent2 == null) == (pendingIntent == null)) {
                if (pendingIntent2 != null) {
                    return pendingIntent2.equals(pendingIntent);
                }
                ek1 ek1Var = this.f16997a;
                if (ek1Var == null) {
                    C0522cg.m1953m("AuthTabSessionToken must have valid binder or pending session");
                    return false;
                }
                IBinder iBinder = ((dk1) ek1Var).f3753a;
                ek1 ek1Var2 = c2872ug.f16997a;
                if (ek1Var2 != null) {
                    return iBinder.equals(((dk1) ek1Var2).f3753a);
                }
                C0522cg.m1953m("AuthTabSessionToken must have valid binder or pending session");
                return false;
            }
        }
        return false;
    }

    public final int hashCode() {
        PendingIntent pendingIntent = this.f16998b;
        if (pendingIntent != null) {
            return pendingIntent.hashCode();
        }
        ek1 ek1Var = this.f16997a;
        if (ek1Var != null) {
            return ((dk1) ek1Var).f3753a.hashCode();
        }
        C0522cg.m1953m("AuthTabSessionToken must have valid binder or pending session");
        return 0;
    }
}
