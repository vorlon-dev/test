package p008j$.time.chrono;

import p008j$.time.C2297k;
import p008j$.time.C2331y;
import p008j$.time.temporal.AbstractC2324r;
import p008j$.time.temporal.ChronoUnit;
import p008j$.time.temporal.EnumC2307a;
import p008j$.time.temporal.InterfaceC2318l;
import p008j$.time.temporal.InterfaceC2320n;
import p008j$.time.temporal.InterfaceC2322p;
import p008j$.time.temporal.InterfaceC2323q;
import p008j$.time.temporal.TemporalUnit;

/* JADX INFO: renamed from: j$.time.chrono.b */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes2.dex */
public interface InterfaceC2232b extends InterfaceC2318l, InterfaceC2320n, Comparable {
    /* JADX INFO: renamed from: P */
    default long mo6019P() {
        return mo5953i(EnumC2307a.EPOCH_DAY);
    }

    /* JADX INFO: renamed from: Q */
    default InterfaceC2238e mo6020Q(C2297k c2297k) {
        return new C2242g(this, c2297k);
    }

    /* JADX INFO: renamed from: S */
    default InterfaceC2252m mo6021S() {
        return mo6024f().mo6010G(mo5951g(EnumC2307a.ERA));
    }

    /* JADX INFO: renamed from: X */
    InterfaceC2232b mo6022X(InterfaceC2322p interfaceC2322p);

    @Override // p008j$.time.temporal.InterfaceC2318l
    /* JADX INFO: renamed from: a */
    default InterfaceC2232b mo5946a(long j, TemporalUnit temporalUnit) {
        return AbstractC2236d.m6032s(mo6024f(), super.mo5946a(j, temporalUnit));
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a0 */
    default int compareTo(InterfaceC2232b interfaceC2232b) {
        int iCompare = Long.compare(mo6019P(), interfaceC2232b.mo6019P());
        if (iCompare != 0) {
            return iCompare;
        }
        return ((AbstractC2230a) mo6024f()).getId().compareTo(interfaceC2232b.mo6024f().getId());
    }

    @Override // p008j$.time.temporal.InterfaceC2319m
    /* JADX INFO: renamed from: b */
    default Object mo5947b(C2331y c2331y) {
        if (c2331y == AbstractC2324r.f8020a || c2331y == AbstractC2324r.f8024e || c2331y == AbstractC2324r.f8023d || c2331y == AbstractC2324r.f8026g) {
            return null;
        }
        if (c2331y == AbstractC2324r.f8021b) {
            return mo6024f();
        }
        return c2331y == AbstractC2324r.f8022c ? ChronoUnit.DAYS : c2331y.m6196k(this);
    }

    @Override // p008j$.time.temporal.InterfaceC2318l
    /* JADX INFO: renamed from: c */
    InterfaceC2232b mo5948c(long j, InterfaceC2323q interfaceC2323q);

    @Override // p008j$.time.temporal.InterfaceC2318l
    /* JADX INFO: renamed from: d */
    InterfaceC2232b mo5949d(long j, TemporalUnit temporalUnit);

    @Override // p008j$.time.temporal.InterfaceC2320n
    /* JADX INFO: renamed from: e */
    default InterfaceC2318l mo5950e(InterfaceC2318l interfaceC2318l) {
        return interfaceC2318l.mo5948c(mo6019P(), EnumC2307a.EPOCH_DAY);
    }

    boolean equals(Object obj);

    /* JADX INFO: renamed from: f */
    InterfaceC2251l mo6024f();

    @Override // p008j$.time.temporal.InterfaceC2319m
    /* JADX INFO: renamed from: h */
    default boolean mo5952h(InterfaceC2323q interfaceC2323q) {
        if (interfaceC2323q instanceof EnumC2307a) {
            return ((EnumC2307a) interfaceC2323q).isDateBased();
        }
        return interfaceC2323q != null && interfaceC2323q.mo6172s(this);
    }

    int hashCode();

    /* JADX INFO: renamed from: m */
    InterfaceC2232b mo5994m(InterfaceC2320n interfaceC2320n);

    String toString();
}
