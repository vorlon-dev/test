package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class kw0 extends iu2 {

    /* JADX INFO: renamed from: b */
    public boolean f9495b;

    /* JADX INFO: renamed from: c */
    public final j64 f9496c;

    /* JADX INFO: renamed from: d */
    public final k00 f9497d;

    /* JADX INFO: renamed from: e */
    public final nz1[] f9498e;

    public kw0(j64 j64Var, k00 k00Var, nz1[] nz1VarArr) {
        jd1.m6443o(!j64Var.m6332f(), "error must not be OK");
        this.f9496c = j64Var;
        this.f9497d = k00Var;
        this.f9498e = nz1VarArr;
    }

    @Override // p000.iu2, p000.j00
    /* JADX INFO: renamed from: d */
    public final void mo1516d(eg1 eg1Var) {
        eg1Var.m3382a(this.f9496c, "error");
        eg1Var.m3382a(this.f9497d, "progress");
    }

    @Override // p000.iu2, p000.j00
    /* JADX INFO: renamed from: m */
    public final void mo3251m(l00 l00Var) {
        jd1.m6401A(!this.f9495b, "already started");
        this.f9495b = true;
        nz1[] nz1VarArr = this.f9498e;
        int length = nz1VarArr.length;
        int i = 0;
        while (true) {
            j64 j64Var = this.f9496c;
            if (i >= length) {
                l00Var.mo1553h(j64Var, this.f9497d, new fl2());
                return;
            } else {
                nz1VarArr[i].mo7419G(j64Var);
                i++;
            }
        }
    }

    public kw0(j64 j64Var, nz1[] nz1VarArr) {
        this(j64Var, k00.f8817a, nz1VarArr);
    }
}
