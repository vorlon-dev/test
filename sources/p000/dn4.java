package p000;

import kotlinx.serialization.builtins.BuiltinSerializersKt;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class dn4 extends rf3 {

    /* JADX INFO: renamed from: c */
    public static final dn4 f3820c = new dn4(BuiltinSerializersKt.serializer(an4.Companion));

    @Override // p000.AbstractC2855u
    /* JADX INFO: renamed from: d */
    public final int mo337d(Object obj) {
        return ((bn4) obj).f1649a.length;
    }

    @Override // p000.e10, p000.AbstractC2855u
    /* JADX INFO: renamed from: f */
    public final void mo1452f(p50 p50Var, int i, Object obj) {
        cn4 cn4Var = (cn4) obj;
        cn4Var.getClass();
        byte bMo3012C = p50Var.mo3017d(this.f14730b, i).mo3012C();
        cn4Var.mo1314b(cn4Var.mo1315d() + 1);
        byte[] bArr = cn4Var.f2365a;
        int i2 = cn4Var.f2366b;
        cn4Var.f2366b = i2 + 1;
        bArr[i2] = bMo3012C;
    }

    @Override // p000.AbstractC2855u
    /* JADX INFO: renamed from: g */
    public final Object mo338g(Object obj) {
        byte[] bArr = ((bn4) obj).f1649a;
        cn4 cn4Var = new cn4();
        cn4Var.f2365a = bArr;
        cn4Var.f2366b = bArr.length;
        cn4Var.mo1314b(10);
        return cn4Var;
    }

    @Override // p000.rf3
    /* JADX INFO: renamed from: j */
    public final Object mo1805j() {
        return new bn4(new byte[0]);
    }

    @Override // p000.rf3
    /* JADX INFO: renamed from: k */
    public final void mo1806k(q50 q50Var, Object obj, int i) {
        byte[] bArr = ((bn4) obj).f1649a;
        q50Var.getClass();
        for (int i2 = 0; i2 < i; i2++) {
            ((y64) q50Var).m11498v(this.f14730b, i2).mo10109f(bArr[i2]);
        }
    }
}
