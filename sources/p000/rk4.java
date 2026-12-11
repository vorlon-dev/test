package p000;

import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class rk4 {

    /* JADX INFO: renamed from: a */
    public static final C1443fj f14850a;

    /* JADX INFO: renamed from: b */
    public static final ThreadLocal f14851b;

    /* JADX INFO: renamed from: c */
    public static final ArrayList f14852c;

    static {
        C1443fj c1443fj = new C1443fj();
        c1443fj.f15508L = false;
        c1443fj.m9853H(new iw0(2));
        c1443fj.m9853H(new C2132iw());
        c1443fj.m9853H(new iw0(1));
        f14850a = c1443fj;
        f14851b = new ThreadLocal();
        f14852c = new ArrayList();
    }

    /* JADX INFO: renamed from: a */
    public static C1478ge m9563a() {
        C1478ge c1478ge;
        ThreadLocal threadLocal = f14851b;
        WeakReference weakReference = (WeakReference) threadLocal.get();
        if (weakReference != null && (c1478ge = (C1478ge) weakReference.get()) != null) {
            return c1478ge;
        }
        C1478ge c1478ge2 = new C1478ge(0);
        threadLocal.set(new WeakReference(c1478ge2));
        return c1478ge2;
    }
}
