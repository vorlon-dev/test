package p000;

import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class c61 extends gk5 {
    @Override // p000.gk5
    /* JADX INFO: renamed from: I */
    public void mo1844I(x60 x60Var, m92 m92Var) {
        mo1845T().mo1844I(x60Var, m92Var);
    }

    /* JADX INFO: renamed from: T */
    public abstract gk5 mo1845T();

    @Override // p000.gk5
    /* JADX INFO: renamed from: h */
    public rl5 mo1846h(j92 j92Var) {
        return mo1845T().mo1846h(j92Var);
    }

    @Override // p000.gk5
    /* JADX INFO: renamed from: k */
    public final AbstractC3062yw mo1847k() {
        return mo1845T().mo1847k();
    }

    @Override // p000.gk5
    /* JADX INFO: renamed from: q */
    public final ScheduledExecutorService mo1848q() {
        return mo1845T().mo1848q();
    }

    @Override // p000.gk5
    /* JADX INFO: renamed from: r */
    public final dd0 mo1849r() {
        return mo1845T().mo1849r();
    }

    public final String toString() {
        u11 u11VarM9565A = rl5.m9565A(this);
        u11VarM9565A.m10230b(mo1845T(), "delegate");
        return u11VarM9565A.toString();
    }

    @Override // p000.gk5
    /* JADX INFO: renamed from: w */
    public final void mo1850w() {
        mo1845T().mo1850w();
    }
}
