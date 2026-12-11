package p000;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class yo5 extends go5 {

    /* JADX INFO: renamed from: a */
    public final int f19896a;

    /* JADX INFO: renamed from: b */
    public final int f19897b;

    /* JADX INFO: renamed from: c */
    public final int f19898c;

    /* JADX INFO: renamed from: d */
    public final ll5 f19899d;

    public yo5(int i, int i2, int i3, ll5 ll5Var) {
        this.f19896a = i;
        this.f19897b = i2;
        this.f19898c = i3;
        this.f19899d = ll5Var;
    }

    /* JADX INFO: renamed from: b */
    public static by3 m11732b() {
        by3 by3Var = new by3();
        by3Var.f1863a = null;
        by3Var.f1864b = null;
        by3Var.f1865c = null;
        by3Var.f1866d = ll5.f10060w;
        return by3Var;
    }

    @Override // p000.um5
    /* JADX INFO: renamed from: a */
    public final boolean mo2830a() {
        return this.f19899d != ll5.f10060w;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof yo5)) {
            return false;
        }
        yo5 yo5Var = (yo5) obj;
        return yo5Var.f19896a == this.f19896a && yo5Var.f19897b == this.f19897b && yo5Var.f19898c == this.f19898c && yo5Var.f19899d == this.f19899d;
    }

    public final int hashCode() {
        return Objects.hash(yo5.class, Integer.valueOf(this.f19896a), Integer.valueOf(this.f19897b), Integer.valueOf(this.f19898c), this.f19899d);
    }

    public final String toString() {
        return "AesEax Parameters (variant: " + String.valueOf(this.f19899d) + ", " + this.f19897b + "-byte IV, " + this.f19898c + "-byte tag, and " + this.f19896a + "-byte key)";
    }
}
