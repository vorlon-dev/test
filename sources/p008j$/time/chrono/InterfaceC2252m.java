package p008j$.time.chrono;

import p008j$.time.AbstractC2229c;
import p008j$.time.C2331y;
import p008j$.time.temporal.AbstractC2324r;
import p008j$.time.temporal.C2325s;
import p008j$.time.temporal.ChronoUnit;
import p008j$.time.temporal.EnumC2307a;
import p008j$.time.temporal.InterfaceC2318l;
import p008j$.time.temporal.InterfaceC2319m;
import p008j$.time.temporal.InterfaceC2320n;
import p008j$.time.temporal.InterfaceC2323q;

/* JADX INFO: renamed from: j$.time.chrono.m */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes2.dex */
public interface InterfaceC2252m extends InterfaceC2319m, InterfaceC2320n {
    @Override // p008j$.time.temporal.InterfaceC2319m
    /* JADX INFO: renamed from: b */
    default Object mo5947b(C2331y c2331y) {
        return c2331y == AbstractC2324r.f8022c ? ChronoUnit.ERAS : super.mo5947b(c2331y);
    }

    @Override // p008j$.time.temporal.InterfaceC2320n
    /* JADX INFO: renamed from: e */
    default InterfaceC2318l mo5950e(InterfaceC2318l interfaceC2318l) {
        return interfaceC2318l.mo5948c(getValue(), EnumC2307a.ERA);
    }

    @Override // p008j$.time.temporal.InterfaceC2319m
    /* JADX INFO: renamed from: g */
    default int mo5951g(InterfaceC2323q interfaceC2323q) {
        return interfaceC2323q == EnumC2307a.ERA ? getValue() : super.mo5951g(interfaceC2323q);
    }

    int getValue();

    @Override // p008j$.time.temporal.InterfaceC2319m
    /* JADX INFO: renamed from: h */
    default boolean mo5952h(InterfaceC2323q interfaceC2323q) {
        if (interfaceC2323q instanceof EnumC2307a) {
            return interfaceC2323q == EnumC2307a.ERA;
        }
        return interfaceC2323q != null && interfaceC2323q.mo6172s(this);
    }

    @Override // p008j$.time.temporal.InterfaceC2319m
    /* JADX INFO: renamed from: i */
    default long mo5953i(InterfaceC2323q interfaceC2323q) {
        if (interfaceC2323q == EnumC2307a.ERA) {
            return getValue();
        }
        if (interfaceC2323q instanceof EnumC2307a) {
            throw new C2325s(AbstractC2229c.m5997a("Unsupported field: ", interfaceC2323q));
        }
        return interfaceC2323q.mo6168V(this);
    }
}
