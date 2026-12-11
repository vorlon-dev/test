package p000;

import java.util.Collections;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class dv0 {

    /* JADX INFO: renamed from: a */
    public static volatile dv0 f3921a;

    /* JADX INFO: renamed from: b */
    public static final dv0 f3922b;

    static {
        dv0 dv0Var = new dv0();
        Map map = Collections.EMPTY_MAP;
        f3922b = dv0Var;
    }

    /* JADX INFO: renamed from: a */
    public static dv0 m3197a() {
        dv0 dv0Var;
        nh3 nh3Var = nh3.f11159c;
        dv0 dv0Var2 = f3921a;
        if (dv0Var2 != null) {
            return dv0Var2;
        }
        synchronized (dv0.class) {
            try {
                dv0Var = f3921a;
                if (dv0Var == null) {
                    Class cls = cv0.f3268a;
                    dv0 dv0Var3 = null;
                    if (cls != null) {
                        try {
                            dv0Var3 = (dv0) cls.getDeclaredMethod("getEmptyRegistry", null).invoke(null, null);
                        } catch (Exception unused) {
                        }
                    }
                    dv0Var = dv0Var3 != null ? dv0Var3 : f3922b;
                    f3921a = dv0Var;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return dv0Var;
    }
}
