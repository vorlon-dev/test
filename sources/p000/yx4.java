package p000;

import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class yx4 {

    /* JADX INFO: renamed from: e */
    public static final String f20109e = xc2.m11247j("WorkTimer");

    /* JADX INFO: renamed from: a */
    public final gr3 f20110a;

    /* JADX INFO: renamed from: b */
    public final HashMap f20111b = new HashMap();

    /* JADX INFO: renamed from: c */
    public final HashMap f20112c = new HashMap();

    /* JADX INFO: renamed from: d */
    public final Object f20113d = new Object();

    public yx4(gr3 gr3Var) {
        this.f20110a = gr3Var;
    }

    /* JADX INFO: renamed from: a */
    public final void m11805a(gx4 gx4Var) {
        synchronized (this.f20113d) {
            try {
                if (((xx4) this.f20111b.remove(gx4Var)) != null) {
                    xc2.m11246h().m11249c(f20109e, "Stopping timer for " + gx4Var);
                    this.f20112c.remove(gx4Var);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
