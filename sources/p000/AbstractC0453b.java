package p000;

import java.io.EOFException;

/* JADX INFO: renamed from: b */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC0453b {

    /* JADX INFO: renamed from: a */
    public static final byte[] f1233a;

    /* JADX INFO: renamed from: b */
    public static final long[] f1234b;

    static {
        byte[] bytes = "0123456789abcdef".getBytes(C2542my.f10865b);
        bytes.getClass();
        f1233a = bytes;
        f1234b = new long[]{-1, 9, 99, 999, 9999, 99999, 999999, 9999999, 99999999, 999999999, 9999999999L, 99999999999L, 999999999999L, 9999999999999L, 99999999999999L, 999999999999999L, 9999999999999999L, 99999999999999999L, 999999999999999999L, Long.MAX_VALUE};
    }

    /* JADX INFO: renamed from: a */
    public static final boolean m1300a(yv3 yv3Var, int i, byte[] bArr, int i2, int i3) {
        int i4 = yv3Var.f20043c;
        byte[] bArr2 = yv3Var.f20041a;
        while (i2 < i3) {
            if (i == i4) {
                yv3Var = yv3Var.f20046f;
                yv3Var.getClass();
                byte[] bArr3 = yv3Var.f20041a;
                bArr2 = bArr3;
                i = yv3Var.f20042b;
                i4 = yv3Var.f20043c;
            }
            if (bArr2[i] != bArr[i2]) {
                return false;
            }
            i++;
            i2++;
        }
        return true;
    }

    /* JADX INFO: renamed from: b */
    public static final String m1301b(long j, C2714qs c2714qs) throws EOFException {
        if (j > 0) {
            long j2 = j - 1;
            if (c2714qs.m9347z(j2) == 13) {
                String strM9331W = c2714qs.m9331W(j2, C2542my.f10865b);
                c2714qs.skip(2L);
                return strM9331W;
            }
        }
        String strM9331W2 = c2714qs.m9331W(j, C2542my.f10865b);
        c2714qs.skip(1L);
        return strM9331W2;
    }

    /* JADX WARN: Code duplicated, block: B:49:0x00a1 A[LOOP:0: B:8:0x001c->B:49:0x00a1, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:55:0x00a0 A[SYNTHETIC] */
    /* JADX INFO: renamed from: c */
    public static final int m1302c(C2714qs c2714qs, x63 x63Var, boolean z) {
        int i;
        int i2;
        int i3;
        yv3 yv3Var;
        int i4;
        x63Var.getClass();
        yv3 yv3Var2 = c2714qs.f14364a;
        if (yv3Var2 == null) {
            return z ? -2 : -1;
        }
        byte[] bArr = yv3Var2.f20041a;
        int i5 = yv3Var2.f20042b;
        int i6 = yv3Var2.f20043c;
        int[] iArr = x63Var.f18742b;
        yv3 yv3Var3 = yv3Var2;
        int i7 = -1;
        int i8 = 0;
        loop0: while (true) {
            int i9 = i8 + 1;
            int i10 = iArr[i8];
            int i11 = i8 + 2;
            int i12 = iArr[i9];
            if (i12 != -1) {
                i7 = i12;
            }
            if (yv3Var3 == null) {
                break;
            }
            if (i10 >= 0) {
                int i13 = i5 + 1;
                int i14 = bArr[i5] & 255;
                int i15 = i11 + i10;
                while (i11 != i15) {
                    if (i14 == iArr[i11]) {
                        i = iArr[i11 + i10];
                        if (i13 == i6) {
                            yv3Var3 = yv3Var3.f20046f;
                            yv3Var3.getClass();
                            int i16 = yv3Var3.f20042b;
                            byte[] bArr2 = yv3Var3.f20041a;
                            i2 = yv3Var3.f20043c;
                            if (yv3Var3 == yv3Var2) {
                                i3 = i16;
                                bArr = bArr2;
                                yv3Var3 = null;
                            } else {
                                i3 = i16;
                                bArr = bArr2;
                            }
                        } else {
                            i2 = i6;
                            i3 = i13;
                        }
                        if (i >= 0) {
                            return i;
                        }
                        int i17 = i2;
                        i8 = -i;
                        i5 = i3;
                        i6 = i17;
                    } else {
                        i11++;
                    }
                }
                return i7;
            }
            int i18 = (i10 * (-1)) + i11;
            while (true) {
                int i19 = i5 + 1;
                int i20 = i11 + 1;
                if ((bArr[i5] & 255) == iArr[i11]) {
                    boolean z2 = i20 == i18;
                    if (i19 == i6) {
                        yv3Var3.getClass();
                        yv3 yv3Var4 = yv3Var3.f20046f;
                        yv3Var4.getClass();
                        i3 = yv3Var4.f20042b;
                        byte[] bArr3 = yv3Var4.f20041a;
                        i4 = yv3Var4.f20043c;
                        if (yv3Var4 != yv3Var2) {
                            yv3Var = yv3Var4;
                            bArr = bArr3;
                        } else {
                            if (!z2) {
                                break loop0;
                            }
                            bArr = bArr3;
                            yv3Var = null;
                        }
                    } else {
                        yv3Var = yv3Var3;
                        i4 = i6;
                        i3 = i19;
                    }
                    if (z2) {
                        i = iArr[i20];
                        int i21 = i4;
                        yv3Var3 = yv3Var;
                        i2 = i21;
                        break;
                    }
                    i5 = i3;
                    i6 = i4;
                    yv3Var3 = yv3Var;
                    i11 = i20;
                }
                return i7;
            }
            if (i >= 0) {
                return i;
            }
            int i110 = i2;
            i8 = -i;
            i5 = i3;
            i6 = i110;
        }
        if (z) {
            return -2;
        }
        return i7;
    }
}
