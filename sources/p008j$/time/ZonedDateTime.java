package p008j$.time;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.List;
import java.util.Objects;
import p008j$.time.chrono.ChronoZonedDateTime;
import p008j$.time.chrono.InterfaceC2232b;
import p008j$.time.chrono.InterfaceC2238e;
import p008j$.time.format.DateTimeFormatter;
import p008j$.time.format.DateTimeParseException;
import p008j$.time.temporal.AbstractC2324r;
import p008j$.time.temporal.C2325s;
import p008j$.time.temporal.C2326t;
import p008j$.time.temporal.ChronoUnit;
import p008j$.time.temporal.EnumC2307a;
import p008j$.time.temporal.InterfaceC2318l;
import p008j$.time.temporal.InterfaceC2323q;
import p008j$.time.temporal.TemporalUnit;
import p008j$.time.zone.C2334b;
import p008j$.time.zone.C2338f;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes2.dex */
public final class ZonedDateTime implements InterfaceC2318l, ChronoZonedDateTime<C2294h>, Serializable {
    private static final long serialVersionUID = -6260982410461394882L;

    /* JADX INFO: renamed from: a */
    public final LocalDateTime f7822a;

    /* JADX INFO: renamed from: b */
    public final ZoneOffset f7823b;

    /* JADX INFO: renamed from: c */
    public final ZoneId f7824c;

    public ZonedDateTime(LocalDateTime localDateTime, ZoneId zoneId, ZoneOffset zoneOffset) {
        this.f7822a = localDateTime;
        this.f7823b = zoneOffset;
        this.f7824c = zoneId;
    }

    /* JADX INFO: renamed from: F */
    public static ZonedDateTime m5985F(LocalDateTime localDateTime, ZoneId zoneId, ZoneOffset zoneOffset) {
        Objects.requireNonNull(localDateTime, "localDateTime");
        Objects.requireNonNull(zoneId, "zone");
        if (zoneId instanceof ZoneOffset) {
            return new ZonedDateTime(localDateTime, zoneId, (ZoneOffset) zoneId);
        }
        C2338f c2338fMo5977F = zoneId.mo5977F();
        List listM6210f = c2338fMo5977F.m6210f(localDateTime);
        if (listM6210f.size() == 1) {
            zoneOffset = (ZoneOffset) listM6210f.get(0);
        } else if (listM6210f.size() == 0) {
            Object objM6209e = c2338fMo5977F.m6209e(localDateTime);
            C2334b c2334b = objM6209e instanceof C2334b ? (C2334b) objM6209e : null;
            localDateTime = localDateTime.m5962d0(C2267e.m6070F(c2334b.f8049d.f7820b - c2334b.f8048c.f7820b, 0).f7891a);
            zoneOffset = c2334b.f8049d;
        } else if (zoneOffset == null || !listM6210f.contains(zoneOffset)) {
            zoneOffset = (ZoneOffset) listM6210f.get(0);
            Objects.requireNonNull(zoneOffset, "offset");
        }
        return new ZonedDateTime(localDateTime, zoneId, zoneOffset);
    }

