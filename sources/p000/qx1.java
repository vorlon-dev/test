package p000;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class qx1 implements Comparable, Serializable {
    public static final px1 Companion = new px1();

    /* JADX INFO: renamed from: c */
    public static final qx1 f14435c = new qx1(-31557014167219200L, 0);

    /* JADX INFO: renamed from: d */
    public static final qx1 f14436d = new qx1(31556889864403199L, 999999999);

    /* JADX INFO: renamed from: a */
    public final long f14437a;

    /* JADX INFO: renamed from: b */
    public final int f14438b;

    public qx1(long j, int i) {
        this.f14437a = j;
        this.f14438b = i;
        if (-31557014167219200L > j || j >= 31556889864403200L) {
            C0522cg.m1952l("Instant exceeds minimum or maximum instant");
            throw null;
        }
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        qx1 qx1Var = (qx1) obj;
        qx1Var.getClass();
        int iM7912k = nz1.m7912k(this.f14437a, qx1Var.f14437a);
        return iM7912k != 0 ? iM7912k : nz1.m7911j(this.f14438b, qx1Var.f14438b);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qx1)) {
            return false;
        }
        qx1 qx1Var = (qx1) obj;
        return this.f14437a == qx1Var.f14437a && this.f14438b == qx1Var.f14438b;
    }

    public final int hashCode() {
        return (this.f14438b * 51) + Long.hashCode(this.f14437a);
    }

    public final String toString() {
        long j;
        int[] iArr;
        StringBuilder sb = new StringBuilder();
        bo4.Companion.getClass();
        long j2 = this.f14437a;
        long j3 = j2 / 86400;
        if ((j2 ^ 86400) < 0 && j3 * 86400 != j2) {
            j3--;
        }
        long j4 = j2 % 86400;
        int i = (int) (j4 + (86400 & (((j4 ^ 86400) & ((-j4) | j4)) >> 63)));
        long j5 = 719468 + j3;
        if (j5 < 0) {
            long j6 = ((j3 + 719469) / 146097) - 1;
            j = j6 * 400;
            j5 += (-j6) * 146097;
        } else {
            j = 0;
        }
        long j7 = ((400 * j5) + 591) / 146097;
        long j8 = j5 - ((j7 / 400) + (((j7 / 4) + (365 * j7)) - (j7 / 100)));
        if (j8 < 0) {
            j7--;
            j8 = j5 - ((j7 / 400) + (((j7 / 4) + (365 * j7)) - (j7 / 100)));
        }
        int i2 = (int) j8;
        int i3 = ((i2 * 5) + 2) / 153;
        int i4 = ((i3 + 2) % 12) + 1;
        int i5 = (i2 - (((i3 * 306) + 5) / 10)) + 1;
        int i6 = (int) (j7 + j + ((long) (i3 / 10)));
        int i7 = i / 3600;
        int i8 = i - (i7 * 3600);
        int i9 = i8 / 60;
        int i10 = i8 - (i9 * 60);
        int i11 = 0;
        if (Math.abs(i6) < 1000) {
            StringBuilder sb2 = new StringBuilder();
            if (i6 >= 0) {
                sb2.append(i6 + 10000);
                sb2.deleteCharAt(0).getClass();
            } else {
                sb2.append(i6 - 10000);
                sb2.deleteCharAt(1).getClass();
            }
            sb.append((CharSequence) sb2);
        } else {
            if (i6 >= 10000) {
                sb.append('+');
            }
            sb.append(i6);
        }
        sb.append('-');
        AbstractC2606oe.m8046A(sb, sb, i4);
        sb.append('-');
        AbstractC2606oe.m8046A(sb, sb, i5);
        sb.append('T');
        AbstractC2606oe.m8046A(sb, sb, i7);
        sb.append(':');
        AbstractC2606oe.m8046A(sb, sb, i9);
        sb.append(':');
        AbstractC2606oe.m8046A(sb, sb, i10);
        int i12 = this.f14438b;
        if (i12 != 0) {
            sb.append('.');
            while (true) {
                iArr = AbstractC2606oe.f11759b;
                int i13 = i11 + 1;
                if (i12 % iArr[i13] != 0) {
                    break;
                }
                i11 = i13;
            }
            int i14 = i11 - (i11 % 3);
            String strValueOf = String.valueOf((i12 / iArr[i14]) + iArr[9 - i14]);
            strValueOf.getClass();
            sb.append(strValueOf.substring(1));
        }
        sb.append('Z');
        return sb.toString();
    }
}
