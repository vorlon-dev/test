package p008j$.time;

import androidx.media3.common.C0104C;
import androidx.media3.common.PlaybackException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import p008j$.nio.file.C2207k;
import p008j$.time.format.DateTimeFormatter;
import p008j$.time.temporal.AbstractC2324r;
import p008j$.time.temporal.C2325s;
import p008j$.time.temporal.ChronoUnit;
import p008j$.time.temporal.EnumC2307a;
import p008j$.time.temporal.InterfaceC2318l;
import p008j$.time.temporal.InterfaceC2320n;
import p008j$.time.temporal.InterfaceC2323q;
import p008j$.time.temporal.TemporalUnit;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes2.dex */
public final class Instant implements InterfaceC2318l, InterfaceC2320n, Comparable<Instant>, Serializable {

    /* JADX INFO: renamed from: c */
    public static final Instant f7803c = new Instant(0, 0);

    /* JADX INFO: renamed from: d */
    public static final Instant f7804d = ofEpochSecond(-31557014167219200L, 0);

    /* JADX INFO: renamed from: e */
    public static final Instant f7805e = ofEpochSecond(31556889864403199L, 999999999);
    private static final long serialVersionUID = -665713676816604388L;

    /* JADX INFO: renamed from: a */
    public final long f7806a;

    /* JADX INFO: renamed from: b */
    public final int f7807b;

    public Instant(long j, int i) {
        this.f7806a = j;
        this.f7807b = i;
    }

    public static Instant ofEpochMilli(long j) {
        return m5944s(Math.floorDiv(j, 1000L), ((int) Math.floorMod(j, 1000L)) * PlaybackException.CUSTOM_ERROR_CODE_BASE);
    }

    public static Instant ofEpochSecond(long j, long j2) {
        return m5944s(Math.addExact(j, Math.floorDiv(j2, C0104C.NANOS_PER_SECOND)), (int) Math.floorMod(j2, C0104C.NANOS_PER_SECOND));
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    /* JADX INFO: renamed from: s */
    public static Instant m5944s(long j, int i) {
        if ((((long) i) | j) == 0) {
            return f7803c;
        }
        if (j >= -31557014167219200L && j <= 31556889864403199L) {
            return new Instant(j, i);
        }
        C2207k.m5933g("Instant exceeds minimum or maximum instant");
        return null;
    }

    private Object writeReplace() {
        return new C2305s((byte) 2, this);
    }

    /* JADX INFO: renamed from: F */
    public final Instant m5945F(long j, long j2) {
        if ((j | j2) == 0) {
            return this;
        }
        return ofEpochSecond(Math.addExact(Math.addExact(this.f7806a, j), j2 / C0104C.NANOS_PER_SECOND), ((long) this.f7807b) + (j2 % C0104C.NANOS_PER_SECOND));
    }

    public OffsetDateTime atOffset(ZoneOffset zoneOffset) {
        return OffsetDateTime.m5970s(this, zoneOffset);
    }

    @Override // p008j$.time.temporal.InterfaceC2319m
    /* JADX INFO: renamed from: b */
    public final Object mo5947b(C2331y c2331y) {
        if (c2331y == AbstractC2324r.f8022c) {
            return ChronoUnit.NANOS;
        }
        if (c2331y == AbstractC2324r.f8021b || c2331y == AbstractC2324r.f8020a || c2331y == AbstractC2324r.f8024e || c2331y == AbstractC2324r.f8023d || c2331y == AbstractC2324r.f8025f || c2331y == AbstractC2324r.f8026g) {
            return null;
        }
        return c2331y.m6196k(this);
    }

    @Override // p008j$.time.temporal.InterfaceC2318l
    /* JADX INFO: renamed from: c */
    public final InterfaceC2318l mo5948c(long j, InterfaceC2323q interfaceC2323q) {
        if (!(interfaceC2323q instanceof EnumC2307a)) {
            return (Instant) interfaceC2323q.mo6169b0(this, j);
        }
        EnumC2307a enumC2307a = (EnumC2307a) interfaceC2323q;
        enumC2307a.m6170d0(j);
        int i = AbstractC2268f.f7893a[enumC2307a.ordinal()];
        if (i == 1) {
            return j != ((long) this.f7807b) ? m5944s(this.f7806a, (int) j) : this;
        }
        if (i == 2) {
            int i2 = ((int) j) * 1000;
            return i2 != this.f7807b ? m5944s(this.f7806a, i2) : this;
        }
        if (i == 3) {
            int i3 = ((int) j) * PlaybackException.CUSTOM_ERROR_CODE_BASE;
            return i3 != this.f7807b ? m5944s(this.f7806a, i3) : this;
        }
        if (i == 4) {
            return j != this.f7806a ? m5944s(j, this.f7807b) : this;
        }
        throw new C2325s(AbstractC2229c.m5997a("Unsupported field: ", interfaceC2323q));
    }

    @Override // java.lang.Comparable
    public final int compareTo(Instant instant) {
        Instant instant2 = instant;
        int iCompare = Long.compare(this.f7806a, instant2.f7806a);
        return iCompare != 0 ? iCompare : this.f7807b - instant2.f7807b;
    }

    @Override // p008j$.time.temporal.InterfaceC2320n
    /* JADX INFO: renamed from: e */
    public final InterfaceC2318l mo5950e(InterfaceC2318l interfaceC2318l) {
        return interfaceC2318l.mo5948c(this.f7806a, EnumC2307a.INSTANT_SECONDS).mo5948c(this.f7807b, EnumC2307a.NANO_OF_SECOND);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Instant) {
            Instant instant = (Instant) obj;
            if (this.f7806a == instant.f7806a && this.f7807b == instant.f7807b) {
                return true;
            }
        }
        return false;
    }

