package p000;

import kotlinx.serialization.builtins.BuiltinSerializersKt;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ke2 extends rf3 {

    /* JADX INFO: renamed from: c */
    public static final ke2 f9136c = new ke2(BuiltinSerializersKt.serializer(le2.f9850a));

    @Override // p000.AbstractC2855u
    /* JADX INFO: renamed from: d */
    public final int mo337d(Object obj) {
        long[] jArr = (long[]) obj;
        jArr.getClass();
        return jArr.length;
    }

    @Override // p000.e10, p000.AbstractC2855u
    /* JADX INFO: renamed from: f */
    public final void mo1452f(p50 p50Var, int i, Object obj) {
        je2 je2Var = (je2) obj;
        je2Var.getClass();
        long jMo3029q = p50Var.mo3029q(this.f14730b, i);
        je2Var.mo1314b(je2Var.mo1315d() + 1);
        long[] jArr = je2Var.f8376a;
        int i2 = je2Var.f8377b;
        je2Var.f8377b = i2 + 1;
        jArr[i2] = jMo3029q;
    }

    @Override // p000.AbstractC2855u
    /* JADX INFO: renamed from: g */
    public final Object mo338g(Object obj) {
        long[] jArr = (long[]) obj;
        jArr.getClass();
        je2 je2Var = new je2();
        je2Var.f8376a = jArr;
        je2Var.f8377b = jArr.length;
        je2Var.mo1314b(10);
        return je2Var;
    }

    @Override // p000.rf3
    /* JADX INFO: renamed from: j */
    public final Object mo1805j() {
        return new long[0];
    }

    @Override // p000.rf3
    /* JADX INFO: renamed from: k */
    public final void mo1806k(q50 q50Var, Object obj, int i) {
        long[] jArr = (long[]) obj;
        q50Var.getClass();
        jArr.getClass();
        for (int i2 = 0; i2 < i; i2++) {
            ((y64) q50Var).m11500x(this.f14730b, i2, jArr[i2]);
        }
    }
}
