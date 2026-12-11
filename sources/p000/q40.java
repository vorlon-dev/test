package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class q40 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f13833a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ d50 f13834b;

    public /* synthetic */ q40(d50 d50Var, int i) {
        this.f13833a = i;
        this.f13834b = d50Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f13833a;
        d50 d50Var = this.f13834b;
        switch (i) {
            case 0:
                d50Var.invalidateMenu();
                return;
            default:
                try {
                    super/*android.app.Activity*/.onBackPressed();
                    return;
                } catch (IllegalStateException e) {
                    if (!nz1.m7903b(e.getMessage(), "Can not perform this action after onSaveInstanceState")) {
                        throw e;
                    }
                    return;
                } catch (NullPointerException e2) {
                    if (!nz1.m7903b(e2.getMessage(), "Attempt to invoke virtual method 'android.os.Handler android.app.FragmentHostCallback.getHandler()' on a null object reference")) {
                        throw e2;
                    }
                    return;
                }
        }
    }
}
