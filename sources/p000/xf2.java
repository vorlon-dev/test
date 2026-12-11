package p000;

import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class xf2 extends gk5 {

    /* JADX INFO: renamed from: o */
    public by3 f18927o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ eg2 f18928p;

    public xf2(eg2 eg2Var) {
        this.f18928p = eg2Var;
    }

    @Override // p000.gk5
    /* JADX INFO: renamed from: I */
    public final void mo1844I(x60 x60Var, m92 m92Var) {
        dd0 dd0Var = this.f18928p.f4359m;
        dd0Var.m3049f();
        jd1.m6448t(x60Var, "newState");
        jd1.m6448t(m92Var, "newPicker");
        dd0Var.execute(new uk0(this, m92Var, x60Var, 3));
    }

    @Override // p000.gk5
    /* JADX INFO: renamed from: h */
    public final rl5 mo1846h(j92 j92Var) {
        eg2 eg2Var = this.f18928p;
        eg2Var.f4359m.m3049f();
        jd1.m6401A(!eg2Var.f4326I, "Channel is being terminated");
        return new dg2(eg2Var, j92Var);
    }

    @Override // p000.gk5
    /* JADX INFO: renamed from: k */
    public final AbstractC3062yw mo1847k() {
        return this.f18928p.f4332O;
    }

    @Override // p000.gk5
    /* JADX INFO: renamed from: q */
    public final ScheduledExecutorService mo1848q() {
        return this.f18928p.f4353g;
    }

    @Override // p000.gk5
    /* JADX INFO: renamed from: r */
    public final dd0 mo1849r() {
        return this.f18928p.f4359m;
    }

    @Override // p000.gk5
    /* JADX INFO: renamed from: w */
    public final void mo1850w() {
        dd0 dd0Var = this.f18928p.f4359m;
        dd0Var.m3049f();
        dd0Var.execute(new RunnableC0022af(this, 13));
    }
}
