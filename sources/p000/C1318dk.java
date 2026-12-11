package p000;

/* JADX INFO: renamed from: dk */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C1318dk extends tc0 {

    /* JADX INFO: renamed from: a */
    public final long f3745a;

    /* JADX INFO: renamed from: b */
    public final String f3746b;

    /* JADX INFO: renamed from: c */
    public final nc0 f3747c;

    /* JADX INFO: renamed from: d */
    public final oc0 f3748d;

    /* JADX INFO: renamed from: e */
    public final pc0 f3749e;

    /* JADX INFO: renamed from: f */
    public final sc0 f3750f;

    public C1318dk(long j, String str, nc0 nc0Var, oc0 oc0Var, pc0 pc0Var, sc0 sc0Var) {
        this.f3745a = j;
        this.f3746b = str;
        this.f3747c = nc0Var;
        this.f3748d = oc0Var;
        this.f3749e = pc0Var;
        this.f3750f = sc0Var;
    }

    /* JADX INFO: renamed from: a */
    public final C0526ck m3126a() {
        C0526ck c0526ck = new C0526ck();
        c0526ck.f2312a = this.f3745a;
        c0526ck.f2313b = this.f3746b;
        c0526ck.f2314c = this.f3747c;
        c0526ck.f2315d = this.f3748d;
        c0526ck.f2316e = this.f3749e;
        c0526ck.f2317f = this.f3750f;
        c0526ck.f2318g = (byte) 1;
        return c0526ck;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof tc0) {
            C1318dk c1318dk = (C1318dk) ((tc0) obj);
            if (this.f3745a == c1318dk.f3745a && this.f3746b.equals(c1318dk.f3746b) && this.f3747c.equals(c1318dk.f3747c) && this.f3748d.equals(c1318dk.f3748d)) {
                pc0 pc0Var = c1318dk.f3749e;
                pc0 pc0Var2 = this.f3749e;
                if (pc0Var2 != null ? pc0Var2.equals(pc0Var) : pc0Var == null) {
                    sc0 sc0Var = c1318dk.f3750f;
                    sc0 sc0Var2 = this.f3750f;
                    if (sc0Var2 != null ? sc0Var2.equals(sc0Var) : sc0Var == null) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        long j = this.f3745a;
        int iHashCode = (((((((((int) ((j >>> 32) ^ j)) ^ 1000003) * 1000003) ^ this.f3746b.hashCode()) * 1000003) ^ this.f3747c.hashCode()) * 1000003) ^ this.f3748d.hashCode()) * 1000003;
        pc0 pc0Var = this.f3749e;
        int iHashCode2 = (iHashCode ^ (pc0Var == null ? 0 : pc0Var.hashCode())) * 1000003;
        sc0 sc0Var = this.f3750f;
        return iHashCode2 ^ (sc0Var != null ? sc0Var.hashCode() : 0);
    }

    public final String toString() {
        return "Event{timestamp=" + this.f3745a + ", type=" + this.f3746b + ", app=" + this.f3747c + ", device=" + this.f3748d + ", log=" + this.f3749e + ", rollouts=" + this.f3750f + "}";
    }
}
