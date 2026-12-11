package p008j$.time.format;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.RoundingMode;
import java.util.Objects;
import p008j$.nio.file.C2207k;
import p008j$.time.AbstractC2229c;
import p008j$.time.temporal.C2326t;
import p008j$.time.temporal.InterfaceC2323q;

/* JADX INFO: renamed from: j$.time.format.f */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes2.dex */
public final class C2274f extends C2276h {

    /* JADX INFO: renamed from: g */
    public final boolean f7907g;

    public C2274f(InterfaceC2323q interfaceC2323q) {
        this(interfaceC2323q, 0, 9, true, 0);
        Objects.requireNonNull(interfaceC2323q, "field");
        C2326t c2326tMo6167N = interfaceC2323q.mo6167N();
        if (c2326tMo6167N.f8027a == c2326tMo6167N.f8028b && c2326tMo6167N.f8029c == c2326tMo6167N.f8030d) {
            return;
        }
        C2207k.m5927a(AbstractC2229c.m5997a("Field must have a fixed set of values: ", interfaceC2323q));
        throw null;
    }

    @Override // p008j$.time.format.C2276h, p008j$.time.format.InterfaceC2273e
    /* JADX INFO: renamed from: F */
    public final int mo6074F(C2284p c2284p, CharSequence charSequence, int i) {
        boolean z = c2284p.f7942c;
        DateTimeFormatter dateTimeFormatter = c2284p.f7940a;
        int i2 = (z || mo6076a(c2284p)) ? this.f7913b : 0;
        int i3 = (c2284p.f7942c || mo6076a(c2284p)) ? this.f7914c : 9;
        int length = charSequence.length();
        if (i != length) {
            if (this.f7907g) {
                char cCharAt = charSequence.charAt(i);
                dateTimeFormatter.f7898c.getClass();
                if (cCharAt == '.') {
                    i++;
                } else if (i2 > 0) {
                    return ~i;
                }
            }
            int i4 = i;
            int i5 = i2 + i4;
            if (i5 > length) {
                return ~i4;
            }
            int iMin = Math.min(i3 + i4, length);
            int i6 = 0;
            int i7 = i4;
            while (i7 < iMin) {
                int i8 = i7 + 1;
                char cCharAt2 = charSequence.charAt(i7);
                dateTimeFormatter.f7898c.getClass();
                int i9 = cCharAt2 - '0';
                if (i9 < 0 || i9 > 9) {
                    i9 = -1;
                }
                if (i9 < 0) {
                    if (i8 >= i5) {
                        break;
                    }
                    return ~i4;
                }
                i6 = (i6 * 10) + i9;
                i7 = i8;
            }
            BigDecimal bigDecimalMovePointLeft = new BigDecimal(i6).movePointLeft(i7 - i4);
            C2326t c2326tMo6167N = this.f7912a.mo6167N();
            BigDecimal bigDecimalValueOf = BigDecimal.valueOf(c2326tMo6167N.f8027a);
            return c2284p.m6107f(this.f7912a, bigDecimalMovePointLeft.multiply(BigDecimal.valueOf(c2326tMo6167N.f8030d).subtract(bigDecimalValueOf).add(BigDecimal.ONE)).setScale(0, RoundingMode.FLOOR).add(bigDecimalValueOf).longValueExact(), i4, i7);
        }
        if (i2 > 0) {
            return ~i;
        }
        return i;
    }

    @Override // p008j$.time.format.C2276h
    /* JADX INFO: renamed from: a */
    public final boolean mo6076a(C2284p c2284p) {
        return c2284p.f7942c && this.f7913b == this.f7914c && !this.f7907g;
    }

    @Override // p008j$.time.format.C2276h
    /* JADX INFO: renamed from: b */
    public final C2276h mo6077b() {
        if (this.f7916e == -1) {
            return this;
        }
        return new C2274f(this.f7912a, this.f7913b, this.f7914c, this.f7907g, -1);
    }

    @Override // p008j$.time.format.C2276h
    /* JADX INFO: renamed from: c */
    public final C2276h mo6078c(int i) {
        return new C2274f(this.f7912a, this.f7913b, this.f7914c, this.f7907g, this.f7916e + i);
    }

    @Override // p008j$.time.format.C2276h, p008j$.time.format.InterfaceC2273e
    /* JADX INFO: renamed from: s */
    public final boolean mo6075s(C2286r c2286r, StringBuilder sb) {
        InterfaceC2323q interfaceC2323q = this.f7912a;
        Long lM6109a = c2286r.m6109a(interfaceC2323q);
        if (lM6109a == null) {
            return false;
        }
        C2288t c2288t = c2286r.f7949b.f7898c;
        long jLongValue = lM6109a.longValue();
        C2326t c2326tMo6167N = interfaceC2323q.mo6167N();
        c2326tMo6167N.m6181b(jLongValue, interfaceC2323q);
        BigDecimal bigDecimalValueOf = BigDecimal.valueOf(c2326tMo6167N.f8027a);
        BigDecimal bigDecimalAdd = BigDecimal.valueOf(c2326tMo6167N.f8030d).subtract(bigDecimalValueOf).add(BigDecimal.ONE);
        BigDecimal bigDecimalSubtract = BigDecimal.valueOf(jLongValue).subtract(bigDecimalValueOf);
        RoundingMode roundingMode = RoundingMode.FLOOR;
        BigDecimal bigDecimalDivide = bigDecimalSubtract.divide(bigDecimalAdd, 9, roundingMode);
        BigDecimal bigDecimal = BigDecimal.ZERO;
        if (bigDecimalDivide.compareTo(bigDecimal) != 0) {
            bigDecimal = bigDecimalDivide.signum() == 0 ? new BigDecimal(BigInteger.ZERO, 0) : bigDecimalDivide.stripTrailingZeros();
        }
        int iScale = bigDecimal.scale();
        boolean z = this.f7907g;
        int i = this.f7913b;
        if (iScale != 0) {
            String strSubstring = bigDecimal.setScale(Math.min(Math.max(bigDecimal.scale(), i), this.f7914c), roundingMode).toPlainString().substring(2);
            c2288t.getClass();
            if (z) {
                sb.append('.');
            }
            sb.append(strSubstring);
            return true;
        }
        if (i > 0) {
            if (z) {
                c2288t.getClass();
                sb.append('.');
            }
            for (int i2 = 0; i2 < i; i2++) {
                c2288t.getClass();
                sb.append('0');
            }
        }
        return true;
    }

    @Override // p008j$.time.format.C2276h
    public final String toString() {
        return "Fraction(" + this.f7912a + "," + this.f7913b + "," + this.f7914c + (this.f7907g ? ",DecimalPoint" : "") + ")";
    }

    public C2274f(InterfaceC2323q interfaceC2323q, int i, int i2, boolean z, int i3) {
        super(interfaceC2323q, i, i2, EnumC2291w.NOT_NEGATIVE, i3);
        this.f7907g = z;
    }
}
