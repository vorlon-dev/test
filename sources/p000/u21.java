package p000;

import kotlinx.serialization.builtins.BuiltinSerializersKt;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class u21 extends rf3 {

    /* JADX INFO: renamed from: c */
    public static final u21 f16680c = new u21(BuiltinSerializersKt.serializer(v21.f17428a));

    @Override // p000.AbstractC2855u
    /* JADX INFO: renamed from: d */
    public final int mo337d(Object obj) {
        float[] fArr = (float[]) obj;
        fArr.getClass();
        return fArr.length;
    }

    @Override // p000.e10, p000.AbstractC2855u
    /* JADX INFO: renamed from: f */
    public final void mo1452f(p50 p50Var, int i, Object obj) {
        t21 t21Var = (t21) obj;
        t21Var.getClass();
        float fMo3019f = p50Var.mo3019f(this.f14730b, i);
        t21Var.mo1314b(t21Var.mo1315d() + 1);
        float[] fArr = t21Var.f15808a;
        int i2 = t21Var.f15809b;
        t21Var.f15809b = i2 + 1;
        fArr[i2] = fMo3019f;
    }

    @Override // p000.AbstractC2855u
    /* JADX INFO: renamed from: g */
    public final Object mo338g(Object obj) {
        float[] fArr = (float[]) obj;
        fArr.getClass();
        t21 t21Var = new t21();
        t21Var.f15808a = fArr;
        t21Var.f15809b = fArr.length;
        t21Var.mo1314b(10);
        return t21Var;
    }

    @Override // p000.rf3
    /* JADX INFO: renamed from: j */
    public final Object mo1805j() {
        return new float[0];
    }

    @Override // p000.rf3
    /* JADX INFO: renamed from: k */
    public final void mo1806k(q50 q50Var, Object obj, int i) {
        float[] fArr = (float[]) obj;
        q50Var.getClass();
        fArr.getClass();
        for (int i2 = 0; i2 < i; i2++) {
            float f = fArr[i2];
            y64 y64Var = (y64) q50Var;
            qf3 qf3Var = this.f14730b;
            qf3Var.getClass();
            y64Var.m11497u(qf3Var, i2);
            y64Var.mo10117o(f);
        }
    }
}
