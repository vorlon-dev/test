package p000;

import java.io.Serializable;
import java.util.Queue;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class rt0 implements yc2, Serializable {

    /* JADX INFO: renamed from: a */
    public q94 f14996a;

    /* JADX INFO: renamed from: b */
    public Queue f14997b;

    @Override // p000.yc2
    /* JADX INFO: renamed from: a */
    public final boolean mo4272a() {
        return true;
    }

    @Override // p000.yc2
    /* JADX INFO: renamed from: b */
    public final boolean mo4273b() {
        return true;
    }

    @Override // p000.yc2
    /* JADX INFO: renamed from: c */
    public final boolean mo4274c() {
        return true;
    }

    @Override // p000.yc2
    /* JADX INFO: renamed from: d */
    public final boolean mo4275d() {
        return true;
    }

    @Override // p000.yc2
    /* JADX INFO: renamed from: e */
    public final void mo4276e(String str, Throwable th) {
        m9652j(1);
    }

    @Override // p000.yc2
    /* JADX INFO: renamed from: f */
    public final boolean mo4277f() {
        return true;
    }

    @Override // p000.yc2
    /* JADX INFO: renamed from: g */
    public final void mo4278g(String str) {
        m9652j(2);
    }

    @Override // p000.yc2
    /* JADX INFO: renamed from: h */
    public final void mo4279h(String str) {
        m9652j(5);
    }

    /* JADX INFO: renamed from: j */
    public final void m9652j(int i) {
        r94 r94Var = new r94();
        System.currentTimeMillis();
        r94Var.f14662a = i;
        r94Var.f14663b = this.f14996a;
        Thread.currentThread().getName();
        this.f14997b.add(r94Var);
    }
}
