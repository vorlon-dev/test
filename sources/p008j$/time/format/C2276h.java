package p008j$.time.format;

import androidx.media3.common.C0104C;
import androidx.media3.exoplayer.audio.SilenceSkippingAudioProcessor;
import java.math.BigInteger;
import p008j$.time.C2228b;
import p008j$.time.temporal.InterfaceC2323q;

/* JADX INFO: renamed from: j$.time.format.h */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes2.dex */
public class C2276h implements InterfaceC2273e {

    /* JADX INFO: renamed from: f */
    public static final long[] f7911f = {0, 10, 100, 1000, 10000, SilenceSkippingAudioProcessor.DEFAULT_MINIMUM_SILENCE_DURATION_US, 1000000, 10000000, 100000000, C0104C.NANOS_PER_SECOND, 10000000000L};

    /* JADX INFO: renamed from: a */
    public final InterfaceC2323q f7912a;

    /* JADX INFO: renamed from: b */
    public final int f7913b;

    /* JADX INFO: renamed from: c */
    public final int f7914c;

    /* JADX INFO: renamed from: d */
    public final EnumC2291w f7915d;

    /* JADX INFO: renamed from: e */
    public final int f7916e;

    public C2276h(InterfaceC2323q interfaceC2323q, int i, int i2, EnumC2291w enumC2291w) {
        this.f7912a = interfaceC2323q;
        this.f7913b = i;
        this.f7914c = i2;
        this.f7915d = enumC2291w;
        this.f7916e = 0;
    }

    @Override // p008j$.time.format.InterfaceC2273e
    /* JADX INFO: renamed from: F */
    public int mo6074F(C2284p c2284p, CharSequence charSequence, int i) {
        int i2;
        boolean z;
        boolean z2;
        BigInteger bigIntegerAdd;
        boolean z3;
        boolean z4;
        int i3;
        long j;
        int i4;
        int length = charSequence.length();
        if (i == length) {
            return ~i;
        }
        char cCharAt = charSequence.charAt(i);
        DateTimeFormatter dateTimeFormatter = c2284p.f7940a;
        dateTimeFormatter.f7898c.getClass();
        int i5 = this.f7914c;
        EnumC2291w enumC2291w = this.f7915d;
        int i6 = this.f7913b;
        int i7 = 0;
        boolean z5 = true;
        if (cCharAt == '+') {
            boolean z6 = c2284p.f7942c;
            boolean z7 = i6 == i5;
            int iOrdinal = enumC2291w.ordinal();
            if (iOrdinal == 0 ? z6 : !(iOrdinal == 1 || iOrdinal == 4 || (!z6 && !z7))) {
                return ~i;
            }
            i2 = i + 1;
            z = false;
            z2 = true;
        } else {
            dateTimeFormatter.f7898c.getClass();
            if (cCharAt == '-') {
                boolean z8 = c2284p.f7942c;
                boolean z9 = i6 == i5;
                int iOrdinal2 = enumC2291w.ordinal();
                if (iOrdinal2 != 0 && iOrdinal2 != 1 && iOrdinal2 != 4 && (z8 || z9)) {
                    return ~i;
                }
                i2 = i + 1;
                z2 = false;
                z = true;
            } else {
                if (enumC2291w == EnumC2291w.ALWAYS && c2284p.f7942c) {
                    return ~i;
                }
                i2 = i;
                z = false;
                z2 = false;
            }
        }
        int i8 = (c2284p.f7942c || mo6076a(c2284p)) ? i6 : 1;
        int i9 = i2 + i8;
        if (i9 > length) {
            return ~i2;
        }
        if (!c2284p.f7942c && !mo6076a(c2284p)) {
            i5 = 9;
        }
        int i10 = this.f7916e;
        int iMax = Math.max(i10, 0) + i5;
        while (true) {
            bigIntegerAdd = null;
            if (i7 >= 2) {
                z3 = z;
                z4 = z2;
                i3 = i2;
                j = 0;
                break;
            }
            int iMin = Math.min(i2 + iMax, length);
            boolean z10 = z5;
            long j2 = 0;
            int i11 = i2;
            while (true) {
                if (i11 >= iMin) {
                    z3 = z;
                    i4 = length;
                    break;
                }
                int i12 = i11 + 1;
                char cCharAt2 = charSequence.charAt(i11);
                z3 = z;
                dateTimeFormatter.f7898c.getClass();
                int i13 = cCharAt2 - '0';
                i4 = length;
                if (i13 < 0 || i13 > 9) {
                    i13 = -1;
                }
                if (i13 < 0) {
                    if (i11 >= i9) {
                        break;
                    }
                    return ~i2;
                }
                if (i12 - i2 > 18) {
                    if (bigIntegerAdd == null) {
                        bigIntegerAdd = BigInteger.valueOf(j2);
                    }
                    bigIntegerAdd = bigIntegerAdd.multiply(BigInteger.TEN).add(BigInteger.valueOf(i13));
                } else {
                    j2 = (j2 * 10) + ((long) i13);
                }
                i11 = i12;
                length = i4;
                z = z3;
                dateTimeFormatter = dateTimeFormatter;
                z2 = z2;
            }
            DateTimeFormatter dateTimeFormatter2 = dateTimeFormatter;
            z4 = z2;
            if (i10 <= 0 || i7 != 0) {
                i3 = i11;
                j = j2;
                break;
            }
            int iMax2 = Math.max(i8, (i11 - i2) - i10);
            i7++;
            z5 = z10;
            length = i4;
            dateTimeFormatter = dateTimeFormatter2;
            z2 = z4;
            iMax = iMax2;
            z = z3;
        }
        BigInteger bigIntegerDivide = bigIntegerAdd;
        if (z3) {
            if (bigIntegerDivide != null) {
                if (bigIntegerDivide.equals(BigInteger.ZERO) && c2284p.f7942c) {
                    return ~(i2 - 1);
                }
                bigIntegerDivide = bigIntegerDivide.negate();
            } else {
                if (j == 0 && c2284p.f7942c) {
                    return ~(i2 - 1);
                }
                j = -j;
            }
        } else if (enumC2291w == EnumC2291w.EXCEEDS_PAD && c2284p.f7942c) {
            int i14 = i3 - i2;
            if (z4) {
                if (i14 <= i6) {
                    return ~(i2 - 1);
                }
            } else if (i14 > i6) {
                return ~i2;
            }
        }
        if (bigIntegerDivide == null) {
            return c2284p.m6107f(this.f7912a, j, i2, i3);
        }
        if (bigIntegerDivide.bitLength() > 63) {
            bigIntegerDivide = bigIntegerDivide.divide(BigInteger.TEN);
            i3--;
        }
        return c2284p.m6107f(this.f7912a, bigIntegerDivide.longValue(), i2, i3);
    }

