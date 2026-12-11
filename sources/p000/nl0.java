package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class nl0 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f11254a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ pl0 f11255b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Runnable f11256c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ r55 f11257d;

    public /* synthetic */ nl0(pl0 pl0Var, Runnable runnable, r55 r55Var, int i) {
        this.f11254a = i;
        this.f11255b = pl0Var;
        this.f11256c = runnable;
        this.f11257d = r55Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f11254a;
        final r55 r55Var = this.f11257d;
        final Runnable runnable = this.f11256c;
        pl0 pl0Var = this.f11255b;
        switch (i) {
            case 0:
                final int i2 = 0;
                pl0Var.f13519a.execute(new Runnable() { // from class: ll0
                    @Override // java.lang.Runnable
                    public final void run() throws Exception {
                        int i3 = i2;
                        r55 r55Var2 = r55Var;
                        Runnable runnable2 = runnable;
                        switch (i3) {
                            case 0:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e) {
                                    ((rl0) r55Var2.f14600b).mo4407k(e);
                                    throw e;
                                }
                            case 1:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e2) {
                                    ((rl0) r55Var2.f14600b).mo4407k(e2);
                                    return;
                                }
                            default:
                                rl0 rl0Var = (rl0) r55Var2.f14600b;
                                try {
                                    runnable2.run();
                                    rl0Var.m4406j(null);
                                    return;
                                } catch (Exception e3) {
                                    rl0Var.mo4407k(e3);
                                    return;
                                }
                        }
                    }
                });
                break;
            case 1:
                final int i3 = 2;
                pl0Var.f13519a.execute(new Runnable() { // from class: ll0
                    @Override // java.lang.Runnable
                    public final void run() throws Exception {
                        int i4 = i3;
                        r55 r55Var2 = r55Var;
                        Runnable runnable2 = runnable;
                        switch (i4) {
                            case 0:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e) {
                                    ((rl0) r55Var2.f14600b).mo4407k(e);
                                    throw e;
                                }
                            case 1:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e2) {
                                    ((rl0) r55Var2.f14600b).mo4407k(e2);
                                    return;
                                }
                            default:
                                rl0 rl0Var = (rl0) r55Var2.f14600b;
                                try {
                                    runnable2.run();
                                    rl0Var.m4406j(null);
                                    return;
                                } catch (Exception e3) {
                                    rl0Var.mo4407k(e3);
                                    return;
                                }
                        }
                    }
                });
                break;
            default:
                final int i4 = 1;
                pl0Var.f13519a.execute(new Runnable() { // from class: ll0
                    @Override // java.lang.Runnable
                    public final void run() throws Exception {
                        int i5 = i4;
                        r55 r55Var2 = r55Var;
                        Runnable runnable2 = runnable;
                        switch (i5) {
                            case 0:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e) {
                                    ((rl0) r55Var2.f14600b).mo4407k(e);
                                    throw e;
                                }
                            case 1:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e2) {
                                    ((rl0) r55Var2.f14600b).mo4407k(e2);
                                    return;
                                }
                            default:
                                rl0 rl0Var = (rl0) r55Var2.f14600b;
                                try {
                                    runnable2.run();
                                    rl0Var.m4406j(null);
                                    return;
                                } catch (Exception e3) {
                                    rl0Var.mo4407k(e3);
                                    return;
                                }
                        }
                    }
                });
                break;
        }
    }
}
