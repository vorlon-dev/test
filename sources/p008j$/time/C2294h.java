package p008j$.time;

import androidx.media3.common.C0104C;
import io.ktor.sse.ServerSentEventKt;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Objects;
import p008j$.nio.file.C2207k;
import p008j$.time.chrono.C2258s;
import p008j$.time.chrono.EnumC2259t;
import p008j$.time.chrono.InterfaceC2232b;
import p008j$.time.chrono.InterfaceC2238e;
import p008j$.time.chrono.InterfaceC2251l;
import p008j$.time.chrono.InterfaceC2252m;
import p008j$.time.temporal.AbstractC2324r;
import p008j$.time.temporal.C2325s;
import p008j$.time.temporal.C2326t;
import p008j$.time.temporal.ChronoUnit;
import p008j$.time.temporal.EnumC2307a;
import p008j$.time.temporal.InterfaceC2318l;
import p008j$.time.temporal.InterfaceC2319m;
import p008j$.time.temporal.InterfaceC2320n;
import p008j$.time.temporal.InterfaceC2322p;
import p008j$.time.temporal.InterfaceC2323q;
import p008j$.time.temporal.TemporalUnit;

/* JADX INFO: renamed from: j$.time.h */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes2.dex */
public final class C2294h implements InterfaceC2318l, InterfaceC2320n, InterfaceC2232b, Serializable {

    /* JADX INFO: renamed from: d */
    public static final C2294h f7965d = m6121h0(-999999999, 1, 1);

    /* JADX INFO: renamed from: e */
    public static final C2294h f7966e = m6121h0(999999999, 12, 31);
    private static final long serialVersionUID = 2942565459149668126L;

    /* JADX INFO: renamed from: a */
    public final int f7967a;

    /* JADX INFO: renamed from: b */
    public final short f7968b;

    /* JADX INFO: renamed from: c */
    public final short f7969c;

    static {
        m6121h0(1970, 1, 1);
    }

    public C2294h(int i, int i2, int i3) {
        this.f7967a = i;
        this.f7968b = (short) i2;
        this.f7969c = (short) i3;
    }

    /* JADX INFO: renamed from: F */
    public static C2294h m6118F(int i, int i2, int i3) {
        int i4 = 28;
        if (i3 > 28) {
            if (i2 != 2) {
                i4 = (i2 == 4 || i2 == 6 || i2 == 9 || i2 == 11) ? 30 : 31;
            } else {
                C2258s.f7872c.getClass();
                if (C2258s.m6061d0(i)) {
                    i4 = 29;
                }
            }
            if (i3 > i4) {
                if (i3 == 29) {
                    C2207k.m5929c("Invalid date 'February 29' as '", i, "' is not a leap year");
                    return null;
                }
                throw new C2228b("Invalid date '" + EnumC2299m.m6157N(i2).name() + ServerSentEventKt.SPACE + i3 + "'");
            }
        }
        return new C2294h(i, i2, i3);
    }

    /* JADX INFO: renamed from: K */
    public static C2294h m6119K(InterfaceC2319m interfaceC2319m) {
        Objects.requireNonNull(interfaceC2319m, "temporal");
        C2294h c2294h = (C2294h) interfaceC2319m.mo5947b(AbstractC2324r.f8025f);
        if (c2294h != null) {
            return c2294h;
        }
        C2207k.m5932f("Unable to obtain LocalDate from TemporalAccessor: ", interfaceC2319m, " of type ", interfaceC2319m.getClass().getName());
        return null;
    }

    /* JADX INFO: renamed from: g0 */
    public static C2294h m6120g0(C2227a c2227a) {
        Instant instantOfEpochMilli = Instant.ofEpochMilli(System.currentTimeMillis());
        ZoneId zoneId = c2227a.f7825a;
        Objects.requireNonNull(instantOfEpochMilli, "instant");
        Objects.requireNonNull(zoneId, "zone");
        return m6122i0(Math.floorDiv(instantOfEpochMilli.getEpochSecond() + ((long) zoneId.mo5977F().m6208d(instantOfEpochMilli).f7820b), 86400L));
    }

    /* JADX INFO: renamed from: h0 */
    public static C2294h m6121h0(int i, int i2, int i3) {
        EnumC2307a.YEAR.m6170d0(i);
        EnumC2307a.MONTH_OF_YEAR.m6170d0(i2);
        EnumC2307a.DAY_OF_MONTH.m6170d0(i3);
        return m6118F(i, i2, i3);
    }

