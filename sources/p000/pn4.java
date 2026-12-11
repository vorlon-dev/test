package p000;

import kotlinx.serialization.builtins.BuiltinSerializersKt;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class pn4 extends rf3 {

    /* JADX INFO: renamed from: c */
    public static final pn4 f13553c = new pn4(BuiltinSerializersKt.serializer(mn4.Companion));

    @Override // p000.AbstractC2855u
    /* JADX INFO: renamed from: d */
    public final int mo337d(Object obj) {
        return ((nn4) obj).f11283a.length;
    }

    @Override // p000.e10, p000.AbstractC2855u
    /* JADX INFO: renamed from: f */
    public final void mo1452f(p50 p50Var, int i, Object obj) {
        on4 on4Var = (on4) obj;
        on4Var.getClass();
        long jMo3025m = p50Var.mo3017d(this.f14730b, i).mo3025m();
        on4Var.mo1314b(on4Var.mo1315d() + 1);
        long[] jArr = on4Var.f12804a;
        int i2 = on4Var.f12805b;
        on4Var.f12805b = i2 + 1;
        jArr[i2] = jMo3025m;
    }

    @Override // p000.AbstractC2855u
    /* JADX INFO: renamed from: g */
    public final Object mo338g(Object obj) {
        long[] jArr = ((nn4) obj).f11283a;
        on4 on4Var = new on4();
        on4Var.f12804a = jArr;
        on4Var.f12805b = jArr.length;
        on4Var.mo1314b(10);
        return on4Var;
    }

    @Override // p000.rf3
    /* JADX INFO: renamed from: j */
    public final Object mo1805j() {
        return new nn4(new long[0]);
    }

    @Override // p000.rf3
    /* JADX INFO: renamed from: k */
    public final void mo1806k(q50 q50Var, Object obj, int i) {
        long[] jArr = ((nn4) obj).f11283a;
        q50Var.getClass();
        for (int i2 = 0; i2 < i; i2++) {
            ((y64) q50Var).m11498v(this.f14730b, i2).mo10112j(jArr[i2]);
        }
    }
}