    /* JADX INFO: renamed from: a */
    public boolean mo6076a(C2284p c2284p) {
        int i = this.f7916e;
        if (i != -1) {
            return i > 0 && this.f7913b == this.f7914c && this.f7915d == EnumC2291w.NOT_NEGATIVE;
        }
        return true;
    }

    /* JADX INFO: renamed from: b */
    public C2276h mo6077b() {
        if (this.f7916e == -1) {
            return this;
        }
        return new C2276h(this.f7912a, this.f7913b, this.f7914c, this.f7915d, -1);
    }

    /* JADX INFO: renamed from: c */
    public C2276h mo6078c(int i) {
        return new C2276h(this.f7912a, this.f7913b, this.f7914c, this.f7915d, this.f7916e + i);
    }

    @Override // p008j$.time.format.InterfaceC2273e
    /* JADX INFO: renamed from: s */
    public boolean mo6075s(C2286r c2286r, StringBuilder sb) {
        InterfaceC2323q interfaceC2323q = this.f7912a;
        Long lM6109a = c2286r.m6109a(interfaceC2323q);
        if (lM6109a == null) {
            return false;
        }
        long jLongValue = lM6109a.longValue();
        C2288t c2288t = c2286r.f7949b.f7898c;
        String string = jLongValue == Long.MIN_VALUE ? "9223372036854775808" : Long.toString(Math.abs(jLongValue));
        int length = string.length();
        int i = this.f7914c;
        if (length > i) {
            throw new C2228b("Field " + interfaceC2323q + " cannot be printed as the value " + jLongValue + " exceeds the maximum print width of " + i);
        }
        c2288t.getClass();
        int i2 = this.f7913b;
        EnumC2291w enumC2291w = this.f7915d;
        if (jLongValue >= 0) {
            int i3 = AbstractC2270b.f7903a[enumC2291w.ordinal()];
            if (i3 != 1) {
                if (i3 == 2) {
                    sb.append('+');
                }
            } else if (i2 < 19 && jLongValue >= f7911f[i2]) {
                sb.append('+');
            }
        } else {
            int i4 = AbstractC2270b.f7903a[enumC2291w.ordinal()];
            if (i4 == 1 || i4 == 2 || i4 == 3) {
                sb.append('-');
            } else if (i4 == 4) {
                throw new C2228b("Field " + interfaceC2323q + " cannot be printed as the value " + jLongValue + " cannot be negative according to the SignStyle");
            }
        }
        for (int i5 = 0; i5 < i2 - string.length(); i5++) {
            sb.append('0');
        }
        sb.append(string);
        return true;
    }

    public String toString() {
        int i = this.f7914c;
        InterfaceC2323q interfaceC2323q = this.f7912a;
        EnumC2291w enumC2291w = this.f7915d;
        int i2 = this.f7913b;
        if (i2 == 1 && i == 19 && enumC2291w == EnumC2291w.NORMAL) {
            return "Value(" + interfaceC2323q + ")";
        }
        if (i2 == i && enumC2291w == EnumC2291w.NOT_NEGATIVE) {
            return "Value(" + interfaceC2323q + "," + i2 + ")";
        }
        return "Value(" + interfaceC2323q + "," + i2 + "," + i + "," + enumC2291w + ")";
    }

    public C2276h(InterfaceC2323q interfaceC2323q, int i, int i2, EnumC2291w enumC2291w, int i3) {
        this.f7912a = interfaceC2323q;
        this.f7913b = i;
        this.f7914c = i2;
        this.f7915d = enumC2291w;
        this.f7916e = i3;
    }
}
