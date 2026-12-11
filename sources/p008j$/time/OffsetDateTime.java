package p008j$.time;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Objects;
import p008j$.time.chrono.C2258s;
import p008j$.time.temporal.AbstractC2324r;
import p008j$.time.temporal.C2325s;
import p008j$.time.temporal.C2326t;
import p008j$.time.temporal.ChronoUnit;
import p008j$.time.temporal.EnumC2307a;
import p008j$.time.temporal.InterfaceC2318l;
import p008j$.time.temporal.InterfaceC2320n;
import p008j$.time.temporal.InterfaceC2323q;
import p008j$.time.temporal.TemporalUnit;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes2.dex */
public final class OffsetDateTime implements InterfaceC2318l, InterfaceC2320n, Comparable<OffsetDateTime>, Serializable {

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ int f7812c = 0;
    private static final long serialVersionUID = 2287754244819255394L;

    /* JADX INFO: renamed from: a */
    public final LocalDateTime f7813a;

    /* JADX INFO: renamed from: b */
    public final ZoneOffset f7814b;

    static {
        LocalDateTime localDateTime = LocalDateTime.f7808c;
        ZoneOffset zoneOffset = ZoneOffset.f7819g;
        localDateTime.getClass();
        new OffsetDateTime(localDateTime, zoneOffset);
        LocalDateTime localDateTime2 = LocalDateTime.f7809d;
        ZoneOffset zoneOffset2 = ZoneOffset.f7818f;
        localDateTime2.getClass();
        new OffsetDateTime(localDateTime2, zoneOffset2);
    }

    public OffsetDateTime(LocalDateTime localDateTime, ZoneOffset zoneOffset) {
        Objects.requireNonNull(localDateTime, "dateTime");
        this.f7813a = localDateTime;
        Objects.requireNonNull(zoneOffset, "offset");
        this.f7814b = zoneOffset;
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    /* JADX INFO: renamed from: s */
    public static OffsetDateTime m5970s(Instant instant, ZoneId zoneId) {
        Objects.requireNonNull(instant, "instant");
        Objects.requireNonNull(zoneId, "zone");
        ZoneOffset zoneOffsetM6208d = zoneId.mo5977F().m6208d(instant);
        return new OffsetDateTime(LocalDateTime.m5957V(instant.getEpochSecond(), instant.getNano(), zoneOffsetM6208d), zoneOffsetM6208d);
    }

    private Object writeReplace() {
        return new C2305s((byte) 10, this);
    }

    @Override // p008j$.time.temporal.InterfaceC2318l
    /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
    public final OffsetDateTime mo5949d(long j, TemporalUnit temporalUnit) {
        return temporalUnit instanceof ChronoUnit ? m5972K(this.f7813a.mo5949d(j, temporalUnit), this.f7814b) : (OffsetDateTime) temporalUnit.mo6165s(this, j);
    }

    /* JADX INFO: renamed from: K */
    public final OffsetDateTime m5972K(LocalDateTime localDateTime, ZoneOffset zoneOffset) {
        return (this.f7813a == localDateTime && this.f7814b.equals(zoneOffset)) ? this : new OffsetDateTime(localDateTime, zoneOffset);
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
        if (c2331y == AbstractC2324r.f8023d || c2331y == AbstractC2324r.f8024e) {
            return this.f7814b;
        }
        if (c2331y == AbstractC2324r.f8020a) {
            return null;
        }
        if (c2331y == AbstractC2324r.f8025f) {
            return this.f7813a.f7810a;
        }
        if (c2331y == AbstractC2324r.f8026g) {
            return this.f7813a.f7811b;
        }
        if (c2331y == AbstractC2324r.f8021b) {
            return C2258s.f7872c;
        }
        return c2331y == AbstractC2324r.f8022c ? ChronoUnit.NANOS : c2331y.m6196k(this);
    }

    @Override // p008j$.time.temporal.InterfaceC2318l
    /* JADX INFO: renamed from: c */
    public final InterfaceC2318l mo5948c(long j, InterfaceC2323q interfaceC2323q) {
        if (!(interfaceC2323q instanceof EnumC2307a)) {
            return (OffsetDateTime) interfaceC2323q.mo6169b0(this, j);
        }
        EnumC2307a enumC2307a = (EnumC2307a) interfaceC2323q;
        int i = AbstractC2302p.f7988a[enumC2307a.ordinal()];
        LocalDateTime localDateTime = this.f7813a;
        if (i != 1) {
            return i != 2 ? m5972K(localDateTime.mo5948c(j, interfaceC2323q), this.f7814b) : m5972K(localDateTime, ZoneOffset.m5981f0(enumC2307a.f8004b.m6180a(j, enumC2307a)));
        }
        return m5970s(Instant.ofEpochSecond(j, localDateTime.f7811b.f7980d), this.f7814b);
    }

    @Override // java.lang.Comparable
    public final int compareTo(OffsetDateTime offsetDateTime) {
        int iCompare;
        OffsetDateTime offsetDateTime2 = offsetDateTime;
        if (this.f7814b.equals(offsetDateTime2.f7814b)) {
            iCompare = toLocalDateTime().compareTo(offsetDateTime2.toLocalDateTime());
        } else {
            iCompare = Long.compare(this.f7813a.m6033A(this.f7814b), offsetDateTime2.f7813a.m6033A(offsetDateTime2.f7814b));
            if (iCompare == 0) {
                iCompare = this.f7813a.f7811b.f7980d - offsetDateTime2.f7813a.f7811b.f7980d;
            }
        }
        return iCompare == 0 ? toLocalDateTime().compareTo(offsetDateTime2.toLocalDateTime()) : iCompare;
    }

    @Override // p008j$.time.temporal.InterfaceC2320n
    /* JADX INFO: renamed from: e */
    public final InterfaceC2318l mo5950e(InterfaceC2318l interfaceC2318l) {
        return interfaceC2318l.mo5948c(this.f7813a.f7810a.mo6019P(), EnumC2307a.EPOCH_DAY).mo5948c(this.f7813a.f7811b.m6151j0(), EnumC2307a.NANO_OF_DAY).mo5948c(this.f7814b.f7820b, EnumC2307a.OFFSET_SECONDS);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof OffsetDateTime) {
            OffsetDateTime offsetDateTime = (OffsetDateTime) obj;
            if (this.f7813a.equals(offsetDateTime.f7813a) && this.f7814b.equals(offsetDateTime.f7814b)) {
                return true;
            }
        }
        return false;
    }

