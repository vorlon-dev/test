package p000;

import java.util.Arrays;

/* JADX INFO: renamed from: gu */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1496gu implements Comparable {
    public static final C1402eu Companion = new C1402eu();

    /* JADX INFO: renamed from: c */
    public static final C1496gu f6132c = new C1496gu(new byte[0]);

    /* JADX INFO: renamed from: d */
    public static final char[] f6133d;

    /* JADX INFO: renamed from: a */
    public final byte[] f6134a;

    /* JADX INFO: renamed from: b */
    public int f6135b;

    static {
        char[] charArray = "0123456789abcdef".toCharArray();
        charArray.getClass();
        f6133d = charArray;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C1496gu(byte[] bArr, int i, int i2) {
        this(AbstractC2606oe.m8098n(bArr, i, i2));
        bArr.getClass();
    }

    /* JADX INFO: renamed from: a */
    public final byte m4309a(int i) {
        byte[] bArr = this.f6134a;
        if (i >= 0 && i < bArr.length) {
            return bArr[i];
        }
        C0522cg.m1949i(ba0.m1378q(n32.m7639o(i, "index (", ") is out of byte string bounds: [0.."), bArr.length, ')'));
        return (byte) 0;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        C1496gu c1496gu = (C1496gu) obj;
        c1496gu.getClass();
        byte[] bArr = c1496gu.f6134a;
        if (c1496gu == this) {
            return 0;
        }
        byte[] bArr2 = this.f6134a;
        int iMin = Math.min(bArr2.length, bArr.length);
        for (int i = 0; i < iMin; i++) {
            int iM7911j = nz1.m7911j(bArr2[i] & 255, bArr[i] & 255);
            if (iM7911j != 0) {
                return iM7911j;
            }
        }
        return nz1.m7911j(bArr2.length, bArr.length);
    }

    public final boolean equals(Object obj) {
        int i;
        if (this == obj) {
            return true;
        }
        if (obj == null || C1496gu.class != obj.getClass()) {
            return false;
        }
        C1496gu c1496gu = (C1496gu) obj;
        byte[] bArr = c1496gu.f6134a;
        int length = bArr.length;
        byte[] bArr2 = this.f6134a;
        if (length != bArr2.length) {
            return false;
        }
        int i2 = c1496gu.f6135b;
        if (i2 == 0 || (i = this.f6135b) == 0 || i2 == i) {
            return Arrays.equals(bArr2, bArr);
        }
        return false;
    }

    public final int hashCode() {
        int i = this.f6135b;
        if (i != 0) {
            return i;
        }
        int iHashCode = Arrays.hashCode(this.f6134a);
        this.f6135b = iHashCode;
        return iHashCode;
    }

    public final String toString() {
        byte[] bArr = this.f6134a;
        if (bArr.length == 0) {
            return "ByteString(size=0)";
        }
        String strValueOf = String.valueOf(bArr.length);
        StringBuilder sb = new StringBuilder((bArr.length * 2) + strValueOf.length() + 22);
        sb.append("ByteString(size=");
        sb.append(strValueOf);
        sb.append(" hex=");
        for (byte b : bArr) {
            char[] cArr = f6133d;
            sb.append(cArr[(b >>> 4) & 15]);
            sb.append(cArr[b & 15]);
        }
        sb.append(')');
        return sb.toString();
    }

    public /* synthetic */ C1496gu(byte[] bArr, int i) {
        this(bArr, 0, bArr.length);
    }

    public C1496gu(byte[] bArr) {
        this.f6134a = bArr;
    }
}
