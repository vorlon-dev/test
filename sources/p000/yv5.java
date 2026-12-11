package p000;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class yv5 extends um5 {

    /* JADX INFO: renamed from: a */
    public final int f20049a;

    /* JADX INFO: renamed from: b */
    public final zm5 f20050b;

    public yv5(int i, zm5 zm5Var) {
        this.f20049a = i;
        this.f20050b = zm5Var;
    }

    /* JADX INFO: renamed from: b */
    public static wx4 m11766b() {
        wx4 wx4Var = new wx4(22, false);
        wx4Var.f18595b = null;
        wx4Var.f18596c = zm5.f20633H;
        return wx4Var;
    }

    @Override // p000.um5
    /* JADX INFO: renamed from: a */
    public final boolean mo2830a() {
        return this.f20050b != zm5.f20633H;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof yv5)) {
            return false;
        }
        yv5 yv5Var = (yv5) obj;
        return yv5Var.f20049a == this.f20049a && yv5Var.f20050b == this.f20050b;
    }

    public final int hashCode() {
        return Objects.hash(yv5.class, Integer.valueOf(this.f20049a), this.f20050b);
    }

    public final String toString() {
        return "AesSiv Parameters (variant: " + String.valueOf(this.f20050b) + ", " + this.f20049a + "-byte key)";
    }
}
