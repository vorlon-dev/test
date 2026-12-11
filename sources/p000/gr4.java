package p000;

import java.math.BigInteger;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class gr4 implements Comparable {
    public static final fr4 Companion = new fr4();

    /* JADX INFO: renamed from: f */
    public static final gr4 f6100f;

    /* JADX INFO: renamed from: a */
    public final int f6101a;

    /* JADX INFO: renamed from: b */
    public final int f6102b;

    /* JADX INFO: renamed from: c */
    public final int f6103c;

    /* JADX INFO: renamed from: d */
    public final String f6104d;

    /* JADX INFO: renamed from: e */
    public final bb4 f6105e = new bb4(new g91(this, 2));

    static {
        new gr4(0, 0, 0, "");
        f6100f = new gr4(0, 1, 0, "");
        new gr4(1, 0, 0, "");
    }

    public gr4(int i, int i2, int i3, String str) {
        this.f6101a = i;
        this.f6102b = i2;
        this.f6103c = i3;
        this.f6104d = str;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        gr4 gr4Var = (gr4) obj;
        gr4Var.getClass();
        Object value = this.f6105e.getValue();
        value.getClass();
        Object value2 = gr4Var.f6105e.getValue();
        value2.getClass();
        return ((BigInteger) value).compareTo((BigInteger) value2);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof gr4)) {
            return false;
        }
        gr4 gr4Var = (gr4) obj;
        return this.f6101a == gr4Var.f6101a && this.f6102b == gr4Var.f6102b && this.f6103c == gr4Var.f6103c;
    }

    public final int hashCode() {
        return ((((527 + this.f6101a) * 31) + this.f6102b) * 31) + this.f6103c;
    }

    public final String toString() {
        String str = this.f6104d;
        String strConcat = !o74.m7986g1(str) ? "-".concat(str) : "";
        StringBuilder sb = new StringBuilder();
        sb.append(this.f6101a);
        sb.append('.');
        sb.append(this.f6102b);
        sb.append('.');
        return n32.m7630f(this.f6103c, strConcat, sb);
    }
}
