package p000;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class rf3 extends e10 {

    /* JADX INFO: renamed from: b */
    public final qf3 f14730b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rf3(r42 r42Var) {
        super(r42Var);
        r42Var.getClass();
        this.f14730b = new qf3(r42Var.getDescriptor());
    }

    @Override // p000.AbstractC2855u
    /* JADX INFO: renamed from: a */
    public final Object mo334a() {
        return (pf3) mo338g(mo1805j());
    }

    @Override // p000.AbstractC2855u
    /* JADX INFO: renamed from: b */
    public final int mo335b(Object obj) {
        pf3 pf3Var = (pf3) obj;
        pf3Var.getClass();
        return pf3Var.mo1315d();
    }

    @Override // p000.AbstractC2855u
    /* JADX INFO: renamed from: c */
    public final Iterator mo336c(Object obj) {
        throw new IllegalStateException("This method lead to boxing and must not be used, use writeContents instead");
    }

    @Override // p000.AbstractC2855u, p000.r42
    public final Object deserialize(nh0 nh0Var) {
        return m10215e(nh0Var);
    }

    @Override // p000.r42
    public final ww3 getDescriptor() {
        return this.f14730b;
    }

    @Override // p000.AbstractC2855u
    /* JADX INFO: renamed from: h */
    public final Object mo339h(Object obj) {
        pf3 pf3Var = (pf3) obj;
        pf3Var.getClass();
        return pf3Var.mo1313a();
    }

    @Override // p000.e10
    /* JADX INFO: renamed from: i */
    public final void mo340i(int i, Object obj, Object obj2) {
        ((pf3) obj).getClass();
        throw new IllegalStateException("This method lead to boxing and must not be used, use Builder.append instead");
    }

    /* JADX INFO: renamed from: j */
    public abstract Object mo1805j();

    /* JADX INFO: renamed from: k */
    public abstract void mo1806k(q50 q50Var, Object obj, int i);

    @Override // p000.e10, p000.r42
    public final void serialize(tr0 tr0Var, Object obj) {
        int iMo337d = mo337d(obj);
        qf3 qf3Var = this.f14730b;
        qf3Var.getClass();
        q50 q50VarMo10107c = ((y64) tr0Var).mo10107c(qf3Var);
        mo1806k(q50VarMo10107c, obj, iMo337d);
        q50VarMo10107c.mo9036b(qf3Var);
    }
}
