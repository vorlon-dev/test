package p000;

import java.security.GeneralSecurityException;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class t36 {

    /* JADX INFO: renamed from: b */
    public static final t36 f15842b = new t36();

    /* JADX INFO: renamed from: a */
    public final ConcurrentHashMap f15843a = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a */
    public final void m9937a(oo5 oo5Var, Class cls) throws GeneralSecurityException {
        oo5 oo5Var2 = (oo5) this.f15843a.putIfAbsent(cls, oo5Var);
        if (oo5Var2 == null || oo5Var2.equals(oo5Var)) {
            return;
        }
        nl5.m7797e("Different key creator for parameters class already inserted");
    }
}