    /* JADX INFO: renamed from: i0 */
    public static C2294h m6122i0(long j) {
        long j2;
        EnumC2307a.EPOCH_DAY.m6170d0(j);
        long j3 = 719468 + j;
        if (j3 < 0) {
            long j4 = ((j + 719469) / 146097) - 1;
            j2 = j4 * 400;
            j3 += (-j4) * 146097;
        } else {
            j2 = 0;
        }
        long j5 = ((j3 * 400) + 591) / 146097;
        long j6 = j3 - ((j5 / 400) + (((j5 / 4) + (j5 * 365)) - (j5 / 100)));
        if (j6 < 0) {
            j5--;
            j6 = j3 - ((j5 / 400) + (((j5 / 4) + (365 * j5)) - (j5 / 100)));
        }
        int i = (int) j6;
        int i2 = ((i * 5) + 2) / 153;
        int i3 = ((i2 + 2) % 12) + 1;
        int i4 = (i - (((i2 * 306) + 5) / 10)) + 1;
        long j7 = j5 + j2 + ((long) (i2 / 10));
        EnumC2307a enumC2307a = EnumC2307a.YEAR;
        return new C2294h(enumC2307a.f8004b.m6180a(j7, enumC2307a), i3, i4);
    }

    /* JADX INFO: renamed from: j0 */
    public static C2294h m6123j0(int i, int i2) {
        long j = i;
        EnumC2307a.YEAR.m6170d0(j);
        EnumC2307a.DAY_OF_YEAR.m6170d0(i2);
        C2258s.f7872c.getClass();
        boolean zM6061d0 = C2258s.m6061d0(j);
        if (i2 == 366 && !zM6061d0) {
            C2207k.m5929c("Invalid date 'DayOfYear 366' as '", i, "' is not a leap year");
            return null;
        }
        EnumC2299m enumC2299mM6157N = EnumC2299m.m6157N(((i2 - 1) / 31) + 1);
        if (i2 > (enumC2299mM6157N.m6158F(zM6061d0) + enumC2299mM6157N.m6160s(zM6061d0)) - 1) {
            enumC2299mM6157N = EnumC2299m.f7982a[(enumC2299mM6157N.ordinal() + 13) % 12];
        }
        return new C2294h(i, enumC2299mM6157N.getValue(), (i2 - enumC2299mM6157N.m6160s(zM6061d0)) + 1);
    }