    @Override // p008j$.time.temporal.InterfaceC2319m
    /* JADX INFO: renamed from: g */
    public final int mo5951g(InterfaceC2323q interfaceC2323q) {
        if (!(interfaceC2323q instanceof EnumC2307a)) {
            return super.mo5967l(interfaceC2323q).m6180a(interfaceC2323q.mo6168V(this), interfaceC2323q);
        }
        int i = AbstractC2268f.f7893a[((EnumC2307a) interfaceC2323q).ordinal()];
        if (i == 1) {
            return this.f7807b;
        }
        if (i == 2) {
            return this.f7807b / 1000;
        }
        if (i == 3) {
            return this.f7807b / PlaybackException.CUSTOM_ERROR_CODE_BASE;
        }
        if (i == 4) {
            EnumC2307a enumC2307a = EnumC2307a.INSTANT_SECONDS;
            enumC2307a.f8004b.m6180a(this.f7806a, enumC2307a);
        }
        throw new C2325s(AbstractC2229c.m5997a("Unsupported field: ", interfaceC2323q));
    }

    public long getEpochSecond() {
        return this.f7806a;
    }

    public int getNano() {
        return this.f7807b;
    }

    @Override // p008j$.time.temporal.InterfaceC2319m
    /* JADX INFO: renamed from: h */
    public final boolean mo5952h(InterfaceC2323q interfaceC2323q) {
        if (interfaceC2323q instanceof EnumC2307a) {
            return interfaceC2323q == EnumC2307a.INSTANT_SECONDS || interfaceC2323q == EnumC2307a.NANO_OF_SECOND || interfaceC2323q == EnumC2307a.MICRO_OF_SECOND || interfaceC2323q == EnumC2307a.MILLI_OF_SECOND;
        }
        return interfaceC2323q != null && interfaceC2323q.mo6172s(this);
    }

    public final int hashCode() {
        long j = this.f7806a;
        return (this.f7807b * 51) + ((int) (j ^ (j >>> 32)));
    }

    @Override // p008j$.time.temporal.InterfaceC2319m
    /* JADX INFO: renamed from: i */
    public final long mo5953i(InterfaceC2323q interfaceC2323q) {
        int i;
        if (!(interfaceC2323q instanceof EnumC2307a)) {
            return interfaceC2323q.mo6168V(this);
        }
        int i2 = AbstractC2268f.f7893a[((EnumC2307a) interfaceC2323q).ordinal()];
        if (i2 == 1) {
            i = this.f7807b;
        } else if (i2 == 2) {
            i = this.f7807b / 1000;
        } else {
            if (i2 != 3) {
                if (i2 == 4) {
                    return this.f7806a;
                }
                throw new C2325s(AbstractC2229c.m5997a("Unsupported field: ", interfaceC2323q));
            }
            i = this.f7807b / PlaybackException.CUSTOM_ERROR_CODE_BASE;
        }
        return i;
    }

    @Override // p008j$.time.temporal.InterfaceC2318l
    /* JADX INFO: renamed from: k */
    public final InterfaceC2318l mo6025m(C2294h c2294h) {
        return (Instant) c2294h.mo5950e(this);
    }

    @Override // p008j$.time.temporal.InterfaceC2318l
    /* JADX INFO: renamed from: minus, reason: merged with bridge method [inline-methods] */
    public Instant mo5946a(long j, TemporalUnit temporalUnit) {
        long j2;
        if (j == Long.MIN_VALUE) {
            this = mo5949d(Long.MAX_VALUE, temporalUnit);
            j2 = 1;
        } else {
            j2 = -j;
        }
        return this.mo5949d(j2, temporalUnit);
    }

    @Override // p008j$.time.temporal.InterfaceC2318l
    /* JADX INFO: renamed from: plus, reason: merged with bridge method [inline-methods] */
    public Instant mo5949d(long j, TemporalUnit temporalUnit) {
        if (!(temporalUnit instanceof ChronoUnit)) {
            return (Instant) temporalUnit.mo6165s(this, j);
        }
        switch (AbstractC2268f.f7894b[((ChronoUnit) temporalUnit).ordinal()]) {
            case 1:
                return m5945F(0L, j);
            case 2:
                return m5945F(j / 1000000, (j % 1000000) * 1000);
            case 3:
                return m5945F(j / 1000, (j % 1000) * 1000000);
            case 4:
                return m5945F(j, 0L);
            case 5:
                return m5945F(Math.multiplyExact(j, 60L), 0L);
            case 6:
                return m5945F(Math.multiplyExact(j, 3600L), 0L);
            case 7:
                return m5945F(Math.multiplyExact(j, 43200L), 0L);
            case 8:
                return m5945F(Math.multiplyExact(j, 86400L), 0L);
            default:
                C2207k.m5930d("Unsupported unit: ", temporalUnit);
                return null;
        }
    }

    public long toEpochMilli() {
        long j = this.f7806a;
        return (j >= 0 || this.f7807b <= 0) ? Math.addExact(Math.multiplyExact(j, 1000L), this.f7807b / PlaybackException.CUSTOM_ERROR_CODE_BASE) : Math.addExact(Math.multiplyExact(j + 1, 1000L), (this.f7807b / PlaybackException.CUSTOM_ERROR_CODE_BASE) - 1000);
    }

    public final String toString() {
        return DateTimeFormatter.f7895f.m6072a(this);
    }
}
