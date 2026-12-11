package p008j$.time.chrono;

import androidx.media3.common.C0104C;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Objects;
import p008j$.nio.file.C2207k;
import p008j$.time.C2294h;
import p008j$.time.C2297k;
import p008j$.time.ZoneId;
import p008j$.time.temporal.C2326t;
import p008j$.time.temporal.ChronoUnit;
import p008j$.time.temporal.EnumC2307a;
import p008j$.time.temporal.InterfaceC2318l;
import p008j$.time.temporal.InterfaceC2320n;
import p008j$.time.temporal.InterfaceC2323q;
import p008j$.time.temporal.TemporalUnit;

/* JADX INFO: renamed from: j$.time.chrono.g */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes2.dex */
public final class C2242g implements InterfaceC2238e, InterfaceC2318l, InterfaceC2320n, Serializable {
    private static final long serialVersionUID = 4556003607393004514L;

    /* JADX INFO: renamed from: a */
    public final transient InterfaceC2232b f7837a;

    /* JADX INFO: renamed from: b */
    public final transient C2297k f7838b;

    public C2242g(InterfaceC2232b interfaceC2232b, C2297k c2297k) {
        Objects.requireNonNull(c2297k, "time");
        this.f7837a = interfaceC2232b;
        this.f7838b = c2297k;
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    /* JADX INFO: renamed from: s */
    public static C2242g m6035s(InterfaceC2251l interfaceC2251l, InterfaceC2318l interfaceC2318l) {
        C2242g c2242g = (C2242g) interfaceC2318l;
        if (interfaceC2251l.equals(c2242g.m6034f())) {
            return c2242g;
        }
        C2207k.m5935i("Chronology mismatch, required: ", interfaceC2251l.getId(), c2242g.m6034f().getId());
        return null;
    }

    private Object writeReplace() {
        return new C2239e0((byte) 2, this);
    }

    @Override // p008j$.time.temporal.InterfaceC2318l
    /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
    public final C2242g mo5949d(long j, TemporalUnit temporalUnit) {
        if (!(temporalUnit instanceof ChronoUnit)) {
            return m6035s(this.f7837a.mo6024f(), temporalUnit.mo6165s(this, j));
        }
        switch (AbstractC2240f.f7835a[((ChronoUnit) temporalUnit).ordinal()]) {
            case 1:
                return m6037K(this.f7837a, 0L, 0L, 0L, j);
            case 2:
                C2242g c2242gM6039V = m6039V(this.f7837a.mo5949d(j / 86400000000L, (TemporalUnit) ChronoUnit.DAYS), this.f7838b);
                return c2242gM6039V.m6037K(c2242gM6039V.f7837a, 0L, 0L, 0L, (j % 86400000000L) * 1000);
            case 3:
                C2242g c2242gM6039V2 = m6039V(this.f7837a.mo5949d(j / 86400000, (TemporalUnit) ChronoUnit.DAYS), this.f7838b);
                return c2242gM6039V2.m6037K(c2242gM6039V2.f7837a, 0L, 0L, 0L, (j % 86400000) * 1000000);
            case 4:
                return m6037K(this.f7837a, 0L, 0L, j, 0L);
            case 5:
                return m6037K(this.f7837a, 0L, j, 0L, 0L);
            case 6:
                return m6037K(this.f7837a, j, 0L, 0L, 0L);
            case 7:
                C2242g c2242gM6039V3 = m6039V(this.f7837a.mo5949d(j / 256, (TemporalUnit) ChronoUnit.DAYS), this.f7838b);
                return c2242gM6039V3.m6037K(c2242gM6039V3.f7837a, (j % 256) * 12, 0L, 0L, 0L);
            default:
                return m6039V(this.f7837a.mo5949d(j, temporalUnit), this.f7838b);
        }
    }

    @Override // p008j$.time.chrono.InterfaceC2238e
    /* JADX INFO: renamed from: J */
    public final ChronoZonedDateTime mo5958J(ZoneId zoneId) {
        return C2250k.m6044F(zoneId, null, this);
    }

    /* JADX INFO: renamed from: K */
    public final C2242g m6037K(InterfaceC2232b interfaceC2232b, long j, long j2, long j3, long j4) {
        long j5 = j | j2 | j3 | j4;
        C2297k c2297k = this.f7838b;
        if (j5 == 0) {
            return m6039V(interfaceC2232b, c2297k);
        }
        long j6 = j / 24;
        long j7 = ((j2 % 1440) * 60000000000L) + ((j3 % 86400) * C0104C.NANOS_PER_SECOND) + (j4 % 86400000000000L);
        long jM6151j0 = c2297k.m6151j0();
        long j8 = ((j % 24) * 3600000000000L) + j7 + jM6151j0;
        long jFloorDiv = Math.floorDiv(j8, 86400000000000L) + j6 + (j2 / 1440) + (j3 / 86400) + (j4 / 86400000000000L);
        long jFloorMod = Math.floorMod(j8, 86400000000000L);
        return m6039V(interfaceC2232b.mo5949d(jFloorDiv, (TemporalUnit) ChronoUnit.DAYS), jFloorMod == jM6151j0 ? this.f7838b : C2297k.m6143b0(jFloorMod));
    }

    @Override // p008j$.time.temporal.InterfaceC2318l
    /* JADX INFO: renamed from: N, reason: merged with bridge method [inline-methods] */
    public final C2242g mo5948c(long j, InterfaceC2323q interfaceC2323q) {
        if (!(interfaceC2323q instanceof EnumC2307a)) {
            return m6035s(this.f7837a.mo6024f(), interfaceC2323q.mo6169b0(this, j));
        }
        boolean zM6171e0 = ((EnumC2307a) interfaceC2323q).m6171e0();
        InterfaceC2232b interfaceC2232b = this.f7837a;
        return zM6171e0 ? m6039V(interfaceC2232b, this.f7838b.mo5948c(j, interfaceC2323q)) : m6039V(interfaceC2232b.mo5948c(j, interfaceC2323q), this.f7838b);
    }

    /* JADX INFO: renamed from: V */
    public final C2242g m6039V(InterfaceC2318l interfaceC2318l, C2297k c2297k) {
        InterfaceC2232b interfaceC2232b = this.f7837a;
        return (interfaceC2232b == interfaceC2318l && this.f7838b == c2297k) ? this : new C2242g(AbstractC2236d.m6032s(interfaceC2232b.mo6024f(), interfaceC2318l), c2297k);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof InterfaceC2238e) && compareTo((InterfaceC2238e) obj) == 0;
    }