    /* JADX INFO: renamed from: p0 */
    public static C2294h m6124p0(int i, int i2, int i3) {
        if (i2 == 2) {
            C2258s.f7872c.getClass();
            i3 = Math.min(i3, C2258s.m6061d0((long) i) ? 29 : 28);
        } else if (i2 == 4 || i2 == 6 || i2 == 9 || i2 == 11) {
            i3 = Math.min(i3, 30);
        }
        return new C2294h(i, i2, i3);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    private Object writeReplace() {
        return new C2305s((byte) 3, this);
    }

    /* JADX INFO: renamed from: N */
    public final int m6125N(InterfaceC2323q interfaceC2323q) {
        switch (AbstractC2293g.f7963a[((EnumC2307a) interfaceC2323q).ordinal()]) {
            case 1:
                return this.f7969c;
            case 2:
                return m6127b0();
            case 3:
                return ((this.f7969c - 1) / 7) + 1;
            case 4:
                int i = this.f7967a;
                return i >= 1 ? i : 1 - i;
            case 5:
                return m6126V().getValue();
            case 6:
                return ((this.f7969c - 1) % 7) + 1;
            case 7:
                return ((m6127b0() - 1) % 7) + 1;
            case 8:
                throw new C2325s("Invalid field 'EpochDay' for get() method, use getLong() instead");
            case 9:
                return ((m6127b0() - 1) / 7) + 1;
            case 10:
                return this.f7968b;
            case 11:
                throw new C2325s("Invalid field 'ProlepticMonth' for get() method, use getLong() instead");
            case 12:
                return this.f7967a;
            case 13:
                return this.f7967a >= 1 ? 1 : 0;
            default:
                throw new C2325s(AbstractC2229c.m5997a("Unsupported field: ", interfaceC2323q));
        }
    }

    @Override // p008j$.time.chrono.InterfaceC2232b
    /* JADX INFO: renamed from: P */
    public final long mo6019P() {
        long j;
        long j2 = this.f7967a;
        long j3 = this.f7968b;
        long j4 = 365 * j2;
        if (j2 >= 0) {
            j = ((j2 + 399) / 400) + (((3 + j2) / 4) - ((99 + j2) / 100)) + j4;
        } else {
            j = j4 - ((j2 / (-400)) + ((j2 / (-4)) - (j2 / (-100))));
        }
        long j5 = (((367 * j3) - 362) / 12) + j + ((long) (this.f7969c - 1));
        if (j3 > 2) {
            j5 = !m6129e0() ? j5 - 2 : j5 - 1;
        }
        return j5 - 719528;
    }

    @Override // p008j$.time.chrono.InterfaceC2232b
    /* JADX INFO: renamed from: Q */
    public final InterfaceC2238e mo6020Q(C2297k c2297k) {
        return LocalDateTime.m5956N(this, c2297k);
    }

    @Override // p008j$.time.chrono.InterfaceC2232b
    /* JADX INFO: renamed from: S */
    public final InterfaceC2252m mo6021S() {
        return this.f7967a >= 1 ? EnumC2259t.f7873CE : EnumC2259t.BCE;
    }

    /* JADX INFO: renamed from: V */
    public final EnumC2266d m6126V() {
        return EnumC2266d.m6069s(((int) Math.floorMod(mo6019P() + 3, 7L)) + 1);
    }

    @Override // p008j$.time.chrono.InterfaceC2232b
    /* JADX INFO: renamed from: X */
    public final InterfaceC2232b mo6022X(InterfaceC2322p interfaceC2322p) {
        if (interfaceC2322p != null) {
            C2304r c2304r = (C2304r) interfaceC2322p;
            return m6133m0((((long) c2304r.f7993a) * 12) + ((long) c2304r.f7994b)).m6132l0(c2304r.f7995c);
        }
        Objects.requireNonNull(interfaceC2322p, "amountToAdd");
        return (C2294h) ((C2304r) interfaceC2322p).mo6040s(this);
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

    @Override // p008j$.time.chrono.InterfaceC2232b, java.lang.Comparable
    /* JADX INFO: renamed from: a0, reason: merged with bridge method [inline-methods] */
    public final int compareTo(InterfaceC2232b interfaceC2232b) {
        return interfaceC2232b instanceof C2294h ? m6138s((C2294h) interfaceC2232b) : super.compareTo(interfaceC2232b);
    }

    @Override // p008j$.time.temporal.InterfaceC2319m
    /* JADX INFO: renamed from: b */
    public final Object mo5947b(C2331y c2331y) {
        return c2331y == AbstractC2324r.f8025f ? this : super.mo5947b(c2331y);
    }

    /* JADX INFO: renamed from: b0 */
    public final int m6127b0() {
        return (EnumC2299m.m6157N(this.f7968b).m6160s(m6129e0()) + this.f7969c) - 1;
    }

    /* JADX INFO: renamed from: d0 */
    public final boolean m6128d0(InterfaceC2232b interfaceC2232b) {
        if (interfaceC2232b instanceof C2294h) {
            return m6138s((C2294h) interfaceC2232b) < 0;
        }
        return mo6019P() < interfaceC2232b.mo6019P();
    }

    /* JADX INFO: renamed from: e0 */
    public final boolean m6129e0() {
        C2258s c2258s = C2258s.f7872c;
        long j = this.f7967a;
        c2258s.getClass();
        return C2258s.m6061d0(j);
    }

    @Override // p008j$.time.chrono.InterfaceC2232b
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2294h) && m6138s((C2294h) obj) == 0;
    }

    @Override // p008j$.time.chrono.InterfaceC2232b
    /* JADX INFO: renamed from: f */
    public final InterfaceC2251l mo6024f() {
        return C2258s.f7872c;
    }

    /* JADX INFO: renamed from: f0 */
    public final int m6130f0() {
        short s = this.f7968b;
        if (s != 2) {
            return (s == 4 || s == 6 || s == 9 || s == 11) ? 30 : 31;
        }
        return m6129e0() ? 29 : 28;
    }

    @Override // p008j$.time.temporal.InterfaceC2319m
    /* JADX INFO: renamed from: g */
    public final int mo5951g(InterfaceC2323q interfaceC2323q) {
        return interfaceC2323q instanceof EnumC2307a ? m6125N(interfaceC2323q) : super.mo5951g(interfaceC2323q);
    }

    @Override // p008j$.time.chrono.InterfaceC2232b
    public final int hashCode() {
        int i = this.f7967a;
        return (i & (-2048)) ^ (((i << 11) + (this.f7968b << 6)) + this.f7969c);
    }

