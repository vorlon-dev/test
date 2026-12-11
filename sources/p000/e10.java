package p000;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class e10 extends AbstractC2855u {

    /* JADX INFO: renamed from: a */
    public final r42 f4018a;

    public e10(r42 r42Var) {
        this.f4018a = r42Var;
    }

    @Override // p000.AbstractC2855u
    /* JADX INFO: renamed from: f */
    public void mo1452f(p50 p50Var, int i, Object obj) {
        ww3 descriptor = getDescriptor();
        r42 r42Var = this.f4018a;
        o50 o50Var = p50.Companion;
        mo340i(i, obj, p50Var.mo3035x(descriptor, i, r42Var, null));
    }

    /* JADX INFO: renamed from: i */
    public abstract void mo340i(int i, Object obj, Object obj2);

    @Override // p000.r42
    public void serialize(tr0 tr0Var, Object obj) {
        int iMo337d = mo337d(obj);
        ww3 descriptor = getDescriptor();
        descriptor.getClass();
        q50 q50VarMo10107c = ((y64) tr0Var).mo10107c(descriptor);
        Iterator itMo336c = mo336c(obj);
        for (int i = 0; i < iMo337d; i++) {
            ((y64) q50VarMo10107c).m11501y(getDescriptor(), i, this.f4018a, itMo336c.next());
        }
        q50VarMo10107c.mo9036b(descriptor);
    }
}
