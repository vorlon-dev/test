package p008j$.time;

import androidx.media3.common.C0104C;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Objects;
import p008j$.time.chrono.ChronoZonedDateTime;
import p008j$.time.chrono.InterfaceC2232b;
import p008j$.time.chrono.InterfaceC2238e;
import p008j$.time.format.DateTimeFormatter;
import p008j$.time.temporal.AbstractC2324r;
import p008j$.time.temporal.C2326t;
import p008j$.time.temporal.ChronoUnit;
import p008j$.time.temporal.EnumC2307a;
import p008j$.time.temporal.InterfaceC2318l;
import p008j$.time.temporal.InterfaceC2319m;
import p008j$.time.temporal.InterfaceC2320n;
import p008j$.time.temporal.InterfaceC2323q;
import p008j$.time.temporal.TemporalUnit;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes2.dex */
public final class LocalDateTime implements InterfaceC2318l, InterfaceC2320n, InterfaceC2238e, Serializable {

    /* JADX INFO: renamed from: c */
    public static final LocalDateTime f7808c = m5956N(C2294h.f7965d, C2297k.f7973e);

    /* JADX INFO: renamed from: d */
    public static final LocalDateTime f7809d = m5956N(C2294h.f7966e, C2297k.f7974f);
    private static final long serialVersionUID = 6207766400415563566L;

    /* JADX INFO: renamed from: a */
    public final C2294h f7810a;

    /* JADX INFO: renamed from: b */
    public final C2297k f7811b;

    public LocalDateTime(C2294h c2294h, C2297k c2297k) {
        this.f7810a = c2294h;
        this.f7811b = c2297k;
    }

    /* JADX INFO: renamed from: F */
    public static LocalDateTime m5955F(InterfaceC2319m interfaceC2319m) {
        if (interfaceC2319m instanceof LocalDateTime) {
            return (LocalDateTime) interfaceC2319m;
        }
        if (interfaceC2319m instanceof ZonedDateTime) {
            return ((ZonedDateTime) interfaceC2319m).f7822a;
        }
        if (interfaceC2319m instanceof OffsetDateTime) {
            return ((OffsetDateTime) interfaceC2319m).toLocalDateTime();
        }
        try {
            return new LocalDateTime(C2294h.m6119K(interfaceC2319m), C2297k.m6141K(interfaceC2319m));
        } catch (C2228b e) {
            throw new C2228b("Unable to obtain LocalDateTime from TemporalAccessor: " + interfaceC2319m + " of type " + interfaceC2319m.getClass().getName(), e);
        }
    }

    /* JADX INFO: renamed from: N */
    public static LocalDateTime m5956N(C2294h c2294h, C2297k c2297k) {
        Objects.requireNonNull(c2294h, "date");
        Objects.requireNonNull(c2297k, "time");
        return new LocalDateTime(c2294h, c2297k);
    }

