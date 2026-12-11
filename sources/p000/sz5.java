package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class sz5 extends xj5 {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ int f15776e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ a16 f15777f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ sz5(a16 a16Var, gu5 gu5Var, int i) {
        super(gu5Var);
        this.f15776e = i;
        this.f15777f = a16Var;
    }

    @Override // p000.xj5
    /* JADX INFO: renamed from: a */
    public final void mo3971a() {
        int i = this.f15776e;
        a16 a16Var = this.f15777f;
        switch (i) {
            case 0:
                a16Var.mo1242N();
                if (a16Var.m107f0()) {
                    cs5 cs5Var = ((gu5) a16Var.f19021a).f6170f;
                    gu5.m4323m(cs5Var);
                    cs5Var.f3244C.m12035a("Inactivity, disconnecting from the service");
                    a16Var.m98W();
                    break;
                }
                break;
            default:
                cs5 cs5Var2 = ((gu5) a16Var.f19021a).f6170f;
                gu5.m4323m(cs5Var2);
                cs5Var2.f3251x.m12035a("Tasks have been queued for a long time");
                break;
        }
    }
}