    @Override // p008j$.time.temporal.InterfaceC2319m
    /* JADX INFO: renamed from: i */
    public final long mo5953i(InterfaceC2323q interfaceC2323q) {
        if (!(interfaceC2323q instanceof EnumC2307a)) {
            return interfaceC2323q.mo6168V(this);
        }
        if (interfaceC2323q == EnumC2307a.EPOCH_DAY) {
            return mo6019P();
        }
        return interfaceC2323q == EnumC2307a.PROLEPTIC_MONTH ? ((((long) this.f7967a) * 12) + ((long) this.f7968b)) - 1 : m6125N(interfaceC2323q);
    }

    @Override // p008j$.time.temporal.InterfaceC2318l
    /* JADX INFO: renamed from: k0, reason: merged with bridge method [inline-methods] */
    public final C2294h mo5949d(long j, TemporalUnit temporalUnit) {
        if (!(temporalUnit instanceof ChronoUnit)) {
            return (C2294h) temporalUnit.mo6165s(this, j);
        }
        switch (AbstractC2293g.f7964b[((ChronoUnit) temporalUnit).ordinal()]) {
            case 1:
                return m6132l0(j);
            case 2:
                return m6134n0(j);
            case 3:
                return m6133m0(j);
            case 4:
                return m6135o0(j);
            case 5:
                return m6135o0(Math.multiplyExact(j, 10L));
            case 6:
                return m6135o0(Math.multiplyExact(j, 100L));
            case 7:
                return m6135o0(Math.multiplyExact(j, 1000L));
            case 8:
                EnumC2307a enumC2307a = EnumC2307a.ERA;
                return mo5948c(Math.addExact(mo5953i(enumC2307a), j), enumC2307a);
            default:
                C2207k.m5930d("Unsupported unit: ", temporalUnit);
                return null;
        }
    }

    @Override // p008j$.time.temporal.InterfaceC2319m
    /* JADX INFO: renamed from: l */
    public final C2326t mo5967l(InterfaceC2323q interfaceC2323q) {
        if (!(interfaceC2323q instanceof EnumC2307a)) {
            return interfaceC2323q.mo6166F(this);
        }
        EnumC2307a enumC2307a = (EnumC2307a) interfaceC2323q;
        if (!enumC2307a.isDateBased()) {
            throw new C2325s(AbstractC2229c.m5997a("Unsupported field: ", interfaceC2323q));
        }
        int i = AbstractC2293g.f7963a[enumC2307a.ordinal()];
        if (i == 1) {
            return C2326t.m6178f(1L, m6130f0());
        }
        if (i == 2) {
            return C2326t.m6178f(1L, m6129e0() ? 366 : 365);
        }
        if (i == 3) {
            return C2326t.m6178f(1L, (EnumC2299m.m6157N(this.f7968b) != EnumC2299m.FEBRUARY || m6129e0()) ? 5L : 4L);
        }
        if (i != 4) {
            return enumC2307a.f8004b;
        }
        return this.f7967a <= 0 ? C2326t.m6178f(1L, C0104C.NANOS_PER_SECOND) : C2326t.m6178f(1L, 999999999L);
    }

    /* JADX INFO: renamed from: l0 */
    public final C2294h m6132l0(long j) {
        if (j == 0) {
            return this;
        }
        long j2 = ((long) this.f7969c) + j;
        if (j2 > 0) {
            if (j2 <= 28) {
                return new C2294h(this.f7967a, this.f7968b, (int) j2);
            }
            if (j2 <= 59) {
                long jM6130f0 = m6130f0();
                if (j2 <= jM6130f0) {
                    return new C2294h(this.f7967a, this.f7968b, (int) j2);
                }
                short s = this.f7968b;
                if (s < 12) {
                    return new C2294h(this.f7967a, s + 1, (int) (j2 - jM6130f0));
                }
                EnumC2307a.YEAR.m6170d0(this.f7967a + 1);
                return new C2294h(this.f7967a + 1, 1, (int) (j2 - jM6130f0));
            }
        }
        return m6122i0(Math.addExact(mo6019P(), j));
    }

    /* JADX INFO: renamed from: m0 */
    public final C2294h m6133m0(long j) {
        if (j == 0) {
            return this;
        }
        long j2 = (((long) this.f7967a) * 12) + ((long) (this.f7968b - 1)) + j;
        EnumC2307a enumC2307a = EnumC2307a.YEAR;
        return m6124p0(enumC2307a.f8004b.m6180a(Math.floorDiv(j2, 12L), enumC2307a), ((int) Math.floorMod(j2, 12L)) + 1, this.f7969c);
    }

    /* JADX INFO: renamed from: n0 */
    public final C2294h m6134n0(long j) {
        return m6132l0(Math.multiplyExact(j, 7L));
    }

