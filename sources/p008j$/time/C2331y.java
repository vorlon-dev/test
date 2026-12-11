package p008j$.time;

import p008j$.time.chrono.InterfaceC2251l;
import p008j$.time.temporal.AbstractC2324r;
import p008j$.time.temporal.EnumC2307a;
import p008j$.time.temporal.InterfaceC2318l;
import p008j$.time.temporal.InterfaceC2319m;
import p008j$.time.temporal.InterfaceC2320n;
import p008j$.time.temporal.TemporalUnit;

/* JADX INFO: renamed from: j$.time.y */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C2331y implements InterfaceC2320n {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f8041a;

    public /* synthetic */ C2331y(int i) {
        this.f8041a = i;
    }

    @Override // p008j$.time.temporal.InterfaceC2320n
    /* JADX INFO: renamed from: e */
    public InterfaceC2318l mo5950e(InterfaceC2318l interfaceC2318l) {
        EnumC2307a enumC2307a = EnumC2307a.DAY_OF_MONTH;
        return interfaceC2318l.mo5948c(interfaceC2318l.mo5967l(enumC2307a).f8030d, enumC2307a);
    }

    /* JADX INFO: renamed from: k */
    public Object m6196k(InterfaceC2319m interfaceC2319m) {
        int i = this.f8041a;
        C2331y c2331y = AbstractC2324r.f8020a;
        switch (i) {
            case 0:
                if (interfaceC2319m instanceof ZonedDateTime) {
                    return (ZonedDateTime) interfaceC2319m;
                }
                try {
                    ZoneId zoneIdM5976s = ZoneId.m5976s(interfaceC2319m);
                    EnumC2307a enumC2307a = EnumC2307a.INSTANT_SECONDS;
                    interfaceC2319m = interfaceC2319m.mo5952h(enumC2307a) ? ZonedDateTime.m5986s(interfaceC2319m.mo5953i(enumC2307a), interfaceC2319m.mo5951g(EnumC2307a.NANO_OF_SECOND), zoneIdM5976s) : ZonedDateTime.m5985F(LocalDateTime.m5956N(C2294h.m6119K(interfaceC2319m), C2297k.m6141K(interfaceC2319m)), zoneIdM5976s, null);
                    return interfaceC2319m;
                } catch (C2228b e) {
                    throw new C2228b("Unable to obtain ZonedDateTime from TemporalAccessor: " + interfaceC2319m + " of type " + interfaceC2319m.getClass().getName(), e);
                }
            case 1:
                ZoneId zoneId = (ZoneId) interfaceC2319m.mo5947b(c2331y);
                if (zoneId == null || (zoneId instanceof ZoneOffset)) {
                    return null;
                }
                return zoneId;
            case 2:
            default:
                EnumC2307a enumC2307a2 = EnumC2307a.NANO_OF_DAY;
                if (interfaceC2319m.mo5952h(enumC2307a2)) {
                    return C2297k.m6143b0(interfaceC2319m.mo5953i(enumC2307a2));
                }
                return null;
            case 3:
                return (ZoneId) interfaceC2319m.mo5947b(c2331y);
            case 4:
                return (InterfaceC2251l) interfaceC2319m.mo5947b(AbstractC2324r.f8021b);
            case 5:
                return (TemporalUnit) interfaceC2319m.mo5947b(AbstractC2324r.f8022c);
            case 6:
                EnumC2307a enumC2307a3 = EnumC2307a.OFFSET_SECONDS;
                if (interfaceC2319m.mo5952h(enumC2307a3)) {
                    return ZoneOffset.m5981f0(interfaceC2319m.mo5951g(enumC2307a3));
                }
                return null;
            case 7:
                ZoneId zoneId2 = (ZoneId) interfaceC2319m.mo5947b(c2331y);
                return zoneId2 != null ? zoneId2 : (ZoneId) interfaceC2319m.mo5947b(AbstractC2324r.f8023d);
            case 8:
                EnumC2307a enumC2307a4 = EnumC2307a.EPOCH_DAY;
                if (interfaceC2319m.mo5952h(enumC2307a4)) {
                    return C2294h.m6122i0(interfaceC2319m.mo5953i(enumC2307a4));
                }
                return null;
        }
    }

    public String toString() {
        switch (this.f8041a) {
            case 3:
                return "ZoneId";
            case 4:
                return "Chronology";
            case 5:
                return "Precision";
            case 6:
                return "ZoneOffset";
            case 7:
                return "Zone";
            case 8:
                return "LocalDate";
            case 9:
                return "LocalTime";
            default:
                return super.toString();
        }
    }
}
