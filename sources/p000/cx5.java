package p000;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class cx5 extends hy5 {

    /* JADX INFO: renamed from: a */
    public final bx5 f3310a;

    /* JADX INFO: renamed from: b */
    public final ax5 f3311b;

    /* JADX INFO: renamed from: c */
    public final zw5 f3312c;

    /* JADX INFO: renamed from: d */
    public final qo5 f3313d;

    public cx5(bx5 bx5Var, ax5 ax5Var, zw5 zw5Var, qo5 qo5Var) {
        this.f3310a = bx5Var;
        this.f3311b = ax5Var;
        this.f3312c = zw5Var;
        this.f3313d = qo5Var;
    }

    /* JADX INFO: renamed from: b */
    public static lb4 m2829b() {
        lb4 lb4Var = new lb4(19, false);
        lb4Var.f9770b = null;
        lb4Var.f9771c = null;
        lb4Var.f9772d = null;
        lb4Var.f9773e = qo5.f14285D;
        return lb4Var;
    }

    @Override // p000.um5
    /* JADX INFO: renamed from: a */
    public final boolean mo2830a() {
        return this.f3313d != qo5.f14285D;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof cx5)) {
            return false;
        }
        cx5 cx5Var = (cx5) obj;
        return this.f3310a == cx5Var.f3310a && this.f3311b == cx5Var.f3311b && this.f3312c == cx5Var.f3312c && this.f3313d == cx5Var.f3313d;
    }

    public final int hashCode() {
        return Objects.hash(cx5.class, this.f3310a, this.f3311b, this.f3312c, this.f3313d);
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.f3313d);
        String strValueOf2 = String.valueOf(this.f3310a);
        return ba0.m1380s(vc4.m10666s("HPKE Parameters (Variant: ", strValueOf, ", KemId: ", strValueOf2, ", KdfId: "), String.valueOf(this.f3311b), ", AeadId: ", String.valueOf(this.f3312c), ")");
    }
}
