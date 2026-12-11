package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class l61 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f9690a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ t61 f9691b;

    public /* synthetic */ l61(t61 t61Var, int i) {
        this.f9690a = i;
        this.f9691b = t61Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f9690a;
        t61 t61Var = this.f9691b;
        switch (i) {
            case 0:
                t61Var.startPostponedEnterTransition();
                break;
            default:
                t61Var.callStartTransitionListener(false);
                break;
        }
    }
}
