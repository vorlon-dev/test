package p008j$.time.format;

import java.util.Objects;
import p008j$.time.C2228b;
import p008j$.time.ZoneId;
import p008j$.time.chrono.C2258s;
import p008j$.time.chrono.InterfaceC2232b;
import p008j$.time.chrono.InterfaceC2251l;
import p008j$.time.temporal.AbstractC2324r;
import p008j$.time.temporal.EnumC2307a;
import p008j$.time.temporal.InterfaceC2319m;
import p008j$.time.temporal.InterfaceC2323q;

/* JADX INFO: renamed from: j$.time.format.r */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes2.dex */
public final class C2286r {

    /* JADX INFO: renamed from: a */
    public final InterfaceC2319m f7948a;

    /* JADX INFO: renamed from: b */
    public final DateTimeFormatter f7949b;

    /* JADX INFO: renamed from: c */
    public int f7950c;

    public C2286r(InterfaceC2319m interfaceC2319m, DateTimeFormatter dateTimeFormatter) {
        InterfaceC2251l interfaceC2251l = dateTimeFormatter.f7900e;
        if (interfaceC2251l != null) {
            InterfaceC2251l interfaceC2251l2 = (InterfaceC2251l) interfaceC2319m.mo5947b(AbstractC2324r.f8021b);
            ZoneId zoneId = (ZoneId) interfaceC2319m.mo5947b(AbstractC2324r.f8020a);
            InterfaceC2232b interfaceC2232bMo6012L = null;
            interfaceC2251l = Objects.equals(interfaceC2251l, interfaceC2251l2) ? null : interfaceC2251l;
            if (interfaceC2251l != null) {
                InterfaceC2251l interfaceC2251l3 = interfaceC2251l != null ? interfaceC2251l : interfaceC2251l2;
                if (interfaceC2251l != null) {
                    if (interfaceC2319m.mo5952h(EnumC2307a.EPOCH_DAY)) {
                        interfaceC2232bMo6012L = interfaceC2251l3.mo6012L(interfaceC2319m);
                    } else if (interfaceC2251l != C2258s.f7872c || interfaceC2251l2 != null) {
                        for (EnumC2307a enumC2307a : EnumC2307a.values()) {
                            if (enumC2307a.isDateBased() && interfaceC2319m.mo5952h(enumC2307a)) {
                                throw new C2228b("Unable to apply override chronology '" + interfaceC2251l + "' because the temporal object being formatted contains date fields but does not represent a whole date: " + interfaceC2319m);
                            }
                        }
                    }
                }
                interfaceC2319m = new C2285q(interfaceC2232bMo6012L, interfaceC2319m, interfaceC2251l3, zoneId);
            }
        }
        this.f7948a = interfaceC2319m;
        this.f7949b = dateTimeFormatter;
    }

    /* JADX INFO: renamed from: a */
    public final Long m6109a(InterfaceC2323q interfaceC2323q) {
        int i = this.f7950c;
        InterfaceC2319m interfaceC2319m = this.f7948a;
        if (i <= 0 || interfaceC2319m.mo5952h(interfaceC2323q)) {
            return Long.valueOf(interfaceC2319m.mo5953i(interfaceC2323q));
        }
        return null;
    }

    public final String toString() {
        return this.f7948a.toString();
    }
}
