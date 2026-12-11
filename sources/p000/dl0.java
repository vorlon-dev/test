package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class dl0 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f3774a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f3775b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ gl0 f3776c;

    public /* synthetic */ dl0(gl0 gl0Var, int i, int i2) {
        this.f3774a = i2;
        this.f3776c = gl0Var;
        this.f3775b = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f3774a;
        int i2 = this.f3775b;
        gl0 gl0Var = this.f3776c;
        switch (i) {
            case 0:
                gl0Var.f5992c.mo3245g(i2);
                break;
            case 1:
                gl0Var.f5992c.mo3246h(i2);
                break;
            default:
                gl0Var.f5992c.mo3241a(i2);
                break;
        }
    }
}
