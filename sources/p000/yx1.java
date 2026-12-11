package p000;

import kotlinx.serialization.builtins.BuiltinSerializersKt;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class yx1 extends rf3 {

    /* JADX INFO: renamed from: c */
    public static final yx1 f20105c = new yx1(BuiltinSerializersKt.serializer(zx1.f20808a));

    @Override // p000.AbstractC2855u
    /* JADX INFO: renamed from: d */
    public final int mo337d(Object obj) {
        int[] iArr = (int[]) obj;
        iArr.getClass();
        return iArr.length;
    }

    @Override // p000.e10, p000.AbstractC2855u
    /* JADX INFO: renamed from: f */
    public final void mo1452f(p50 p50Var, int i, Object obj) {
        xx1 xx1Var = (xx1) obj;
        xx1Var.getClass();
        int iMo3024l = p50Var.mo3024l(this.f14730b, i);
        xx1Var.mo1314b(xx1Var.mo1315d() + 1);
        int[] iArr = xx1Var.f19259a;
        int i2 = xx1Var.f19260b;
        xx1Var.f19260b = i2 + 1;
        iArr[i2] = iMo3024l;
    }

    @Override // p000.AbstractC2855u
    /* JADX INFO: renamed from: g */
    public final Object mo338g(Object obj) {
        int[] iArr = (int[]) obj;
        iArr.getClass();
        xx1 xx1Var = new xx1();
        xx1Var.f19259a = iArr;
        xx1Var.f19260b = iArr.length;
        xx1Var.mo1314b(10);
        return xx1Var;
    }

    @Override // p000.rf3
    /* JADX INFO: renamed from: j */
    public final Object mo1805j() {
        return new int[0];
    }

    @Override // p000.rf3
    /* JADX INFO: renamed from: k */
    public final void mo1806k(q50 q50Var, Object obj, int i) {
        int[] iArr = (int[]) obj;
        q50Var.getClass();
        iArr.getClass();
        for (int i2 = 0; i2 < i; i2++) {
            ((y64) q50Var).m11499w(i2, iArr[i2], this.f14730b);
        }
    }
}
