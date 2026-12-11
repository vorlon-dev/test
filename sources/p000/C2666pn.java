package p000;

import java.math.RoundingMode;
import java.util.Arrays;

/* JADX INFO: renamed from: pn */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C2666pn {

    /* JADX INFO: renamed from: a */
    public final String f13537a;

    /* JADX INFO: renamed from: b */
    public final char[] f13538b;

    /* JADX INFO: renamed from: c */
    public final int f13539c;

    /* JADX INFO: renamed from: d */
    public final int f13540d;

    /* JADX INFO: renamed from: e */
    public final int f13541e;

    /* JADX INFO: renamed from: f */
    public final int f13542f;

    /* JADX INFO: renamed from: g */
    public final byte[] f13543g;

    /* JADX INFO: renamed from: h */
    public final boolean[] f13544h;

    /* JADX INFO: renamed from: i */
    public final boolean f13545i;

    public C2666pn(String str, char[] cArr, byte[] bArr, boolean z) {
        this.f13537a = str;
        cArr.getClass();
        this.f13538b = cArr;
        try {
            int length = cArr.length;
            RoundingMode roundingMode = RoundingMode.UNNECESSARY;
            int iM11706u = ym4.m11706u(length);
            this.f13540d = iM11706u;
            int iNumberOfTrailingZeros = Integer.numberOfTrailingZeros(iM11706u);
            int i = 1 << (3 - iNumberOfTrailingZeros);
            this.f13541e = i;
            this.f13542f = iM11706u >> iNumberOfTrailingZeros;
            this.f13539c = cArr.length - 1;
            this.f13543g = bArr;
            boolean[] zArr = new boolean[i];
            for (int i2 = 0; i2 < this.f13542f; i2++) {
                int i3 = this.f13540d;
                RoundingMode roundingMode2 = RoundingMode.CEILING;
                zArr[ym4.m11696k(i2 * 8, i3)] = true;
            }
            this.f13544h = zArr;
            this.f13545i = z;
        } catch (ArithmeticException e) {
            throw new IllegalArgumentException("Illegal alphabet length " + cArr.length, e);
        }
    }

    /* JADX INFO: renamed from: a */
    public final int m8918a(char c) throws C2800sn {
        if (c > 127) {
            throw new C2800sn("Unrecognized character: 0x" + Integer.toHexString(c));
        }
        byte b = this.f13543g[c];
        if (b != -1) {
            return b;
        }
        if (c > ' ' && c != 127) {
            throw new C2800sn("Unrecognized character: " + c);
        }
        throw new C2800sn("Unrecognized character: 0x" + Integer.toHexString(c));
    }

    /* JADX INFO: renamed from: b */
    public final C2666pn m8919b() {
        if (this.f13545i) {
            return this;
        }
        byte[] bArr = this.f13543g;
        byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
        int i = 65;
        while (true) {
            if (i > 90) {
                return new C2666pn(vc4.m10665r(new StringBuilder(), this.f13537a, ".ignoreCase()"), this.f13538b, bArrCopyOf, true);
            }
            int i2 = i | 32;
            byte b = bArr[i];
            byte b2 = bArr[i2];
            if (b == -1) {
                bArrCopyOf[i] = b2;
            } else {
                boolean z = b2 == -1;
                char c = (char) i;
                char c2 = (char) i2;
                if (!z) {
                    C0522cg.m1953m(AbstractC3062yw.m11787p("Can't ignoreCase() since '%s' and '%s' encode different values", Character.valueOf(c), Character.valueOf(c2)));
                    return null;
                }
                bArrCopyOf[i2] = b;
            }
            i++;
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C2666pn)) {
            return false;
        }
        C2666pn c2666pn = (C2666pn) obj;
        return this.f13545i == c2666pn.f13545i && Arrays.equals(this.f13538b, c2666pn.f13538b);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f13538b) + (this.f13545i ? 1231 : 1237);
    }

    public final String toString() {
        return this.f13537a;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C2666pn(String str, char[] cArr) {
        byte[] bArr = new byte[128];
        Arrays.fill(bArr, (byte) -1);
        for (int i = 0; i < cArr.length; i++) {
            char c = cArr[i];
            if (c < 128) {
                if (bArr[c] == -1) {
                    bArr[c] = (byte) i;
                } else {
                    C0522cg.m1952l(AbstractC3062yw.m11787p("Duplicate character: %s", Character.valueOf(c)));
                    throw null;
                }
            } else {
                C0522cg.m1952l(AbstractC3062yw.m11787p("Non-ASCII character: %s", Character.valueOf(c)));
                throw null;
            }
        }
        this(str, cArr, bArr, false);
    }
}
