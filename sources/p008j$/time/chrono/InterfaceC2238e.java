package p008j$.time.chrono;

import java.util.Objects;
import p008j$.time.C2297k;
import p008j$.time.C2331y;
import p008j$.time.ZoneId;
import p008j$.time.ZoneOffset;
import p008j$.time.temporal.AbstractC2324r;
import p008j$.time.temporal.ChronoUnit;
import p008j$.time.temporal.EnumC2307a;
import p008j$.time.temporal.InterfaceC2318l;
import p008j$.time.temporal.InterfaceC2320n;
import p008j$.time.temporal.TemporalUnit;

/* JADX INFO: renamed from: j$.time.chrono.e */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes2.dex */
public interface InterfaceC2238e extends InterfaceC2318l, InterfaceC2320n, Comparable {
    /* JADX INFO: renamed from: A */
    default long m6033A(ZoneOffset zoneOffset) {
        Objects.requireNonNull(zoneOffset, "offset");
        return ((mo5968n().mo6019P() * 86400) + ((long) mo5966j().m6152k0())) - ((long) zoneOffset.f7820b);
    }

    /* JADX INFO: renamed from: J */
    ChronoZonedDateTime mo5958J(ZoneId zoneId);

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: U */
    default int compareTo(InterfaceC2238e interfaceC2238e) {
        int iCompareTo = mo5968n().compareTo(interfaceC2238e.mo5968n());
        return (iCompareTo == 0 && (iCompareTo = mo5966j().compareTo(interfaceC2238e.mo5966j())) == 0) ? ((AbstractC2230a) m6034f()).getId().compareTo(interfaceC2238e.m6034f().getId()) : iCompareTo;
    }

    @Override // p008j$.time.temporal.InterfaceC2318l
    /* JADX INFO: renamed from: a */
    default InterfaceC2238e mo5946a(long j, TemporalUnit temporalUnit) {
        return C2242g.m6035s(m6034f(), super.mo5946a(j, temporalUnit));
    }

    @Override // p008j$.time.temporal.InterfaceC2319m
    /* JADX INFO: renamed from: b */
    default Object mo5947b(C2331y c2331y) {
        if (c2331y == AbstractC2324r.f8020a || c2331y == AbstractC2324r.f8024e || c2331y == AbstractC2324r.f8023d) {
            return null;
        }
        if (c2331y == AbstractC2324r.f8026g) {
            return mo5966j();
        }
        if (c2331y == AbstractC2324r.f8021b) {
            return m6034f();
        }
        return c2331y == AbstractC2324r.f8022c ? ChronoUnit.NANOS : c2331y.m6196k(this);
    }

    @Override // p008j$.time.temporal.InterfaceC2320n
    /* JADX INFO: renamed from: e */
    default InterfaceC2318l mo5950e(InterfaceC2318l interfaceC2318l) {
        return interfaceC2318l.mo5948c(mo5968n().mo6019P(), EnumC2307a.EPOCH_DAY).mo5948c(mo5966j().m6151j0(), EnumC2307a.NANO_OF_DAY);
    }

    /* JADX INFO: renamed from: f */
    default InterfaceC2251l m6034f() {
        return mo5968n().mo6024f();
    }

    /* JADX INFO: renamed from: j */
    C2297k mo5966j();

    /* JADX INFO: renamed from: n */
    InterfaceC2232b mo5968n();
}
