package p000;

import kotlinx.serialization.builtins.BuiltinSerializersKt;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class vn4 extends rf3 {

    /* JADX INFO: renamed from: c */
    public static final vn4 f17775c = new vn4(BuiltinSerializersKt.serializer(sn4.Companion));

    @Override // p000.AbstractC2855u
    /* JADX INFO: renamed from: d */
    public final int mo337d(Object obj) {
        return ((tn4) obj).f16301a.length;
    }

    @Override // p000.e10, p000.AbstractC2855u
    /* JADX INFO: renamed from: f */
    public final void mo1452f(p50 p50Var, int i, Object obj) {
        un4 un4Var = (un4) obj;
        un4Var.getClass();
        short sMo3027o = p50Var.mo3017d(this.f14730b, i).mo3027o();
        un4Var.mo1314b(un4Var.mo1315d() + 1);
        short[] sArr = un4Var.f17093a;
        int i2 = un4Var.f17094b;
        un4Var.f17094b = i2 + 1;
        sArr[i2] = sMo3027o;
    }

    @Override // p000.AbstractC2855u
    /* JADX INFO: renamed from: g */
    public final Object mo338g(Object obj) {
        short[] sArr = ((tn4) obj).f16301a;
        un4 un4Var = new un4();
        un4Var.f17093a = sArr;
        un4Var.f17094b = sArr.length;
        un4Var.mo1314b(10);
        return un4Var;
    }

    @Override // p000.rf3
    /* JADX INFO: renamed from: j */
    public final Object mo1805j() {
        return new tn4(new short[0]);
    }

    @Override // p000.rf3
    /* JADX INFO: renamed from: k */
    public final void mo1806k(q50 q50Var, Object obj, int i) {
        short[] sArr = ((tn4) obj).f16301a;
        q50Var.getClass();
        for (int i2 = 0; i2 < i; i2++) {
            ((y64) q50Var).m11498v(this.f14730b, i2).mo10115m(sArr[i2]);
        }
    }
}
