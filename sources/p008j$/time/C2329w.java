package p008j$.time;

import androidx.media3.common.C0104C;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Locale;
import p008j$.nio.file.C2207k;
import p008j$.time.chrono.C2258s;
import p008j$.time.chrono.InterfaceC2251l;
import p008j$.time.format.C2283o;
import p008j$.time.format.EnumC2290v;
import p008j$.time.format.EnumC2291w;
import p008j$.time.temporal.AbstractC2324r;
import p008j$.time.temporal.C2325s;
import p008j$.time.temporal.C2326t;
import p008j$.time.temporal.ChronoUnit;
import p008j$.time.temporal.EnumC2307a;
import p008j$.time.temporal.InterfaceC2318l;
import p008j$.time.temporal.InterfaceC2320n;
import p008j$.time.temporal.InterfaceC2323q;
import p008j$.time.temporal.TemporalUnit;

/* JADX INFO: renamed from: j$.time.w */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes2.dex */
public final class C2329w implements InterfaceC2318l, InterfaceC2320n, Comparable, Serializable {

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ int f8035c = 0;
    private static final long serialVersionUID = 4183400860270640070L;

    /* JADX INFO: renamed from: a */
    public final int f8036a;

    /* JADX INFO: renamed from: b */
    public final int f8037b;

    static {
        C2283o c2283o = new C2283o();
        c2283o.m6097h(EnumC2307a.YEAR, 4, 10, EnumC2291w.EXCEEDS_PAD);
        c2283o.m6092c('-');
        c2283o.m6096g(EnumC2307a.MONTH_OF_YEAR, 2);
        c2283o.m6101l(Locale.getDefault(), EnumC2290v.SMART, null);
    }

    public C2329w(int i, int i2) {
        this.f8036a = i;
        this.f8037b = i2;
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    private Object writeReplace() {
        return new C2305s((byte) 12, this);
    }

    @Override // p008j$.time.temporal.InterfaceC2318l
    /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
    public final C2329w mo5949d(long j, TemporalUnit temporalUnit) {
        if (!(temporalUnit instanceof ChronoUnit)) {
            return (C2329w) temporalUnit.mo6165s(this, j);
        }
        switch (AbstractC2328v.f8034b[((ChronoUnit) temporalUnit).ordinal()]) {
            case 1:
                return m6190K(j);
            case 2:
                return m6191N(j);
            case 3:
                return m6191N(Math.multiplyExact(j, 10L));
            case 4:
                return m6191N(Math.multiplyExact(j, 100L));
            case 5:
                return m6191N(Math.multiplyExact(j, 1000L));
            case 6:
                EnumC2307a enumC2307a = EnumC2307a.ERA;
                return mo5948c(Math.addExact(mo5953i(enumC2307a), j), enumC2307a);
            default:
                C2207k.m5930d("Unsupported unit: ", temporalUnit);
                return null;
        }
    }

    /* JADX INFO: renamed from: K */
    public final C2329w m6190K(long j) {
        if (j == 0) {
            return this;
        }
        long j2 = (((long) this.f8036a) * 12) + ((long) (this.f8037b - 1)) + j;
        EnumC2307a enumC2307a = EnumC2307a.YEAR;
        return m6192V(enumC2307a.f8004b.m6180a(Math.floorDiv(j2, 12L), enumC2307a), ((int) Math.floorMod(j2, 12L)) + 1);
    }

    /* JADX INFO: renamed from: N */
    public final C2329w m6191N(long j) {
        if (j == 0) {
            return this;
        }
        EnumC2307a enumC2307a = EnumC2307a.YEAR;
        return m6192V(enumC2307a.f8004b.m6180a(((long) this.f8036a) + j, enumC2307a), this.f8037b);
    }

    /* JADX INFO: renamed from: V */
    public final C2329w m6192V(int i, int i2) {
        return (this.f8036a == i && this.f8037b == i2) ? this : new C2329w(i, i2);
    }

    @Override // p008j$.time.temporal.InterfaceC2318l
    /* JADX INFO: renamed from: a */
    public final InterfaceC2318l mo5946a(long j, TemporalUnit temporalUnit) {
        long j2;
        if (j == Long.MIN_VALUE) {
            this = mo5949d(Long.MAX_VALUE, temporalUnit);
            j2 = 1;
        } else {
            j2 = -j;
        }
        return this.mo5949d(j2, temporalUnit);
    }

    @Override // p008j$.time.temporal.InterfaceC2319m
    /* JADX INFO: renamed from: b */
    public final Object mo5947b(C2331y c2331y) {
        if (c2331y == AbstractC2324r.f8021b) {
            return C2258s.f7872c;
        }
        return c2331y == AbstractC2324r.f8022c ? ChronoUnit.MONTHS : super.mo5947b(c2331y);
    }

    @Override // p008j$.time.temporal.InterfaceC2318l
    /* JADX INFO: renamed from: b0, reason: merged with bridge method [inline-methods] */
    public final C2329w mo5948c(long j, InterfaceC2323q interfaceC2323q) {
        if (!(interfaceC2323q instanceof EnumC2307a)) {
            return (C2329w) interfaceC2323q.mo6169b0(this, j);
        }
        EnumC2307a enumC2307a = (EnumC2307a) interfaceC2323q;
        enumC2307a.m6170d0(j);
        int i = AbstractC2328v.f8033a[enumC2307a.ordinal()];
        if (i == 1) {
            int i2 = (int) j;
            EnumC2307a.MONTH_OF_YEAR.m6170d0(i2);
            return m6192V(this.f8036a, i2);
        }
        if (i == 2) {
            return m6190K(j - m6194s());
        }
        if (i == 3) {
            if (this.f8036a < 1) {
                j = 1 - j;
            }
            int i3 = (int) j;
            EnumC2307a.YEAR.m6170d0(i3);
            return m6192V(i3, this.f8037b);
        }
        if (i == 4) {
            int i4 = (int) j;
            EnumC2307a.YEAR.m6170d0(i4);
            return m6192V(i4, this.f8037b);
        }
        if (i != 5) {
            throw new C2325s(AbstractC2229c.m5997a("Unsupported field: ", interfaceC2323q));
        }
        if (mo5953i(EnumC2307a.ERA) == j) {
            return this;
        }
        int i5 = 1 - this.f8036a;
        EnumC2307a.YEAR.m6170d0(i5);
        return m6192V(i5, this.f8037b);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        C2329w c2329w = (C2329w) obj;
        int i = this.f8036a - c2329w.f8036a;
        return i == 0 ? this.f8037b - c2329w.f8037b : i;
    }

    @Override // p008j$.time.temporal.InterfaceC2320n
    /* JADX INFO: renamed from: e */
    public final InterfaceC2318l mo5950e(InterfaceC2318l interfaceC2318l) {
        if (InterfaceC2251l.m6048r(interfaceC2318l).equals(C2258s.f7872c)) {
            return interfaceC2318l.mo5948c(m6194s(), EnumC2307a.PROLEPTIC_MONTH);
        }
        C2207k.m5933g("Adjustment only supported on ISO date-time");
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2329w) {
            C2329w c2329w = (C2329w) obj;
            if (this.f8036a == c2329w.f8036a && this.f8037b == c2329w.f8037b) {
                return true;
            }
        }
        return false;
    }

