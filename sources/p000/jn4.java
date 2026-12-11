package p000;

import kotlinx.serialization.builtins.BuiltinSerializersKt;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class jn4 extends rf3 {

    /* JADX INFO: renamed from: c */
    public static final jn4 f8580c = new jn4(BuiltinSerializersKt.serializer(gn4.Companion));

    @Override // p000.AbstractC2855u
    /* JADX INFO: renamed from: d */
    public final int mo337d(Object obj) {
        return ((hn4) obj).f6729a.length;
    }

    @Override // p000.e10, p000.AbstractC2855u
    /* JADX INFO: renamed from: f */
    public final void mo1452f(p50 p50Var, int i, Object obj) {
        in4 in4Var = (in4) obj;
        in4Var.getClass();
        int iMo3022j = p50Var.mo3017d(this.f14730b, i).mo3022j();
        in4Var.mo1314b(in4Var.mo1315d() + 1);
        int[] iArr = in4Var.f7326a;
        int i2 = in4Var.f7327b;
        in4Var.f7327b = i2 + 1;
        iArr[i2] = iMo3022j;
    }

    @Override // p000.AbstractC2855u
    /* JADX INFO: renamed from: g */
    public final Object mo338g(Object obj) {
        int[] iArr = ((hn4) obj).f6729a;
        in4 in4Var = new in4();
        in4Var.f7326a = iArr;
        in4Var.f7327b = iArr.length;
        in4Var.mo1314b(10);
        return in4Var;
    }

    @Override // p000.rf3
    /* JADX INFO: renamed from: j */
    public final Object mo1805j() {
        return new hn4(new int[0]);
    }

    @Override // p000.rf3
    /* JADX INFO: renamed from: k */
    public final void mo1806k(q50 q50Var, Object obj, int i) {
        int[] iArr = ((hn4) obj).f6729a;
        q50Var.getClass();
        for (int i2 = 0; i2 < i; i2++) {
            ((y64) q50Var).m11498v(this.f14730b, i2).mo10119q(iArr[i2]);
        }
    }
}
