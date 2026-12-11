package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class sf2 extends m92 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f15410a = 1;

    /* JADX INFO: renamed from: b */
    public final Object f15411b;

    public sf2(Throwable th) {
        j64 j64VarM6333g = j64.f8226n.m6334h("Panic! This is a bug!").m6333g(th);
        k92 k92Var = k92.f9029e;
        jd1.m6443o(!j64VarM6333g.m6332f(), "drop status shouldn't be OK");
        this.f15411b = new k92(null, null, j64VarM6333g, true);
    }

    @Override // p000.m92
    /* JADX INFO: renamed from: a */
    public final k92 mo3351a(mb3 mb3Var) {
        int i = this.f15410a;
        Object obj = this.f15411b;
        switch (i) {
            case 0:
                return (k92) obj;
            default:
                return k92.m6702a((j64) obj);
        }
    }

    public String toString() {
        switch (this.f15410a) {
            case 0:
                u11 u11Var = new u11(sf2.class.getSimpleName());
                u11Var.m10230b((k92) this.f15411b, "panicPickResult");
                return u11Var.toString();
            default:
                return super.toString();
        }
    }

    public sf2(j64 j64Var) {
        this.f15411b = j64Var;
    }
}
