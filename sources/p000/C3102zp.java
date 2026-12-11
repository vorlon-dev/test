package p000;

import kotlinx.serialization.builtins.BuiltinSerializersKt;

/* JADX INFO: renamed from: zp */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class C3102zp extends rf3 {

    /* JADX INFO: renamed from: c */
    public static final C3102zp f20669c = new C3102zp(BuiltinSerializersKt.serializer(C0440aq.f1053a));

    @Override // p000.AbstractC2855u
    /* JADX INFO: renamed from: d */
    public final int mo337d(Object obj) {
        boolean[] zArr = (boolean[]) obj;
        zArr.getClass();
        return zArr.length;
    }

    @Override // p000.e10, p000.AbstractC2855u
    /* JADX INFO: renamed from: f */
    public final void mo1452f(p50 p50Var, int i, Object obj) {
        C3055yp c3055yp = (C3055yp) obj;
        c3055yp.getClass();
        boolean zMo3011B = p50Var.mo3011B(this.f14730b, i);
        c3055yp.mo1314b(c3055yp.mo1315d() + 1);
        boolean[] zArr = c3055yp.f19900a;
        int i2 = c3055yp.f19901b;
        c3055yp.f19901b = i2 + 1;
        zArr[i2] = zMo3011B;
    }

    @Override // p000.AbstractC2855u
    /* JADX INFO: renamed from: g */
    public final Object mo338g(Object obj) {
        boolean[] zArr = (boolean[]) obj;
        zArr.getClass();
        C3055yp c3055yp = new C3055yp();
        c3055yp.f19900a = zArr;
        c3055yp.f19901b = zArr.length;
        c3055yp.mo1314b(10);
        return c3055yp;
    }

    @Override // p000.rf3
    /* JADX INFO: renamed from: j */
    public final Object mo1805j() {
        return new boolean[0];
    }

    @Override // p000.rf3
    /* JADX INFO: renamed from: k */
    public final void mo1806k(q50 q50Var, Object obj, int i) {
        boolean[] zArr = (boolean[]) obj;
        q50Var.getClass();
        zArr.getClass();
        for (int i2 = 0; i2 < i; i2++) {
            ((y64) q50Var).m11495s(this.f14730b, i2, zArr[i2]);
        }
    }
}
