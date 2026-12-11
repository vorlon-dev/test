package p000;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class gp5 extends go5 {

    /* JADX INFO: renamed from: a */
    public final int f6063a;

    /* JADX INFO: renamed from: b */
    public final int f6064b;

    /* JADX INFO: renamed from: c */
    public final int f6065c;

    /* JADX INFO: renamed from: d */
    public final zm5 f6066d;

    public gp5(int i, int i2, int i3, zm5 zm5Var) {
        this.f6063a = i;
        this.f6064b = i2;
        this.f6065c = i3;
        this.f6066d = zm5Var;
    }

    /* JADX INFO: renamed from: b */
    public static lb4 m4239b() {
        lb4 lb4Var = new lb4(17, false);
        lb4Var.f9770b = null;
        lb4Var.f9771c = null;
        lb4Var.f9772d = null;
        lb4Var.f9773e = zm5.f20641y;
        return lb4Var;
    }

    @Override // p000.um5
    /* JADX INFO: renamed from: a */
    public final boolean mo2830a() {
        return this.f6066d != zm5.f20641y;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof gp5)) {
            return false;
        }
        gp5 gp5Var = (gp5) obj;
        return gp5Var.f6063a == this.f6063a && gp5Var.f6064b == this.f6064b && gp5Var.f6065c == this.f6065c && gp5Var.f6066d == this.f6066d;
    }

    public final int hashCode() {
        return Objects.hash(gp5.class, Integer.valueOf(this.f6063a), Integer.valueOf(this.f6064b), Integer.valueOf(this.f6065c), this.f6066d);
    }

    public final String toString() {
        return "AesGcm Parameters (variant: " + String.valueOf(this.f6066d) + ", " + this.f6064b + "-byte IV, " + this.f6065c + "-byte tag, and " + this.f6063a + "-byte key)";
    }
}
