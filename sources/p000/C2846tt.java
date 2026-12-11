package p000;

import kotlinx.serialization.builtins.BuiltinSerializersKt;

/* JADX INFO: renamed from: tt */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2846tt extends rf3 {

    /* JADX INFO: renamed from: c */
    public static final C2846tt f16485c = new C2846tt(BuiltinSerializersKt.serializer(C2931vt.f17849a));

    @Override // p000.AbstractC2855u
    /* JADX INFO: renamed from: d */
    public final int mo337d(Object obj) {
        byte[] bArr = (byte[]) obj;
        bArr.getClass();
        return bArr.length;
    }

    @Override // p000.e10, p000.AbstractC2855u
    /* JADX INFO: renamed from: f */
    public final void mo1452f(p50 p50Var, int i, Object obj) {
        C2759rt c2759rt = (C2759rt) obj;
        c2759rt.getClass();
        byte bMo3020h = p50Var.mo3020h(this.f14730b, i);
        c2759rt.mo1314b(c2759rt.mo1315d() + 1);
        byte[] bArr = c2759rt.f14994a;
        int i2 = c2759rt.f14995b;
        c2759rt.f14995b = i2 + 1;
        bArr[i2] = bMo3020h;
    }

    @Override // p000.AbstractC2855u
    /* JADX INFO: renamed from: g */
    public final Object mo338g(Object obj) {
        byte[] bArr = (byte[]) obj;
        bArr.getClass();
        C2759rt c2759rt = new C2759rt();
        c2759rt.f14994a = bArr;
        c2759rt.f14995b = bArr.length;
        c2759rt.mo1314b(10);
        return c2759rt;
    }

    @Override // p000.rf3
    /* JADX INFO: renamed from: j */
    public final Object mo1805j() {
        return new byte[0];
    }

    @Override // p000.rf3
    /* JADX INFO: renamed from: k */
    public final void mo1806k(q50 q50Var, Object obj, int i) {
        byte[] bArr = (byte[]) obj;
        q50Var.getClass();
        bArr.getClass();
        for (int i2 = 0; i2 < i; i2++) {
            byte b = bArr[i2];
            y64 y64Var = (y64) q50Var;
            qf3 qf3Var = this.f14730b;
            qf3Var.getClass();
            y64Var.m11497u(qf3Var, i2);
            y64Var.mo10109f(b);
        }
    }
}
