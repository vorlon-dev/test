package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class lw0 implements n00 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f10212a = 0;

    /* JADX INFO: renamed from: b */
    public final Object f10213b;

    /* JADX INFO: renamed from: c */
    public final Object f10214c;

    public lw0(j64 j64Var, k00 k00Var) {
        jd1.m6443o(!j64Var.m6332f(), "error must not be OK");
        this.f10213b = j64Var;
        this.f10214c = k00Var;
    }

    @Override // p000.n00
    /* JADX INFO: renamed from: a */
    public final j00 mo1994a(sl2 sl2Var, fl2 fl2Var, C0447av c0447av, nz1[] nz1VarArr) {
        int i = this.f10212a;
        Object obj = this.f10214c;
        Object obj2 = this.f10213b;
        switch (i) {
            case 0:
                return new kw0((j64) obj2, (k00) obj, nz1VarArr);
            default:
                C0447av c0447av2 = C0447av.f1111j;
                jd1.m6448t(c0447av, "callOptions cannot be null");
                nz1 nz1VarMo1603a = ((m00) obj2).mo1603a(new C1338e(c0447av, 0, false), fl2Var);
                jd1.m6401A(nz1VarArr[nz1VarArr.length - 1] == kf1.f9172o, "lb tracer already assigned");
                nz1VarArr[nz1VarArr.length - 1] = nz1VarMo1603a;
                return ((ng2) obj).mo1994a(sl2Var, fl2Var, c0447av, nz1VarArr);
        }
    }

    @Override // p000.ry1
    /* JADX INFO: renamed from: c */
    public final vy1 mo1996c() {
        switch (this.f10212a) {
            case 0:
                throw new UnsupportedOperationException("Not a real transport");
            default:
                return ((ng2) this.f10214c).mo1996c();
        }
    }

    public lw0(m00 m00Var, ng2 ng2Var) {
        this.f10213b = m00Var;
        this.f10214c = ng2Var;
    }
}
