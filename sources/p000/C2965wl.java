package p000;

import java.util.HashMap;

/* JADX INFO: renamed from: wl */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C2965wl {

    /* JADX INFO: renamed from: a */
    public final dl4 f18433a;

    /* JADX INFO: renamed from: b */
    public final HashMap f18434b;

    public C2965wl(dl4 dl4Var, HashMap map) {
        this.f18433a = dl4Var;
        this.f18434b = map;
    }

    /* JADX INFO: renamed from: a */
    public final long m11048a(wf3 wf3Var, long j, int i) {
        long jM3129a = j - this.f18433a.m3129a();
        C3007xl c3007xl = (C3007xl) this.f18434b.get(wf3Var);
        long j2 = c3007xl.f19043a;
        int i2 = i - 1;
        return Math.min(Math.max((long) (Math.pow(3.0d, i2) * j2 * Math.max(1.0d, Math.log(10000.0d) / Math.log((j2 > 1 ? j2 : 2L) * ((long) i2)))), jM3129a), c3007xl.f19044b);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C2965wl)) {
            return false;
        }
        C2965wl c2965wl = (C2965wl) obj;
        return this.f18433a.equals(c2965wl.f18433a) && this.f18434b.equals(c2965wl.f18434b);
    }

    public final int hashCode() {
        return this.f18434b.hashCode() ^ ((this.f18433a.hashCode() ^ 1000003) * 1000003);
    }

    public final String toString() {
        return "SchedulerConfig{clock=" + this.f18433a + ", values=" + this.f18434b + "}";
    }
}
