package p000;

import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class o63 {
    /* JADX INFO: renamed from: a */
    public static final boolean m7966a(z53 z53Var, z53.C3077c c3077c, List list, a42 a42Var, boolean z, vt0 vt0Var) throws Exception {
        boolean z2;
        c3077c.getClass();
        list.getClass();
        String externalId = c3077c.f20340a.getExternalId();
        if (!z || externalId == null) {
            return false;
        }
        synchronized (a42Var.f72b) {
            a42Var.m158a();
            z2 = a42Var.f72b.remove(externalId) != null;
            if (z2) {
                ((jf3) a42Var.f71a).m6472c("OneSignal", "PREFS_OS_JWT_TOKENS", new JSONObject(jh2.m6514T(a42Var.f72b)).toString());
            }
            Unit unit = Unit.INSTANCE;
        }
        if (z2) {
            b43 b43Var = b43.f1297a;
            y32 y32Var = new y32(a42Var, externalId, null);
            b43Var.getClass();
            b43.m1325b(y32Var);
        }
        String strM7633i = n32.m7633i("Operation execution failed with 401 Unauthorized, JWT invalidated for user: ", externalId, ". Operations re-queued.");
        qd2 qd2Var = qd2.f14085a;
        qd2.m9188c(gc2.INFO, strM7633i, null);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((z53.C3077c) it.next()).m11894a(i15.m4790v(vt0Var, false));
        }
        synchronized (z53Var.f20335x) {
            try {
                for (z53.C3077c c3077c2 : h10.m4376R0(list)) {
                    z53Var.f20335x.add(0, new z53.C3077c(c3077c2.f20340a, null, c3077c2.f20341b, c3077c2.f20342c));
                }
                Unit unit2 = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
        return true;
    }
}
