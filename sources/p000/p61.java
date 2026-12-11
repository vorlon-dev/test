package p000;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class p61 extends r61 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ ka1 f13180a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AtomicReference f13181b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ AbstractC0510c6 f13182c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ InterfaceC0460b6 f13183d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ t61 f13184e;

    public p61(t61 t61Var, ka1 ka1Var, AtomicReference atomicReference, AbstractC0510c6 abstractC0510c6, InterfaceC0460b6 interfaceC0460b6) {
        this.f13184e = t61Var;
        this.f13180a = ka1Var;
        this.f13181b = atomicReference;
        this.f13182c = abstractC0510c6;
        this.f13183d = interfaceC0460b6;
    }

    @Override // p000.r61
    /* JADX INFO: renamed from: a */
    public final void mo7390a() {
        t61 t61Var = this.f13184e;
        this.f13181b.set(((AbstractC2691q6) this.f13180a.apply()).m9051c(t61Var.generateActivityResultKey(), t61Var, this.f13182c, this.f13183d));
    }
}
