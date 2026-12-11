package p000;

import java.util.Arrays;

/* JADX INFO: renamed from: du */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1331du {
    /* JADX WARN: Code duplicated, block: B:66:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:68:0x00d6 A[RETURN] */
    /* JADX INFO: renamed from: a */
    public static C1545hu m3190a(String str) {
        int i;
        char cCharAt;
        str.getClass();
        byte[] bArr = AbstractC0000a.f0a;
        int length = str.length();
        while (length > 0 && ((cCharAt = str.charAt(length - 1)) == '=' || cCharAt == '\n' || cCharAt == '\r' || cCharAt == ' ' || cCharAt == '\t')) {
            length--;
        }
        int i2 = (int) ((((long) length) * 6) / 8);
        byte[] bArrCopyOf = new byte[i2];
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        while (true) {
            if (i3 >= length) {
                int i7 = i4 % 4;
                if (i7 != 1) {
                    if (i7 == 2) {
                        bArrCopyOf[i6] = (byte) ((i5 << 12) >> 16);
                        i6++;
                    } else if (i7 == 3) {
                        int i8 = i5 << 6;
                        int i9 = i6 + 1;
                        bArrCopyOf[i6] = (byte) (i8 >> 16);
                        i6 += 2;
                        bArrCopyOf[i9] = (byte) (i8 >> 8);
                    }
                    if (i6 != i2) {
                        bArrCopyOf = Arrays.copyOf(bArrCopyOf, i6);
                    }
                }
                if (bArrCopyOf != null) {
                    return new C1545hu(bArrCopyOf);
                }
                return null;
            }
            char cCharAt2 = str.charAt(i3);
            if ('A' <= cCharAt2 && cCharAt2 < '[') {
                i = cCharAt2 - 'A';
            } else if ('a' <= cCharAt2 && cCharAt2 < '{') {
                i = cCharAt2 - 'G';
            } else if ('0' <= cCharAt2 && cCharAt2 < ':') {
                i = cCharAt2 + 4;
            } else if (cCharAt2 == '+' || cCharAt2 == '-') {
                i = 62;
            } else {
                if (cCharAt2 != '/' && cCharAt2 != '_') {
                    if (cCharAt2 != '\n' && cCharAt2 != '\r' && cCharAt2 != ' ' && cCharAt2 != '\t') {
                        break;
                    }
                } else {
                    i = 63;
                }
                i3++;
            }
            i5 = (i5 << 6) | i;
            i4++;
            if (i4 % 4 == 0) {
                bArrCopyOf[i6] = (byte) (i5 >> 16);
                int i10 = i6 + 2;
                bArrCopyOf[i6 + 1] = (byte) (i5 >> 8);
                i6 += 3;
                bArrCopyOf[i10] = (byte) i5;
            }
            i3++;
        }
        bArrCopyOf = null;
        if (bArrCopyOf != null) {
            return new C1545hu(bArrCopyOf);
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static C1545hu m3191b(String str) {
        if (str.length() % 2 != 0) {
            C0522cg.m1951k("Unexpected hex string: ".concat(str));
            return null;
        }
        int length = str.length() / 2;
        byte[] bArr = new byte[length];
        for (int i = 0; i < length; i++) {
            int i2 = i * 2;
            bArr[i] = (byte) (AbstractC2606oe.m8074b(str.charAt(i2 + 1)) + (AbstractC2606oe.m8074b(str.charAt(i2)) << 4));
        }
        return new C1545hu(bArr);
    }

    /* JADX INFO: renamed from: c */
    public static C1545hu m3192c(String str) {
        str.getClass();
        byte[] bytes = str.getBytes(C2542my.f10865b);
        bytes.getClass();
        C1545hu c1545hu = new C1545hu(bytes);
        c1545hu.f6802c = str;
        return c1545hu;
    }

    /* JADX INFO: renamed from: d */
    public static C1545hu m3193d(byte... bArr) {
        bArr.getClass();
        return new C1545hu(Arrays.copyOf(bArr, bArr.length));
    }

    /* JADX INFO: renamed from: e */
    public static C1545hu m3194e(C1331du c1331du, byte[] bArr) {
        c1331du.getClass();
        int length = bArr.length;
        AbstractC2606oe.m8082f(bArr.length, 0L, length);
        return new C1545hu(AbstractC2606oe.m8098n(bArr, 0, length));
    }
}
