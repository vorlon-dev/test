package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class eb3 extends m92 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f4218a;

    /* JADX INFO: renamed from: b */
    public final k92 f4219b;

    public eb3(k92 k92Var, int i) {
        this.f4218a = i;
        switch (i) {
            case 1:
                jd1.m6448t(k92Var, "result");
                this.f4219b = k92Var;
                break;
            default:
                jd1.m6448t(k92Var, "result");
                this.f4219b = k92Var;
                break;
        }
    }

    @Override // p000.m92
    /* JADX INFO: renamed from: a */
    public final k92 mo3351a(mb3 mb3Var) {
        switch (this.f4218a) {
            case 0:
                break;
        }
        return this.f4219b;
    }

    public final String toString() {
        int i = this.f4218a;
        k92 k92Var = this.f4219b;
        switch (i) {
            case 0:
                u11 u11Var = new u11(eb3.class.getSimpleName());
                u11Var.m10230b(k92Var, "result");
                return u11Var.toString();
            default:
                return "FixedResultPicker(" + k92Var + ")";
        }
    }
}
