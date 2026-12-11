package p008j$.time.chrono;

import p008j$.time.C2297k;
import p008j$.time.C2331y;
import p008j$.time.Instant;
import p008j$.time.ZoneId;
import p008j$.time.ZoneOffset;
import p008j$.time.chrono.InterfaceC2232b;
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
public interface ChronoZonedDateTime<D extends InterfaceC2232b> extends InterfaceC2318l, Comparable<ChronoZonedDateTime<?>> {
    /* JADX INFO: renamed from: C */
    InterfaceC2238e mo5987C();

    /* JADX INFO: renamed from: I */
    ChronoZonedDateTime mo5988I(ZoneId zoneId);

    /* JADX INFO: renamed from: O */
    ZoneId mo5991O();

    @Override // p008j$.time.temporal.InterfaceC2318l
    /* JADX INFO: renamed from: a */
    default ChronoZonedDateTime mo5946a(long j, TemporalUnit temporalUnit) {
        return C2250k.m6046s(m5999f(), super.mo5946a(j, temporalUnit));
    }

    @Override // p008j$.time.temporal.InterfaceC2319m
    /* JADX INFO: renamed from: b */
    default Object mo5947b(C2331y c2331y) {
        if (c2331y == AbstractC2324r.f8024e || c2331y == AbstractC2324r.f8020a) {
            return mo5991O();
        }
        if (c2331y == AbstractC2324r.f8023d) {
            return mo5996o();
        }
        if (c2331y == AbstractC2324r.f8026g) {
            return mo5993j();
        }
        if (c2331y == AbstractC2324r.f8021b) {
            return m5999f();
        }
        return c2331y == AbstractC2324r.f8022c ? ChronoUnit.NANOS : c2331y.m6196k(this);
    }

    @Override // p008j$.time.temporal.InterfaceC2318l
    /* JADX INFO: renamed from: c */
    ChronoZonedDateTime mo5948c(long j, InterfaceC2323q interfaceC2323q);

    /* JADX INFO: renamed from: c0 */
    default long m5998c0() {
        return ((mo5995n().mo6019P() * 86400) + ((long) mo5993j().m6152k0())) - ((long) mo5996o().f7820b);
    }

    @Override // p008j$.time.temporal.InterfaceC2318l
    /* JADX INFO: renamed from: d */
    ChronoZonedDateTime mo5949d(long j, TemporalUnit temporalUnit);

    /* JADX INFO: renamed from: f */
    default InterfaceC2251l m5999f() {
        return mo5995n().mo6024f();
    }

    @Override // p008j$.time.temporal.InterfaceC2319m
    /* JADX INFO: renamed from: g */
    default int mo5951g(InterfaceC2323q interfaceC2323q) {
        if (!(interfaceC2323q instanceof EnumC2307a)) {
            return super.mo5951g(interfaceC2323q);
        }
        int i = AbstractC2246i.f7846a[((EnumC2307a) interfaceC2323q).ordinal()];
        if (i != 1) {
            return i != 2 ? mo5987C().mo5951g(interfaceC2323q) : mo5996o().f7820b;
        }
        throw new C2325s("Invalid field 'InstantSeconds' for get() method, use getLong() instead");
    }

    @Override // p008j$.time.temporal.InterfaceC2319m
    /* JADX INFO: renamed from: i */
    default long mo5953i(InterfaceC2323q interfaceC2323q) {
        if (!(interfaceC2323q instanceof EnumC2307a)) {
            return interfaceC2323q.mo6168V(this);
        }
        int i = AbstractC2246i.f7846a[((EnumC2307a) interfaceC2323q).ordinal()];
        if (i != 1) {
            return i != 2 ? mo5987C().mo5953i(interfaceC2323q) : mo5996o().f7820b;
        }
        return m5998c0();
    }

    /* JADX INFO: renamed from: j */
    default C2297k mo5993j() {
        return mo5987C().mo5966j();
    }

    @Override // p008j$.time.temporal.InterfaceC2319m
    /* JADX INFO: renamed from: l */
    default C2326t mo5967l(InterfaceC2323q interfaceC2323q) {
        if (interfaceC2323q instanceof EnumC2307a) {
            return (interfaceC2323q == EnumC2307a.INSTANT_SECONDS || interfaceC2323q == EnumC2307a.OFFSET_SECONDS) ? ((EnumC2307a) interfaceC2323q).f8004b : mo5987C().mo5967l(interfaceC2323q);
        }
        return interfaceC2323q.mo6166F(this);
    }

    @Override // p008j$.time.temporal.InterfaceC2318l
    /* JADX INFO: renamed from: m */
    default ChronoZonedDateTime mo5994m(InterfaceC2320n interfaceC2320n) {
        return C2250k.m6046s(m5999f(), interfaceC2320n.mo5950e(this));
    }

    /* JADX INFO: renamed from: n */
    default InterfaceC2232b mo5995n() {
        return mo5987C().mo5968n();
    }

    /* JADX INFO: renamed from: o */
    ZoneOffset mo5996o();

    default Instant toInstant() {
        return Instant.ofEpochSecond(m5998c0(), mo5993j().f7980d);
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    default int compareTo(ChronoZonedDateTime chronoZonedDateTime) {
        int iCompare = Long.compare(m5998c0(), chronoZonedDateTime.m5998c0());
        return (iCompare == 0 && (iCompare = mo5993j().f7980d - chronoZonedDateTime.mo5993j().f7980d) == 0 && (iCompare = mo5987C().compareTo(chronoZonedDateTime.mo5987C())) == 0 && (iCompare = mo5991O().getId().compareTo(chronoZonedDateTime.mo5991O().getId())) == 0) ? ((AbstractC2230a) m5999f()).getId().compareTo(chronoZonedDateTime.m5999f().getId()) : iCompare;
    }
}
