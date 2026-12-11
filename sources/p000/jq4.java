package p000;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class jq4 implements Comparable, Serializable {
    public static final iq4 Companion = new iq4();

    /* JADX INFO: renamed from: c */
    public static final jq4 f8626c = new jq4(0, 0);

    /* JADX INFO: renamed from: a */
    public final long f8627a;

    /* JADX INFO: renamed from: b */
    public final long f8628b;

    public jq4(long j, long j2) {
        this.f8627a = j;
        this.f8628b = j2;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        jq4 jq4Var = (jq4) obj;
        jq4Var.getClass();
        long j = jq4Var.f8627a;
        long j2 = this.f8627a;
        if (j2 != j) {
            return Long.compare(j2 ^ Long.MIN_VALUE, j ^ Long.MIN_VALUE);
        }
        return Long.compare(this.f8628b ^ Long.MIN_VALUE, jq4Var.f8628b ^ Long.MIN_VALUE);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jq4)) {
            return false;
        }
        jq4 jq4Var = (jq4) obj;
        return this.f8627a == jq4Var.f8627a && this.f8628b == jq4Var.f8628b;
    }

    public final int hashCode() {
        return Long.hashCode(this.f8627a ^ this.f8628b);
    }

    public final String toString() {
        byte[] bArr = new byte[36];
        ym4.m11698m(this.f8627a, bArr, 0, 0, 4);
        bArr[8] = 45;
        ym4.m11698m(this.f8627a, bArr, 9, 4, 6);
        bArr[13] = 45;
        ym4.m11698m(this.f8627a, bArr, 14, 6, 8);
        bArr[18] = 45;
        ym4.m11698m(this.f8628b, bArr, 19, 0, 2);
        bArr[23] = 45;
        ym4.m11698m(this.f8628b, bArr, 24, 2, 8);
        return v74.m10595I0(bArr);
    }
}
