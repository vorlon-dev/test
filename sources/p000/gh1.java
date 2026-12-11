package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class gh1 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f5915a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ l91 f5916b;

    public /* synthetic */ gh1(l91 l91Var, int i) {
        this.f5915a = i;
        this.f5916b = l91Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f5915a;
        l91 l91Var = this.f5916b;
        switch (i) {
            case 0:
                l91Var.invoke();
                break;
            default:
                ju4.C2384a c2384a = ju4.Companion;
                l91Var.invoke();
                break;
        }
    }
}
