package p008j$.time.temporal;

import java.util.Objects;
import p008j$.time.AbstractC2229c;
import p008j$.time.C2228b;
import p008j$.time.C2331y;

/* JADX INFO: renamed from: j$.time.temporal.m */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes2.dex */
public interface InterfaceC2319m {
    /* JADX INFO: renamed from: b */
    default Object mo5947b(C2331y c2331y) {
        if (c2331y == AbstractC2324r.f8020a || c2331y == AbstractC2324r.f8021b || c2331y == AbstractC2324r.f8022c) {
            return null;
        }
        return c2331y.m6196k(this);
    }

    /* JADX INFO: renamed from: g */
    default int mo5951g(InterfaceC2323q interfaceC2323q) {
        C2326t c2326tMo5967l = mo5967l(interfaceC2323q);
        if (!c2326tMo5967l.m6183d()) {
            throw new C2325s("Invalid field " + interfaceC2323q + " for get() method, use getLong() instead");
        }
        long jMo5953i = mo5953i(interfaceC2323q);
        if (c2326tMo5967l.m6184e(jMo5953i)) {
            return (int) jMo5953i;
        }
        throw new C2228b("Invalid value for " + interfaceC2323q + " (valid values " + c2326tMo5967l + "): " + jMo5953i);
    }

    /* JADX INFO: renamed from: h */
    boolean mo5952h(InterfaceC2323q interfaceC2323q);

    /* JADX INFO: renamed from: i */
    long mo5953i(InterfaceC2323q interfaceC2323q);

    /* JADX INFO: renamed from: l */
    default C2326t mo5967l(InterfaceC2323q interfaceC2323q) {
        if (!(interfaceC2323q instanceof EnumC2307a)) {
            Objects.requireNonNull(interfaceC2323q, "field");
            return interfaceC2323q.mo6166F(this);
        }
        if (mo5952h(interfaceC2323q)) {
            return ((EnumC2307a) interfaceC2323q).f8004b;
        }
        throw new C2325s(AbstractC2229c.m5997a("Unsupported field: ", interfaceC2323q));
    }
}
