package p000;

import kotlinx.serialization.builtins.BuiltinSerializersKt;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class c24 extends rf3 {

    /* JADX INFO: renamed from: c */
    public static final c24 f1981c = new c24(BuiltinSerializersKt.serializer(d24.f3407a));

    @Override // p000.AbstractC2855u
    /* JADX INFO: renamed from: d */
    public final int mo337d(Object obj) {
        short[] sArr = (short[]) obj;
        sArr.getClass();
        return sArr.length;
    }

    @Override // p000.e10, p000.AbstractC2855u
    /* JADX INFO: renamed from: f */
    public final void mo1452f(p50 p50Var, int i, Object obj) {
        b24 b24Var = (b24) obj;
        b24Var.getClass();
        short sMo3034w = p50Var.mo3034w(this.f14730b, i);
        b24Var.mo1314b(b24Var.mo1315d() + 1);
        short[] sArr = b24Var.f1266a;
        int i2 = b24Var.f1267b;
        b24Var.f1267b = i2 + 1;
        sArr[i2] = sMo3034w;
    }

    @Override // p000.AbstractC2855u
    /* JADX INFO: renamed from: g */
    public final Object mo338g(Object obj) {
        short[] sArr = (short[]) obj;
        sArr.getClass();
        b24 b24Var = new b24();
        b24Var.f1266a = sArr;
        b24Var.f1267b = sArr.length;
        b24Var.mo1314b(10);
        return b24Var;
    }

    @Override // p000.rf3
    /* JADX INFO: renamed from: j */
    public final Object mo1805j() {
        return new short[0];
    }

    @Override // p000.rf3
    /* JADX INFO: renamed from: k */
    public final void mo1806k(q50 q50Var, Object obj, int i) {
        short[] sArr = (short[]) obj;
        q50Var.getClass();
        sArr.getClass();
        for (int i2 = 0; i2 < i; i2++) {
            short s = sArr[i2];
            y64 y64Var = (y64) q50Var;
            qf3 qf3Var = this.f14730b;
            qf3Var.getClass();
            y64Var.m11497u(qf3Var, i2);
            y64Var.mo10115m(s);
        }
    }
}