    @Override // p008j$.time.temporal.InterfaceC2319m
    /* JADX INFO: renamed from: g */
    public final int mo5951g(InterfaceC2323q interfaceC2323q) {
        if (interfaceC2323q instanceof EnumC2307a) {
            return ((EnumC2307a) interfaceC2323q).m6171e0() ? this.f7838b.mo5951g(interfaceC2323q) : this.f7837a.mo5951g(interfaceC2323q);
        }
        return mo5967l(interfaceC2323q).m6180a(mo5953i(interfaceC2323q), interfaceC2323q);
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
        return this.f7838b.hashCode() ^ this.f7837a.hashCode();
    }

    @Override // p008j$.time.temporal.InterfaceC2319m
    /* JADX INFO: renamed from: i */
    public final long mo5953i(InterfaceC2323q interfaceC2323q) {
        if (interfaceC2323q instanceof EnumC2307a) {
            return ((EnumC2307a) interfaceC2323q).m6171e0() ? this.f7838b.mo5953i(interfaceC2323q) : this.f7837a.mo5953i(interfaceC2323q);
        }
        return interfaceC2323q.mo6168V(this);
    }

    @Override // p008j$.time.chrono.InterfaceC2238e
    /* JADX INFO: renamed from: j */
    public final C2297k mo5966j() {
        return this.f7838b;
    }

    @Override // p008j$.time.temporal.InterfaceC2318l
    /* JADX INFO: renamed from: k */
    public final InterfaceC2318l mo5994m(C2294h c2294h) {
        return m6039V(c2294h, this.f7838b);
    }

    @Override // p008j$.time.temporal.InterfaceC2319m
    /* JADX INFO: renamed from: l */
    public final C2326t mo5967l(InterfaceC2323q interfaceC2323q) {
        if (interfaceC2323q instanceof EnumC2307a) {
            return (((EnumC2307a) interfaceC2323q).m6171e0() ? this.f7838b : this.f7837a).mo5967l(interfaceC2323q);
        }
        return interfaceC2323q.mo6166F(this);
    }

    @Override // p008j$.time.chrono.InterfaceC2238e
    /* JADX INFO: renamed from: n */
    public final InterfaceC2232b mo5968n() {
        return this.f7837a;
    }

    public final String toString() {
        return this.f7837a.toString() + "T" + this.f7838b.toString();
    }
}