    public static ZonedDateTime parse(CharSequence charSequence, DateTimeFormatter dateTimeFormatter) {
        String string;
        Objects.requireNonNull(dateTimeFormatter, "formatter");
        C2331y c2331y = new C2331y(0);
        Objects.requireNonNull(charSequence, "text");
        try {
            return (ZonedDateTime) dateTimeFormatter.m6073b(charSequence).mo5947b(c2331y);
        } catch (DateTimeParseException e) {
            throw e;
        } catch (RuntimeException e2) {
            if (charSequence.length() > 64) {
                string = charSequence.subSequence(0, 64).toString() + "...";
            } else {
                string = charSequence.toString();
            }
            DateTimeParseException dateTimeParseException = new DateTimeParseException("Text '" + string + "' could not be parsed: " + e2.getMessage(), e2);
            charSequence.toString();
            throw dateTimeParseException;
        }
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    /* JADX INFO: renamed from: s */
    public static ZonedDateTime m5986s(long j, int i, ZoneId zoneId) {
        ZoneOffset zoneOffsetM6208d = zoneId.mo5977F().m6208d(Instant.ofEpochSecond(j, i));
        return new ZonedDateTime(LocalDateTime.m5957V(j, i, zoneOffsetM6208d), zoneId, zoneOffsetM6208d);
    }

    private Object writeReplace() {
        return new C2305s((byte) 6, this);
    }

    @Override // p008j$.time.chrono.ChronoZonedDateTime
    /* JADX INFO: renamed from: C */
    public final InterfaceC2238e mo5987C() {
        return this.f7822a;
    }

    @Override // p008j$.time.chrono.ChronoZonedDateTime
    /* JADX INFO: renamed from: I */
    public final ChronoZonedDateTime mo5988I(ZoneId zoneId) {
        Objects.requireNonNull(zoneId, "zone");
        return this.f7824c.equals(zoneId) ? this : m5985F(this.f7822a, zoneId, this.f7823b);
    }

    @Override // p008j$.time.temporal.InterfaceC2318l
    /* JADX INFO: renamed from: K, reason: merged with bridge method [inline-methods] */
    public final ZonedDateTime mo5949d(long j, TemporalUnit temporalUnit) {
        if (!(temporalUnit instanceof ChronoUnit)) {
            return (ZonedDateTime) temporalUnit.mo6165s(this, j);
        }
        ChronoUnit chronoUnit = (ChronoUnit) temporalUnit;
        if (chronoUnit.compareTo(ChronoUnit.DAYS) >= 0 && chronoUnit != ChronoUnit.FOREVER) {
            return m5985F(this.f7822a.mo5949d(j, temporalUnit), this.f7824c, this.f7823b);
        }
        LocalDateTime localDateTimeMo5949d = this.f7822a.mo5949d(j, temporalUnit);
        ZoneOffset zoneOffset = this.f7823b;
        ZoneId zoneId = this.f7824c;
        Objects.requireNonNull(localDateTimeMo5949d, "localDateTime");
        Objects.requireNonNull(zoneOffset, "offset");
        Objects.requireNonNull(zoneId, "zone");
        return zoneId.mo5977F().m6210f(localDateTimeMo5949d).contains(zoneOffset) ? new ZonedDateTime(localDateTimeMo5949d, zoneId, zoneOffset) : m5986s(localDateTimeMo5949d.m6033A(zoneOffset), localDateTimeMo5949d.f7811b.f7980d, zoneId);
    }

    @Override // p008j$.time.temporal.InterfaceC2318l
    /* JADX INFO: renamed from: N, reason: merged with bridge method [inline-methods] */
    public final ZonedDateTime mo5948c(long j, InterfaceC2323q interfaceC2323q) {
        if (!(interfaceC2323q instanceof EnumC2307a)) {
            return (ZonedDateTime) interfaceC2323q.mo6169b0(this, j);
        }
        EnumC2307a enumC2307a = (EnumC2307a) interfaceC2323q;
        int i = AbstractC2332z.f8042a[enumC2307a.ordinal()];
        if (i == 1) {
            return m5986s(j, this.f7822a.f7811b.f7980d, this.f7824c);
        }
        if (i != 2) {
            return m5985F(this.f7822a.mo5948c(j, interfaceC2323q), this.f7824c, this.f7823b);
        }
        ZoneOffset zoneOffsetM5981f0 = ZoneOffset.m5981f0(enumC2307a.f8004b.m6180a(j, enumC2307a));
        return (zoneOffsetM5981f0.equals(this.f7823b) || !this.f7824c.mo5977F().m6210f(this.f7822a).contains(zoneOffsetM5981f0)) ? this : new ZonedDateTime(this.f7822a, this.f7824c, zoneOffsetM5981f0);
    }

    @Override // p008j$.time.chrono.ChronoZonedDateTime
    /* JADX INFO: renamed from: O */
    public final ZoneId mo5991O() {
        return this.f7824c;
    }

    @Override // p008j$.time.chrono.ChronoZonedDateTime
    /* JADX INFO: renamed from: V, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public final ZonedDateTime mo5994m(C2294h c2294h) {
        return m5985F(LocalDateTime.m5956N(c2294h, this.f7822a.f7811b), this.f7824c, this.f7823b);
    }

    @Override // p008j$.time.temporal.InterfaceC2318l
    /* JADX INFO: renamed from: a */
    public final ChronoZonedDateTime mo5946a(long j, TemporalUnit temporalUnit) {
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
        return c2331y == AbstractC2324r.f8025f ? this.f7822a.f7810a : super.mo5947b(c2331y);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ZonedDateTime) {
            ZonedDateTime zonedDateTime = (ZonedDateTime) obj;
            if (this.f7822a.equals(zonedDateTime.f7822a) && this.f7823b.equals(zonedDateTime.f7823b) && this.f7824c.equals(zonedDateTime.f7824c)) {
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
        int i = AbstractC2332z.f8042a[((EnumC2307a) interfaceC2323q).ordinal()];
        if (i != 1) {
            return i != 2 ? this.f7822a.mo5951g(interfaceC2323q) : this.f7823b.f7820b;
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
        return Integer.rotateLeft(this.f7824c.hashCode(), 3) ^ (this.f7822a.hashCode() ^ this.f7823b.f7820b);
    }

    @Override // p008j$.time.temporal.InterfaceC2319m
    /* JADX INFO: renamed from: i */
    public final long mo5953i(InterfaceC2323q interfaceC2323q) {
        if (!(interfaceC2323q instanceof EnumC2307a)) {
            return interfaceC2323q.mo6168V(this);
        }
        int i = AbstractC2332z.f8042a[((EnumC2307a) interfaceC2323q).ordinal()];
        if (i != 1) {
            return i != 2 ? this.f7822a.mo5953i(interfaceC2323q) : this.f7823b.f7820b;
        }
        return m5998c0();
    }

    @Override // p008j$.time.chrono.ChronoZonedDateTime
    /* JADX INFO: renamed from: j */
    public final C2297k mo5993j() {
        return this.f7822a.f7811b;
    }

    @Override // p008j$.time.temporal.InterfaceC2319m
    /* JADX INFO: renamed from: l */
    public final C2326t mo5967l(InterfaceC2323q interfaceC2323q) {
        if (interfaceC2323q instanceof EnumC2307a) {
            return (interfaceC2323q == EnumC2307a.INSTANT_SECONDS || interfaceC2323q == EnumC2307a.OFFSET_SECONDS) ? ((EnumC2307a) interfaceC2323q).f8004b : this.f7822a.mo5967l(interfaceC2323q);
        }
        return interfaceC2323q.mo6166F(this);
    }

    @Override // p008j$.time.chrono.ChronoZonedDateTime
    /* JADX INFO: renamed from: n */
    public final InterfaceC2232b mo5995n() {
        return this.f7822a.f7810a;
    }

    @Override // p008j$.time.chrono.ChronoZonedDateTime
    /* JADX INFO: renamed from: o */
    public final ZoneOffset mo5996o() {
        return this.f7823b;
    }

    public final String toString() {
        String str = this.f7822a.toString() + this.f7823b.f7821c;
        ZoneOffset zoneOffset = this.f7823b;
        ZoneId zoneId = this.f7824c;
        if (zoneOffset == zoneId) {
            return str;
        }
        return str + "[" + zoneId.toString() + "]";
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
