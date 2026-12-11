package p000;

import kotlinx.serialization.builtins.BuiltinSerializersKt;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class do0 extends rf3 {

    /* JADX INFO: renamed from: c */
    public static final do0 f3824c = new do0(BuiltinSerializersKt.serializer(go0.f6043a));

    @Override // p000.AbstractC2855u
    /* JADX INFO: renamed from: d */
    public final int mo337d(Object obj) {
        double[] dArr = (double[]) obj;
        dArr.getClass();
        return dArr.length;
    }

    @Override // p000.e10, p000.AbstractC2855u
    /* JADX INFO: renamed from: f */
    public final void mo1452f(p50 p50Var, int i, Object obj) {
        co0 co0Var = (co0) obj;
        co0Var.getClass();
        double dMo3013D = p50Var.mo3013D(this.f14730b, i);
        co0Var.mo1314b(co0Var.mo1315d() + 1);
        double[] dArr = co0Var.f2371a;
        int i2 = co0Var.f2372b;
        co0Var.f2372b = i2 + 1;
        dArr[i2] = dMo3013D;
    }

    @Override // p000.AbstractC2855u
    /* JADX INFO: renamed from: g */
    public final Object mo338g(Object obj) {
        double[] dArr = (double[]) obj;
        dArr.getClass();
        co0 co0Var = new co0();
        co0Var.f2371a = dArr;
        co0Var.f2372b = dArr.length;
        co0Var.mo1314b(10);
        return co0Var;
    }

    @Override // p000.rf3
    /* JADX INFO: renamed from: j */
    public final Object mo1805j() {
        return new double[0];
    }

    @Override // p000.rf3
    /* JADX INFO: renamed from: k */
    public final void mo1806k(q50 q50Var, Object obj, int i) {
        double[] dArr = (double[]) obj;
        q50Var.getClass();
        dArr.getClass();
        for (int i2 = 0; i2 < i; i2++) {
            ((y64) q50Var).m11496t(this.f14730b, i2, dArr[i2]);
        }
    }
}