    @Override // p008j$.time.temporal.InterfaceC2319m
    /* JADX INFO: renamed from: g */
    public final int mo5951g(InterfaceC2323q interfaceC2323q) {
        if (!(interfaceC2323q instanceof EnumC2307a)) {
            return super.mo5951g(interfaceC2323q);
        }
        int i = AbstractC2302p.f7988a[((EnumC2307a) interfaceC2323q).ordinal()];
        if (i != 1) {
            return i != 2 ? this.f7813a.mo5951g(interfaceC2323q) : this.f7814b.f7820b;
        }
        throw new C2325s("Invalid field 'InstantSeconds' for get() method, use getLong() instead");
    }

    @Override // p008j$.time.temporal.InterfaceC2319m
    /* JADX INFO: renamed from: h */
    public final boolean mo5952h(InterfaceC2323q interfaceC2323q) {
        if (interfaceC2323q instanceof EnumC2307a) {
            return true;
        }
        return interfaceC2323q != null && interfaceC2323q.mo6172s(this);
    }

    public final int hashCode() {
        return this.f7814b.f7820b ^ this.f7813a.hashCode();
    }

    @Override // p008j$.time.temporal.InterfaceC2319m
    /* JADX INFO: renamed from: i */
    public final long mo5953i(InterfaceC2323q interfaceC2323q) {
        if (!(interfaceC2323q instanceof EnumC2307a)) {
            return interfaceC2323q.mo6168V(this);
        }
        int i = AbstractC2302p.f7988a[((EnumC2307a) interfaceC2323q).ordinal()];
        if (i != 1) {
            return i != 2 ? this.f7813a.mo5953i(interfaceC2323q) : this.f7814b.f7820b;
        }
        return this.f7813a.m6033A(this.f7814b);
    }

    @Override // p008j$.time.temporal.InterfaceC2318l
    /* JADX INFO: renamed from: k */
    public final InterfaceC2318l mo5994m(C2294h c2294h) {
        LocalDateTime localDateTime = this.f7813a;
        return m5972K(localDateTime.m5965g0(c2294h, localDateTime.f7811b), this.f7814b);
    }

    @Override // p008j$.time.temporal.InterfaceC2319m
    /* JADX INFO: renamed from: l */
    public final C2326t mo5967l(InterfaceC2323q interfaceC2323q) {
        if (interfaceC2323q instanceof EnumC2307a) {
            return (interfaceC2323q == EnumC2307a.INSTANT_SECONDS || interfaceC2323q == EnumC2307a.OFFSET_SECONDS) ? ((EnumC2307a) interfaceC2323q).f8004b : this.f7813a.mo5967l(interfaceC2323q);
        }
        return interfaceC2323q.mo6166F(this);
    }

    public LocalDateTime toLocalDateTime() {
        return this.f7813a;
    }

    public final String toString() {
        return this.f7813a.toString() + this.f7814b.f7821c;
    }
}
