package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class wy2 implements mn1 {

    /* JADX INFO: renamed from: a */
    public final g60 f18601a;

    public wy2(g60 g60Var, mp1 mp1Var) {
        g60Var.getClass();
        mp1Var.getClass();
        this.f18601a = g60Var;
    }

    /* JADX INFO: renamed from: a */
    public final StringBuilder m11138a() {
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        StringBuilder sb = new StringBuilder(n32.m7631g(jCurrentTimeMillis - 604800, "created_time > ", " AND dismissed = 0 AND opened = 0 AND is_summary = 0"));
        if (((e60) this.f18601a.m10556a()).getRestoreTTLFilter()) {
            sb.append(" AND expire_time > " + jCurrentTimeMillis);
        }
        return sb;
    }
}
