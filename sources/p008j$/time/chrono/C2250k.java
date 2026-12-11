package p008j$.time.chrono;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.List;
import java.util.Objects;
import p008j$.nio.file.C2207k;
import p008j$.time.C2267e;
import p008j$.time.Instant;
import p008j$.time.LocalDateTime;
import p008j$.time.ZoneId;
import p008j$.time.ZoneOffset;
import p008j$.time.temporal.ChronoUnit;
import p008j$.time.temporal.EnumC2307a;
import p008j$.time.temporal.InterfaceC2318l;
import p008j$.time.temporal.InterfaceC2323q;
import p008j$.time.temporal.TemporalUnit;
import p008j$.time.zone.C2334b;
import p008j$.time.zone.C2338f;

/* JADX INFO: renamed from: j$.time.chrono.k */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes2.dex */
public final class C2250k implements ChronoZonedDateTime, Serializable {
    private static final long serialVersionUID = -5261813987200935591L;

    /* JADX INFO: renamed from: a */
    public final transient C2242g f7851a;

    /* JADX INFO: renamed from: b */
    public final transient ZoneOffset f7852b;

    /* JADX INFO: renamed from: c */
    public final transient ZoneId f7853c;

    public C2250k(ZoneId zoneId, ZoneOffset zoneOffset, C2242g c2242g) {
        Objects.requireNonNull(c2242g, "dateTime");
        this.f7851a = c2242g;
        Objects.requireNonNull(zoneOffset, "offset");
        this.f7852b = zoneOffset;
        Objects.requireNonNull(zoneId, "zone");
        this.f7853c = zoneId;
    }

    /* JADX INFO: renamed from: F */
    public static C2250k m6044F(ZoneId zoneId, ZoneOffset zoneOffset, C2242g c2242g) {
        Objects.requireNonNull(c2242g, "localDateTime");
        Objects.requireNonNull(zoneId, "zone");
        if (zoneId instanceof ZoneOffset) {
            return new C2250k(zoneId, (ZoneOffset) zoneId, c2242g);
        }
        C2338f c2338fMo5977F = zoneId.mo5977F();
        LocalDateTime localDateTimeM5955F = LocalDateTime.m5955F(c2242g);
        List listM6210f = c2338fMo5977F.m6210f(localDateTimeM5955F);
        if (listM6210f.size() == 1) {
            zoneOffset = (ZoneOffset) listM6210f.get(0);
        } else if (listM6210f.size() == 0) {
            Object objM6209e = c2338fMo5977F.m6209e(localDateTimeM5955F);
            C2334b c2334b = objM6209e instanceof C2334b ? (C2334b) objM6209e : null;
            c2242g = c2242g.m6037K(c2242g.f7837a, 0L, 0L, C2267e.m6070F(c2334b.f8049d.f7820b - c2334b.f8048c.f7820b, 0).f7891a, 0L);
            zoneOffset = c2334b.f8049d;
        } else {
            if (zoneOffset == null || !listM6210f.contains(zoneOffset)) {
                zoneOffset = (ZoneOffset) listM6210f.get(0);
            }
            c2242g = c2242g;
        }
        Objects.requireNonNull(zoneOffset, "offset");
        return new C2250k(zoneId, zoneOffset, c2242g);
    }

    /* JADX INFO: renamed from: K */
    public static C2250k m6045K(InterfaceC2251l interfaceC2251l, Instant instant, ZoneId zoneId) {
        ZoneOffset zoneOffsetM6208d = zoneId.mo5977F().m6208d(instant);
        Objects.requireNonNull(zoneOffsetM6208d, "offset");
        return new C2250k(zoneId, zoneOffsetM6208d, (C2242g) interfaceC2251l.mo6049M(LocalDateTime.m5957V(instant.getEpochSecond(), instant.getNano(), zoneOffsetM6208d)));
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    /* JADX INFO: renamed from: s */
    public static C2250k m6046s(InterfaceC2251l interfaceC2251l, InterfaceC2318l interfaceC2318l) {
        C2250k c2250k = (C2250k) interfaceC2318l;
        if (interfaceC2251l.equals(c2250k.m5999f())) {
            return c2250k;
        }
        C2207k.m5935i("Chronology mismatch, required: ", interfaceC2251l.getId(), c2250k.m5999f().getId());
        return null;
    }

    private Object writeReplace() {
        return new C2239e0((byte) 3, this);
    }

    @Override // p008j$.time.chrono.ChronoZonedDateTime
    /* JADX INFO: renamed from: C */
    public final InterfaceC2238e mo5987C() {
        return this.f7851a;
    }

    @Override // p008j$.time.chrono.ChronoZonedDateTime
    /* JADX INFO: renamed from: I */
    public final ChronoZonedDateTime mo5988I(ZoneId zoneId) {
        return m6044F(zoneId, this.f7852b, this.f7851a);
    }

    @Override // p008j$.time.chrono.ChronoZonedDateTime
    /* JADX INFO: renamed from: O */
    public final ZoneId mo5991O() {
        return this.f7853c;
    }

    @Override // p008j$.time.chrono.ChronoZonedDateTime, p008j$.time.temporal.InterfaceC2318l
    /* JADX INFO: renamed from: c */
    public final ChronoZonedDateTime mo5948c(long j, InterfaceC2323q interfaceC2323q) {
        if (!(interfaceC2323q instanceof EnumC2307a)) {
            return m6046s(m5999f(), interfaceC2323q.mo6169b0(this, j));
        }
        EnumC2307a enumC2307a = (EnumC2307a) interfaceC2323q;
        int i = AbstractC2248j.f7848a[enumC2307a.ordinal()];
        if (i == 1) {
            return mo5949d(j - m5998c0(), (TemporalUnit) ChronoUnit.SECONDS);
        }
        if (i != 2) {
            return m6044F(this.f7853c, this.f7852b, this.f7851a.mo5948c(j, interfaceC2323q));
        }
        ZoneOffset zoneOffsetM5981f0 = ZoneOffset.m5981f0(enumC2307a.f8004b.m6180a(j, enumC2307a));
        C2242g c2242g = this.f7851a;
        return m6045K(m5999f(), Instant.ofEpochSecond(c2242g.m6033A(zoneOffsetM5981f0), c2242g.f7838b.f7980d), this.f7853c);
    }

    @Override // p008j$.time.chrono.ChronoZonedDateTime, p008j$.time.temporal.InterfaceC2318l
    /* JADX INFO: renamed from: d */
    public final ChronoZonedDateTime mo5949d(long j, TemporalUnit temporalUnit) {
        return temporalUnit instanceof ChronoUnit ? mo5994m(this.f7851a.mo5949d(j, temporalUnit)) : m6046s(m5999f(), temporalUnit.mo6165s(this, j));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ChronoZonedDateTime) && compareTo((ChronoZonedDateTime) obj) == 0;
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
        return Integer.rotateLeft(this.f7853c.hashCode(), 3) ^ (this.f7851a.hashCode() ^ this.f7852b.f7820b);
    }

    @Override // p008j$.time.chrono.ChronoZonedDateTime
    /* JADX INFO: renamed from: o */
    public final ZoneOffset mo5996o() {
        return this.f7852b;
    }

    public final String toString() {
        String str = this.f7851a.toString() + this.f7852b.f7821c;
        ZoneOffset zoneOffset = this.f7852b;
        ZoneId zoneId = this.f7853c;
        if (zoneOffset == zoneId) {
            return str;
        }
        return str + "[" + zoneId.toString() + "]";
    }
}
