package p000;

import java.util.concurrent.atomic.AtomicReferenceArray;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class mw3 extends zv3 {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ AtomicReferenceArray f10848e;

    public mw3(long j, mw3 mw3Var, int i) {
        super(j, mw3Var, i);
        this.f10848e = new AtomicReferenceArray(lw3.f10234f);
    }

    @Override // p000.zv3
    /* JADX INFO: renamed from: g */
    public final int mo3469g() {
        return lw3.f10234f;
    }

    @Override // p000.zv3
    /* JADX INFO: renamed from: h */
    public final void mo3470h(int i, fa0 fa0Var) {
        this.f10848e.set(i, lw3.f10233e);
        m12089i();
    }

    public final String toString() {
        return "SemaphoreSegment[id=" + this.f20778c + ", hashCode=" + hashCode() + ']';
    }
}