    /* JADX INFO: renamed from: V */
    public static LocalDateTime m5957V(long j, int i, ZoneOffset zoneOffset) {
        Objects.requireNonNull(zoneOffset, "offset");
        long j2 = i;
        EnumC2307a.NANO_OF_SECOND.m6170d0(j2);
        long j3 = j + ((long) zoneOffset.f7820b);
        return new LocalDateTime(C2294h.m6122i0(Math.floorDiv(j3, 86400L)), C2297k.m6143b0((((long) ((int) Math.floorMod(j3, 86400L))) * C0104C.NANOS_PER_SECOND) + j2));
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    private Object writeReplace() {
        return new C2305s((byte) 5, this);
    }

    @Override // p008j$.time.chrono.InterfaceC2238e
    /* JADX INFO: renamed from: J */
    public final ChronoZonedDateTime mo5958J(ZoneId zoneId) {
        return ZonedDateTime.m5985F(this, zoneId, null);
    }

    /* JADX INFO: renamed from: K */
    public final boolean m5959K(InterfaceC2238e interfaceC2238e) {
        if (interfaceC2238e instanceof LocalDateTime) {
            return m5969s((LocalDateTime) interfaceC2238e) < 0;
        }
        long jMo6019P = this.f7810a.mo6019P();
        long jMo6019P2 = interfaceC2238e.mo5968n().mo6019P();
        if (jMo6019P >= jMo6019P2) {
            return jMo6019P == jMo6019P2 && this.f7811b.m6151j0() < interfaceC2238e.mo5966j().m6151j0();
        }
        return true;
    }

    @Override // p008j$.time.chrono.InterfaceC2238e, java.lang.Comparable
    /* JADX INFO: renamed from: U, reason: merged with bridge method [inline-methods] */
    public final int compareTo(InterfaceC2238e interfaceC2238e) {
        return interfaceC2238e instanceof LocalDateTime ? m5969s((LocalDateTime) interfaceC2238e) : super.compareTo(interfaceC2238e);
    }

    @Override // p008j$.time.temporal.InterfaceC2318l
    /* JADX INFO: renamed from: a */
    public final InterfaceC2238e mo5946a(long j, TemporalUnit temporalUnit) {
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
        return c2331y == AbstractC2324r.f8025f ? this.f7810a : super.mo5947b(c2331y);
    }

    @Override // p008j$.time.temporal.InterfaceC2318l
    /* JADX INFO: renamed from: b0, reason: merged with bridge method [inline-methods] */
    public final LocalDateTime mo5949d(long j, TemporalUnit temporalUnit) {
        if (!(temporalUnit instanceof ChronoUnit)) {
            return (LocalDateTime) temporalUnit.mo6165s(this, j);
        }
        switch (AbstractC2295i.f7970a[((ChronoUnit) temporalUnit).ordinal()]) {
            case 1:
                return m5963e0(this.f7810a, 0L, 0L, 0L, j);
            case 2:
                LocalDateTime localDateTimeM5965g0 = m5965g0(this.f7810a.m6132l0(j / 86400000000L), this.f7811b);
                return localDateTimeM5965g0.m5963e0(localDateTimeM5965g0.f7810a, 0L, 0L, 0L, (j % 86400000000L) * 1000);
            case 3:
                LocalDateTime localDateTimeM5965g1 = m5965g0(this.f7810a.m6132l0(j / 86400000), this.f7811b);
                return localDateTimeM5965g1.m5963e0(localDateTimeM5965g1.f7810a, 0L, 0L, 0L, (j % 86400000) * 1000000);
            case 4:
                return m5962d0(j);
            case 5:
                return m5963e0(this.f7810a, 0L, j, 0L, 0L);
            case 6:
                return m5963e0(this.f7810a, j, 0L, 0L, 0L);
            case 7:
                LocalDateTime localDateTimeM5965g2 = m5965g0(this.f7810a.m6132l0(j / 256), this.f7811b);
                return localDateTimeM5965g2.m5963e0(localDateTimeM5965g2.f7810a, (j % 256) * 12, 0L, 0L, 0L);
            default:
                return m5965g0(this.f7810a.mo5949d(j, temporalUnit), this.f7811b);
        }
    }

    /* JADX INFO: renamed from: d0 */
    public final LocalDateTime m5962d0(long j) {
        return m5963e0(this.f7810a, 0L, 0L, j, 0L);
    }

    /* JADX INFO: renamed from: e0 */
    public final LocalDateTime m5963e0(C2294h c2294h, long j, long j2, long j3, long j4) {
        long j5 = j | j2 | j3 | j4;
        C2297k c2297k = this.f7811b;
        if (j5 == 0) {
            return m5965g0(c2294h, c2297k);
        }
        long j6 = j / 24;
        long j7 = ((j2 % 1440) * 60000000000L) + ((j3 % 86400) * C0104C.NANOS_PER_SECOND) + (j4 % 86400000000000L);
        long jM6151j0 = c2297k.m6151j0();
        long j8 = ((j % 24) * 3600000000000L) + j7 + jM6151j0;
        long jFloorDiv = Math.floorDiv(j8, 86400000000000L) + j6 + (j2 / 1440) + (j3 / 86400) + (j4 / 86400000000000L);
        long jFloorMod = Math.floorMod(j8, 86400000000000L);
        return m5965g0(c2294h.m6132l0(jFloorDiv), jFloorMod == jM6151j0 ? this.f7811b : C2297k.m6143b0(jFloorMod));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof LocalDateTime) {
            LocalDateTime localDateTime = (LocalDateTime) obj;
            if (this.f7810a.equals(localDateTime.f7810a) && this.f7811b.equals(localDateTime.f7811b)) {
                return true;
            }
        }
        return false;
    }

