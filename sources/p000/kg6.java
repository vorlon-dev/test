package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class kg6 {

    /* JADX INFO: renamed from: d */
    public static final long f9196d;

    /* JADX INFO: renamed from: e */
    public static final kg6 f9197e;

    /* JADX INFO: renamed from: a */
    public final int f9198a;

    /* JADX INFO: renamed from: b */
    public final int f9199b;

    /* JADX INFO: renamed from: c */
    public final int f9200c;

    static {
        long jCharAt = 0;
        for (int i = 0; i < 7; i++) {
            jCharAt |= (((long) i) + 1) << ((int) (((long) (" #(+,-0".charAt(i) - ' ')) * 3));
        }
        f9196d = jCharAt;
        f9197e = new kg6(0, -1, -1);
    }

    public kg6(int i, int i2, int i3) {
        this.f9198a = i;
        this.f9199b = i2;
        this.f9200c = i3;
    }

    /* JADX INFO: renamed from: e */
    public static int m6764e(int i, int i2, String str) {
        if (i == i2) {
            throw j40.m6243b(i - 1, "missing precision", str);
        }
        int i3 = 0;
        for (int i4 = i; i4 < i2; i4++) {
            char cCharAt = (char) (str.charAt(i4) - '0');
            if (cCharAt >= '\n') {
                throw j40.m6243b(i4, "invalid precision character", str);
            }
            i3 = (i3 * 10) + cCharAt;
            if (i3 > 999999) {
                throw j40.m6242a(i, i2, "precision too large", str);
            }
        }
        if (i3 != 0) {
            return i3;
        }
        if (i2 == i + 1) {
            return 0;
        }
        throw j40.m6242a(i, i2, "invalid precision", str);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m6765a() {
        return this == f9197e;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m6766b(int i, boolean z) {
        int i2;
        if (m6765a()) {
            return true;
        }
        int i3 = ~i;
        int i4 = this.f9198a;
        if ((i3 & i4) != 0) {
            return false;
        }
        if ((!z && this.f9200c != -1) || (i4 & 9) == 9 || (i2 = i4 & 96) == 96) {
            return false;
        }
        return i2 == 0 || this.f9199b != -1;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m6767c() {
        return (this.f9198a & 128) != 0;
    }

    /* JADX INFO: renamed from: d */
    public final void m6768d(StringBuilder sb) {
        if (m6765a()) {
            return;
        }
        int i = 0;
        while (true) {
            int i2 = this.f9198a & (-129);
            int i3 = 1 << i;
            if (i3 > i2) {
                break;
            }
            if ((i2 & i3) != 0) {
                sb.append(" #(+,-0".charAt(i));
            }
            i++;
        }
        int i4 = this.f9199b;
        if (i4 != -1) {
            sb.append(i4);
        }
        int i5 = this.f9200c;
        if (i5 != -1) {
            sb.append('.');
            sb.append(i5);
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof kg6) {
            kg6 kg6Var = (kg6) obj;
            if (kg6Var.f9198a == this.f9198a && kg6Var.f9199b == this.f9199b && kg6Var.f9200c == this.f9200c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (((this.f9198a * 31) + this.f9199b) * 31) + this.f9200c;
    }
}