    /* JADX INFO: renamed from: o0 */
    public final C2294h m6135o0(long j) {
        if (j == 0) {
            return this;
        }
        EnumC2307a enumC2307a = EnumC2307a.YEAR;
        return m6124p0(enumC2307a.f8004b.m6180a(((long) this.f7967a) + j, enumC2307a), this.f7968b, this.f7969c);
    }

    @Override // p008j$.time.temporal.InterfaceC2318l
    /* JADX INFO: renamed from: q0, reason: merged with bridge method [inline-methods] */
    public final C2294h mo5948c(long j, InterfaceC2323q interfaceC2323q) {
        if (!(interfaceC2323q instanceof EnumC2307a)) {
            return (C2294h) interfaceC2323q.mo6169b0(this, j);
        }
        EnumC2307a enumC2307a = (EnumC2307a) interfaceC2323q;
        enumC2307a.m6170d0(j);
        switch (AbstractC2293g.f7963a[enumC2307a.ordinal()]) {
            case 1:
                int i = (int) j;
                if (this.f7969c != i) {
                    return m6121h0(this.f7967a, this.f7968b, i);
                }
                return this;
            case 2:
                int i2 = (int) j;
                if (m6127b0() != i2) {
                    return m6123j0(this.f7967a, i2);
                }
                return this;
            case 3:
                return m6134n0(j - mo5953i(EnumC2307a.ALIGNED_WEEK_OF_MONTH));
            case 4:
                if (this.f7967a < 1) {
                    j = 1 - j;
                }
                return m6139s0((int) j);
            case 5:
                return m6132l0(j - ((long) m6126V().getValue()));
            case 6:
                return m6132l0(j - mo5953i(EnumC2307a.ALIGNED_DAY_OF_WEEK_IN_MONTH));
            case 7:
                return m6132l0(j - mo5953i(EnumC2307a.ALIGNED_DAY_OF_WEEK_IN_YEAR));
            case 8:
                return m6122i0(j);
            case 9:
                return m6134n0(j - mo5953i(EnumC2307a.ALIGNED_WEEK_OF_YEAR));
            case 10:
                int i3 = (int) j;
                if (this.f7968b != i3) {
                    EnumC2307a.MONTH_OF_YEAR.m6170d0(i3);
                    return m6124p0(this.f7967a, i3, this.f7969c);
                }
                return this;
            case 11:
                return m6133m0(j - (((((long) this.f7967a) * 12) + ((long) this.f7968b)) - 1));
            case 12:
                return m6139s0((int) j);
            case 13:
                if (mo5953i(EnumC2307a.ERA) != j) {
                    return m6139s0(1 - this.f7967a);
                }
                return this;
            default:
                throw new C2325s(AbstractC2229c.m5997a("Unsupported field: ", interfaceC2323q));
        }
    }

    @Override // p008j$.time.chrono.InterfaceC2232b
    /* JADX INFO: renamed from: r0, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public final C2294h mo5994m(InterfaceC2320n interfaceC2320n) {
        return interfaceC2320n instanceof C2294h ? (C2294h) interfaceC2320n : (C2294h) interfaceC2320n.mo5950e(this);
    }

    /* JADX INFO: renamed from: s */
    public final int m6138s(C2294h c2294h) {
        int i = this.f7967a - c2294h.f7967a;
        return (i == 0 && (i = this.f7968b - c2294h.f7968b) == 0) ? this.f7969c - c2294h.f7969c : i;
    }

    /* JADX INFO: renamed from: s0 */
    public final C2294h m6139s0(int i) {
        if (this.f7967a == i) {
            return this;
        }
        EnumC2307a.YEAR.m6170d0(i);
        return m6124p0(i, this.f7968b, this.f7969c);
    }

    @Override // p008j$.time.chrono.InterfaceC2232b
    public final String toString() {
        int i = this.f7967a;
        short s = this.f7968b;
        short s2 = this.f7969c;
        int iAbs = Math.abs(i);
        StringBuilder sb = new StringBuilder(10);
        if (iAbs >= 1000) {
            if (i > 9999) {
                sb.append('+');
            }
            sb.append(i);
        } else if (i < 0) {
            sb.append(i - 10000);
            sb.deleteCharAt(1);
        } else {
            sb.append(i + 10000);
            sb.deleteCharAt(0);
        }
        sb.append(s < 10 ? "-0" : "-");
        sb.append((int) s);
        sb.append(s2 < 10 ? "-0" : "-");
        sb.append((int) s2);
        return sb.toString();
    }
}
