package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class n15 extends k25 {

    /* JADX INFO: renamed from: v */
    public final /* synthetic */ int f10924v;

    /* JADX INFO: renamed from: w */
    public final /* synthetic */ Object f10925w;

    public /* synthetic */ n15(Object obj, int i) {
        this.f10924v = i;
        this.f10925w = obj;
    }

    @Override // p000.k25
    /* JADX INFO: renamed from: b */
    public final void mo2141b() {
        switch (this.f10924v) {
            case 0:
                p15 p15Var = ((o15) this.f10925w).f11539a;
                p15Var.f13072b.m6233b("unlinkToDeath", new Object[0]);
                p15Var.f13084n.asBinder().unlinkToDeath(p15Var.f13081k, 0);
                p15Var.f13084n = null;
                p15Var.f13077g = false;
                return;
            default:
                synchronized (((p15) this.f10925w).f13076f) {
                    try {
                        if (((p15) this.f10925w).f13082l.get() > 0 && ((p15) this.f10925w).f13082l.decrementAndGet() > 0) {
                            ((p15) this.f10925w).f13072b.m6233b("Leaving the connection open for other ongoing calls.", new Object[0]);
                            return;
                        }
                        p15 p15Var2 = (p15) this.f10925w;
                        if (p15Var2.f13084n != null) {
                            p15Var2.f13072b.m6233b("Unbind from service.", new Object[0]);
                            p15 p15Var3 = (p15) this.f10925w;
                            p15Var3.f13071a.unbindService(p15Var3.f13083m);
                            p15 p15Var4 = (p15) this.f10925w;
                            p15Var4.f13077g = false;
                            p15Var4.f13084n = null;
                            p15Var4.f13083m = null;
                        }
                        ((p15) this.f10925w).m8721e();
                        return;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
        }
    }
}
