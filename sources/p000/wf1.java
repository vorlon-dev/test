package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class wf1 {
    public static final tf1 Companion = new tf1();

    /* JADX INFO: renamed from: a */
    public final C1492gq f18284a;

    /* JADX INFO: renamed from: b */
    public final vf1 f18285b;

    /* JADX INFO: renamed from: c */
    public final c51 f18286c;

    public wf1(C1492gq c1492gq, vf1 vf1Var, c51 c51Var) {
        int i = c1492gq.f6068b;
        this.f18284a = c1492gq;
        this.f18285b = vf1Var;
        this.f18286c = c51Var;
        Companion.getClass();
        int i2 = c1492gq.f6069c;
        int i3 = c1492gq.f6067a;
        if (i2 - i3 == 0 && c1492gq.f6070d - i == 0) {
            C0522cg.m1952l("Bounds must be non zero");
            throw null;
        }
        if (i3 == 0 || i == 0) {
            return;
        }
        C0522cg.m1952l("Bounding rectangle must start at the top or left window edge for folding features");
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (wf1.class.equals(obj != null ? obj.getClass() : null)) {
            obj.getClass();
            wf1 wf1Var = (wf1) obj;
            return this.f18284a.equals(wf1Var.f18284a) && this.f18285b == wf1Var.f18285b && this.f18286c == wf1Var.f18286c;
        }
        return false;
    }

    public final int hashCode() {
        return this.f18286c.hashCode() + ((this.f18285b.hashCode() + (this.f18284a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return wf1.class.getSimpleName() + " { " + this.f18284a + ", type=" + this.f18285b + ", state=" + this.f18286c + " }";
    }
}