    @Override // p008j$.time.temporal.InterfaceC2319m
    /* JADX INFO: renamed from: g */
    public final int mo5951g(InterfaceC2323q interfaceC2323q) {
        return mo5967l(interfaceC2323q).m6180a(mo5953i(interfaceC2323q), interfaceC2323q);
    }

    @Override // p008j$.time.temporal.InterfaceC2319m
    /* JADX INFO: renamed from: h */
    public final boolean mo5952h(InterfaceC2323q interfaceC2323q) {
        if (interfaceC2323q instanceof EnumC2307a) {
            return interfaceC2323q == EnumC2307a.YEAR || interfaceC2323q == EnumC2307a.MONTH_OF_YEAR || interfaceC2323q == EnumC2307a.PROLEPTIC_MONTH || interfaceC2323q == EnumC2307a.YEAR_OF_ERA || interfaceC2323q == EnumC2307a.ERA;
        }
        return interfaceC2323q != null && interfaceC2323q.mo6172s(this);
    }

    public final int hashCode() {
        return (this.f8037b << 27) ^ this.f8036a;
    }

    @Override // p008j$.time.temporal.InterfaceC2319m
    /* JADX INFO: renamed from: i */
    public final long mo5953i(InterfaceC2323q interfaceC2323q) {
        int i;
        if (!(interfaceC2323q instanceof EnumC2307a)) {
            return interfaceC2323q.mo6168V(this);
        }
        int i2 = AbstractC2328v.f8033a[((EnumC2307a) interfaceC2323q).ordinal()];
        if (i2 == 1) {
            i = this.f8037b;
        } else {
            if (i2 == 2) {
                return m6194s();
            }
            if (i2 == 3) {
                int i3 = this.f8036a;
                if (i3 < 1) {
                    i3 = 1 - i3;
                }
                return i3;
            }
            if (i2 != 4) {
                if (i2 == 5) {
                    return this.f8036a < 1 ? 0 : 1;
                }
                throw new C2325s(AbstractC2229c.m5997a("Unsupported field: ", interfaceC2323q));
            }
            i = this.f8036a;
        }
        return i;
    }

    @Override // p008j$.time.temporal.InterfaceC2318l
    /* JADX INFO: renamed from: k */
    public final InterfaceC2318l mo5994m(C2294h c2294h) {
        return (C2329w) c2294h.mo5950e(this);
    }

    @Override // p008j$.time.temporal.InterfaceC2319m
    /* JADX INFO: renamed from: l */
    public final C2326t mo5967l(InterfaceC2323q interfaceC2323q) {
        if (interfaceC2323q == EnumC2307a.YEAR_OF_ERA) {
            return C2326t.m6178f(1L, this.f8036a <= 0 ? C0104C.NANOS_PER_SECOND : 999999999L);
        }
        return super.mo5967l(interfaceC2323q);
    }

    /* JADX INFO: renamed from: s */
    public final long m6194s() {
        return ((((long) this.f8036a) * 12) + ((long) this.f8037b)) - 1;
    }

    public final String toString() {
        int iAbs = Math.abs(this.f8036a);
        StringBuilder sb = new StringBuilder(9);
        int i = this.f8036a;
        if (iAbs >= 1000) {
            sb.append(i);
        } else if (i < 0) {
            sb.append(i - 10000);
            sb.deleteCharAt(1);
        } else {
            sb.append(i + 10000);
            sb.deleteCharAt(0);
        }
        sb.append(this.f8037b < 10 ? "-0" : "-");
        sb.append(this.f8037b);
        return sb.toString();
    }
}