    @Override // p008j$.time.temporal.InterfaceC2318l
    /* JADX INFO: renamed from: f0, reason: merged with bridge method [inline-methods] */
    public final LocalDateTime mo5948c(long j, InterfaceC2323q interfaceC2323q) {
        if (!(interfaceC2323q instanceof EnumC2307a)) {
            return (LocalDateTime) interfaceC2323q.mo6169b0(this, j);
        }
        boolean zM6171e0 = ((EnumC2307a) interfaceC2323q).m6171e0();
        C2294h c2294h = this.f7810a;
        return zM6171e0 ? m5965g0(c2294h, this.f7811b.mo5948c(j, interfaceC2323q)) : m5965g0(c2294h.mo5948c(j, interfaceC2323q), this.f7811b);
    }

    public String format(DateTimeFormatter dateTimeFormatter) {
        Objects.requireNonNull(dateTimeFormatter, "formatter");
        return dateTimeFormatter.m6072a(this);
    }

    @Override // p008j$.time.temporal.InterfaceC2319m
    /* JADX INFO: renamed from: g */
    public final int mo5951g(InterfaceC2323q interfaceC2323q) {
        if (interfaceC2323q instanceof EnumC2307a) {
            return ((EnumC2307a) interfaceC2323q).m6171e0() ? this.f7811b.mo5951g(interfaceC2323q) : this.f7810a.mo5951g(interfaceC2323q);
        }
        return super.mo5951g(interfaceC2323q);
    }

    /* JADX INFO: renamed from: g0 */
    public final LocalDateTime m5965g0(C2294h c2294h, C2297k c2297k) {
        return (this.f7810a == c2294h && this.f7811b == c2297k) ? this : new LocalDateTime(c2294h, c2297k);
    }

    @Override // p008j$.time.temporal.InterfaceC2319m
    /* JADX INFO: renamed from: h */
    public final boolean mo5952h(InterfaceC2323q interfaceC2323q) {
        if (!(interfaceC2323q instanceof EnumC2307a)) {
            return interfaceC2323q != null && interfaceC2323q.mo6172s(this);
        }
        EnumC2307a enumC2307a = (EnumC2307a) interfaceC2323q;
        return enumC2307a.isDateBased() || enumC2307a.m6171e0();
    }

    public final int hashCode() {
        return this.f7811b.hashCode() ^ this.f7810a.hashCode();
    }

    @Override // p008j$.time.temporal.InterfaceC2319m
    /* JADX INFO: renamed from: i */
    public final long mo5953i(InterfaceC2323q interfaceC2323q) {
        if (interfaceC2323q instanceof EnumC2307a) {
            return ((EnumC2307a) interfaceC2323q).m6171e0() ? this.f7811b.mo5953i(interfaceC2323q) : this.f7810a.mo5953i(interfaceC2323q);
        }
        return interfaceC2323q.mo6168V(this);
    }

    @Override // p008j$.time.chrono.InterfaceC2238e
    /* JADX INFO: renamed from: j */
    public final C2297k mo5966j() {
        return this.f7811b;
    }

    @Override // p008j$.time.temporal.InterfaceC2318l
    /* JADX INFO: renamed from: k */
    public final InterfaceC2318l mo5994m(C2294h c2294h) {
        return m5965g0(c2294h, this.f7811b);
    }

    @Override // p008j$.time.temporal.InterfaceC2319m
    /* JADX INFO: renamed from: l */
    public final C2326t mo5967l(InterfaceC2323q interfaceC2323q) {
        if (interfaceC2323q instanceof EnumC2307a) {
            return ((EnumC2307a) interfaceC2323q).m6171e0() ? this.f7811b.mo5967l(interfaceC2323q) : this.f7810a.mo5967l(interfaceC2323q);
        }
        return interfaceC2323q.mo6166F(this);
    }

    @Override // p008j$.time.chrono.InterfaceC2238e
    /* JADX INFO: renamed from: n */
    public final InterfaceC2232b mo5968n() {
        return this.f7810a;
    }

    /* JADX INFO: renamed from: s */
    public final int m5969s(LocalDateTime localDateTime) {
        int iM6138s = this.f7810a.m6138s(localDateTime.f7810a);
        return iM6138s == 0 ? this.f7811b.compareTo(localDateTime.f7811b) : iM6138s;
    }

    public final String toString() {
        return this.f7810a.toString() + "T" + this.f7811b.toString();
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
}
