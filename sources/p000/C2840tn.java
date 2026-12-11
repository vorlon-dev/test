package p000;

import java.io.IOException;
import java.math.RoundingMode;
import java.util.Objects;

/* JADX INFO: renamed from: tn */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public class C2840tn {

    /* JADX INFO: renamed from: e */
    public static final C2752rn f16285e = new C2752rn("base64()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/");

    /* JADX INFO: renamed from: f */
    public static final C2752rn f16286f = new C2752rn("base64Url()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-_");

    /* JADX INFO: renamed from: g */
    public static final C2709qn f16287g;

    /* JADX INFO: renamed from: a */
    public final C2666pn f16288a;

    /* JADX INFO: renamed from: b */
    public final Character f16289b;

    /* JADX INFO: renamed from: c */
    public volatile C2840tn f16290c;

    /* JADX INFO: renamed from: d */
    public volatile C2840tn f16291d;

    static {
        new C2840tn("base32()", "ABCDEFGHIJKLMNOPQRSTUVWXYZ234567");
        new C2840tn("base32Hex()", "0123456789ABCDEFGHIJKLMNOPQRSTUV");
        f16287g = new C2709qn(new C2666pn("base16()", "0123456789ABCDEF".toCharArray()));
    }

    /* JADX WARN: Code duplicated, block: B:9:0x001a  */
    public C2840tn(C2666pn c2666pn, Character ch) {
        boolean z;
        c2666pn.getClass();
        this.f16288a = c2666pn;
        if (ch != null) {
            char cCharValue = ch.charValue();
            byte[] bArr = c2666pn.f13543g;
            if (cCharValue >= bArr.length || bArr[cCharValue] == -1) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = true;
        }
        jd1.m6437l(ch, "Padding character %s was already in alphabet", z);
        this.f16289b = ch;
    }

    /* JADX INFO: renamed from: a */
    public final byte[] m10071a(String str) {
        try {
            CharSequence charSequenceM10074f = m10074f(str);
            int length = (int) (((((long) this.f16288a.f13540d) * ((long) charSequenceM10074f.length())) + 7) / 8);
            byte[] bArr = new byte[length];
            int iMo9300b = mo9300b(bArr, charSequenceM10074f);
            if (iMo9300b == length) {
                return bArr;
            }
            byte[] bArr2 = new byte[iMo9300b];
            System.arraycopy(bArr, 0, bArr2, 0, iMo9300b);
            return bArr2;
        } catch (C2800sn e) {
            throw new IllegalArgumentException(e);
        }
    }

    /* JADX INFO: renamed from: b */
    public int mo9300b(byte[] bArr, CharSequence charSequence) throws C2800sn {
        CharSequence charSequenceM10074f = m10074f(charSequence);
        int length = charSequenceM10074f.length();
        C2666pn c2666pn = this.f16288a;
        boolean[] zArr = c2666pn.f13544h;
        int i = c2666pn.f13540d;
        int i2 = c2666pn.f13541e;
        if (!zArr[length % i2]) {
            throw new C2800sn("Invalid input length " + charSequenceM10074f.length());
        }
        int i3 = 0;
        for (int i4 = 0; i4 < charSequenceM10074f.length(); i4 += i2) {
            long jM8918a = 0;
            int i5 = 0;
            for (int i6 = 0; i6 < i2; i6++) {
                jM8918a <<= i;
                if (i4 + i6 < charSequenceM10074f.length()) {
                    jM8918a |= (long) c2666pn.m8918a(charSequenceM10074f.charAt(i5 + i4));
                    i5++;
                }
            }
            int i7 = c2666pn.f13542f;
            int i8 = (i7 * 8) - (i5 * i);
            int i9 = (i7 - 1) * 8;
            while (i9 >= i8) {
                bArr[i3] = (byte) ((jM8918a >>> i9) & 255);
                i9 -= 8;
                i3++;
            }
        }
        return i3;
    }

    /* JADX INFO: renamed from: c */
    public final String m10072c(byte[] bArr) {
        int length = bArr.length;
        jd1.m6451w(0, length, bArr.length);
        C2666pn c2666pn = this.f16288a;
        int i = c2666pn.f13541e;
        int i2 = c2666pn.f13542f;
        RoundingMode roundingMode = RoundingMode.CEILING;
        StringBuilder sb = new StringBuilder(ym4.m11696k(length, i2) * i);
        try {
            mo9301e(sb, bArr, length);
            return sb.toString();
        } catch (IOException e) {
            C0522cg.m1948h(e);
            return null;
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m10073d(StringBuilder sb, byte[] bArr, int i, int i2) {
        jd1.m6451w(i, i + i2, bArr.length);
        C2666pn c2666pn = this.f16288a;
        int i3 = c2666pn.f13542f;
        int i4 = c2666pn.f13540d;
        int i5 = 0;
        jd1.m6441n(i2 <= i3);
        long j = 0;
        for (int i6 = 0; i6 < i2; i6++) {
            j = (j | ((long) (bArr[i + i6] & 255))) << 8;
        }
        int i7 = ((i2 + 1) * 8) - i4;
        while (i5 < i2 * 8) {
            sb.append(c2666pn.f13538b[((int) (j >>> (i7 - i5))) & c2666pn.f13539c]);
            i5 += i4;
        }
        Character ch = this.f16289b;
        if (ch != null) {
            while (i5 < c2666pn.f13542f * 8) {
                sb.append(ch.charValue());
                i5 += i4;
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public void mo9301e(StringBuilder sb, byte[] bArr, int i) {
        int i2 = 0;
        jd1.m6451w(0, i, bArr.length);
        while (i2 < i) {
            C2666pn c2666pn = this.f16288a;
            m10073d(sb, bArr, i2, Math.min(c2666pn.f13542f, i - i2));
            i2 += c2666pn.f13542f;
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C2840tn) {
            C2840tn c2840tn = (C2840tn) obj;
            if (this.f16288a.equals(c2840tn.f16288a) && Objects.equals(this.f16289b, c2840tn.f16289b)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public final CharSequence m10074f(CharSequence charSequence) {
        charSequence.getClass();
        Character ch = this.f16289b;
        if (ch == null) {
            return charSequence;
        }
        char cCharValue = ch.charValue();
        int length = charSequence.length() - 1;
        while (length >= 0 && charSequence.charAt(length) == cCharValue) {
            length--;
        }
        return charSequence.subSequence(0, length + 1);
    }

    public final int hashCode() {
        return Objects.hashCode(this.f16289b) ^ this.f16288a.hashCode();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BaseEncoding.");
        C2666pn c2666pn = this.f16288a;
        sb.append(c2666pn);
        if (8 % c2666pn.f13540d != 0) {
            Character ch = this.f16289b;
            if (ch == null) {
                sb.append(".omitPadding()");
            } else {
                sb.append(".withPadChar('");
                sb.append(ch);
                sb.append("')");
            }
        }
        return sb.toString();
    }

    public C2840tn(String str, String str2) {
        this(new C2666pn(str, str2.toCharArray()), (Character) '=');
    }
}
