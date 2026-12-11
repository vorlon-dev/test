package p008j$.time.chrono;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import p008j$.desugar.sun.nio.p009fs.AbstractC2148g;
import p008j$.nio.file.C2207k;
import p008j$.time.C2227a;
import p008j$.time.C2294h;
import p008j$.time.C2327u;
import p008j$.time.EnumC2299m;
import p008j$.time.Instant;
import p008j$.time.LocalDateTime;
import p008j$.time.ZoneId;
import p008j$.time.ZonedDateTime;
import p008j$.time.format.EnumC2290v;
import p008j$.time.temporal.C2326t;
import p008j$.time.temporal.EnumC2307a;
import p008j$.time.temporal.InterfaceC2319m;

/* JADX INFO: renamed from: j$.time.chrono.s */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes2.dex */
public final class C2258s extends AbstractC2230a implements Serializable {

    /* JADX INFO: renamed from: c */
    public static final C2258s f7872c = new C2258s();
    private static final long serialVersionUID = -1440403870442975015L;

    private C2258s() {
    }

    /* JADX INFO: renamed from: d0 */
    public static boolean m6061d0(long j) {
        if ((3 & j) == 0) {
            return j % 100 != 0 || j % 400 == 0;
        }
        return false;
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    @Override // p008j$.time.chrono.InterfaceC2251l
    /* JADX INFO: renamed from: D */
    public final C2326t mo6008D(EnumC2307a enumC2307a) {
        return enumC2307a.f8004b;
    }

    @Override // p008j$.time.chrono.InterfaceC2251l
    /* JADX INFO: renamed from: E */
    public final List mo6009E() {
        return AbstractC2148g.m5842m(EnumC2259t.values());
    }

    @Override // p008j$.time.chrono.InterfaceC2251l
    /* JADX INFO: renamed from: G */
    public final InterfaceC2252m mo6010G(int i) {
        if (i == 0) {
            return EnumC2259t.BCE;
        }
        if (i == 1) {
            return EnumC2259t.f7873CE;
        }
        C2207k.m5928b("Invalid era: ", i);
        return null;
    }

    @Override // p008j$.time.chrono.InterfaceC2251l
    /* JADX INFO: renamed from: H */
    public final int mo6011H(InterfaceC2252m interfaceC2252m, int i) {
        if (interfaceC2252m instanceof EnumC2259t) {
            return interfaceC2252m == EnumC2259t.f7873CE ? i : 1 - i;
        }
        throw new ClassCastException("Era must be IsoEra");
    }

    @Override // p008j$.time.chrono.InterfaceC2251l
    /* JADX INFO: renamed from: L */
    public final InterfaceC2232b mo6012L(InterfaceC2319m interfaceC2319m) {
        return C2294h.m6119K(interfaceC2319m);
    }

    @Override // p008j$.time.chrono.InterfaceC2251l
    /* JADX INFO: renamed from: M */
    public final InterfaceC2238e mo6049M(LocalDateTime localDateTime) {
        return LocalDateTime.m5955F(localDateTime);
    }

    @Override // p008j$.time.chrono.AbstractC2230a
    /* JADX INFO: renamed from: N */
    public final void mo6004N(Map map, EnumC2290v enumC2290v) {
        EnumC2307a enumC2307a = EnumC2307a.PROLEPTIC_MONTH;
        Long l = (Long) map.remove(enumC2307a);
        if (l != null) {
            if (enumC2290v != EnumC2290v.LENIENT) {
                enumC2307a.m6170d0(l.longValue());
            }
            AbstractC2230a.m6003s(map, EnumC2307a.MONTH_OF_YEAR, ((int) Math.floorMod(l.longValue(), 12L)) + 1);
            AbstractC2230a.m6003s(map, EnumC2307a.YEAR, Math.floorDiv(l.longValue(), 12L));
        }
    }

    @Override // p008j$.time.chrono.InterfaceC2251l
    /* JADX INFO: renamed from: R */
    public final InterfaceC2232b mo6013R() {
        return C2294h.m6119K(C2294h.m6120g0(new C2227a(ZoneId.systemDefault())));
    }

    @Override // p008j$.time.chrono.AbstractC2230a
    /* JADX INFO: renamed from: V */
    public final InterfaceC2232b mo6005V(Map map, EnumC2290v enumC2290v) {
        EnumC2307a enumC2307a = EnumC2307a.YEAR;
        int iM6180a = enumC2307a.f8004b.m6180a(((Long) map.remove(enumC2307a)).longValue(), enumC2307a);
        boolean z = true;
        if (enumC2290v == EnumC2290v.LENIENT) {
            return C2294h.m6121h0(iM6180a, 1, 1).m6133m0(Math.subtractExact(((Long) map.remove(EnumC2307a.MONTH_OF_YEAR)).longValue(), 1L)).m6132l0(Math.subtractExact(((Long) map.remove(EnumC2307a.DAY_OF_MONTH)).longValue(), 1L));
        }
        EnumC2307a enumC2307a2 = EnumC2307a.MONTH_OF_YEAR;
        int iM6180a2 = enumC2307a2.f8004b.m6180a(((Long) map.remove(enumC2307a2)).longValue(), enumC2307a2);
        EnumC2307a enumC2307a3 = EnumC2307a.DAY_OF_MONTH;
        int iM6180a3 = enumC2307a3.f8004b.m6180a(((Long) map.remove(enumC2307a3)).longValue(), enumC2307a3);
        if (enumC2290v == EnumC2290v.SMART) {
            if (iM6180a2 == 4 || iM6180a2 == 6 || iM6180a2 == 9 || iM6180a2 == 11) {
                iM6180a3 = Math.min(iM6180a3, 30);
            } else if (iM6180a2 == 2) {
                EnumC2299m enumC2299m = EnumC2299m.FEBRUARY;
                long j = iM6180a;
                int i = C2327u.f8031b;
                if ((3 & j) != 0 || (j % 100 == 0 && j % 400 != 0)) {
                    z = false;
                }
                iM6180a3 = Math.min(iM6180a3, enumC2299m.m6158F(z));
            }
        }
        return C2294h.m6121h0(iM6180a, iM6180a2, iM6180a3);
    }

    @Override // p008j$.time.chrono.InterfaceC2251l
    /* JADX INFO: renamed from: W */
    public final InterfaceC2232b mo6014W(int i, int i2, int i3) {
        return C2294h.m6121h0(i, i2, i3);
    }

    @Override // p008j$.time.chrono.AbstractC2230a, p008j$.time.chrono.InterfaceC2251l
    /* JADX INFO: renamed from: Y */
    public final InterfaceC2232b mo6006Y(Map map, EnumC2290v enumC2290v) {
        return (C2294h) super.mo6006Y(map, enumC2290v);
    }

    @Override // p008j$.time.chrono.InterfaceC2251l
    /* JADX INFO: renamed from: Z */
    public final ChronoZonedDateTime mo6015Z(Instant instant, ZoneId zoneId) {
        Objects.requireNonNull(instant, "instant");
        Objects.requireNonNull(zoneId, "zone");
        return ZonedDateTime.m5986s(instant.getEpochSecond(), instant.getNano(), zoneId);
    }

    @Override // p008j$.time.chrono.AbstractC2230a
    /* JADX INFO: renamed from: b0 */
    public final InterfaceC2232b mo6007b0(Map map, EnumC2290v enumC2290v) {
        EnumC2307a enumC2307a = EnumC2307a.YEAR_OF_ERA;
        Long l = (Long) map.remove(enumC2307a);
        if (l != null) {
            if (enumC2290v != EnumC2290v.LENIENT) {
                enumC2307a.m6170d0(l.longValue());
            }
            Long l2 = (Long) map.remove(EnumC2307a.ERA);
            if (l2 == null) {
                EnumC2307a enumC2307a2 = EnumC2307a.YEAR;
                Long l3 = (Long) map.get(enumC2307a2);
                if (enumC2290v != EnumC2290v.STRICT) {
                    AbstractC2230a.m6003s(map, enumC2307a2, (l3 == null || l3.longValue() > 0) ? l.longValue() : Math.subtractExact(1L, l.longValue()));
                } else if (l3 != null) {
                    long jLongValue = l3.longValue();
                    long jLongValue2 = l.longValue();
                    if (jLongValue <= 0) {
                        jLongValue2 = Math.subtractExact(1L, jLongValue2);
                    }
                    AbstractC2230a.m6003s(map, enumC2307a2, jLongValue2);
                } else {
                    map.put(enumC2307a, l);
                }
            } else if (l2.longValue() == 1) {
                AbstractC2230a.m6003s(map, EnumC2307a.YEAR, l.longValue());
            } else {
                if (l2.longValue() != 0) {
                    C2207k.m5934h("Invalid value for era: ", l2);
                    return null;
                }
                AbstractC2230a.m6003s(map, EnumC2307a.YEAR, Math.subtractExact(1L, l.longValue()));
            }
        } else {
            EnumC2307a enumC2307a3 = EnumC2307a.ERA;
            if (map.containsKey(enumC2307a3)) {
                enumC2307a3.m6170d0(((Long) map.get(enumC2307a3)).longValue());
            }
        }
        return null;
    }

    @Override // p008j$.time.chrono.InterfaceC2251l
    public final String getId() {
        return "ISO";
    }

    @Override // p008j$.time.chrono.InterfaceC2251l
    /* JADX INFO: renamed from: p */
    public final InterfaceC2232b mo6016p(long j) {
        return C2294h.m6122i0(j);
    }

    @Override // p008j$.time.chrono.InterfaceC2251l
    /* JADX INFO: renamed from: w */
    public final String mo6017w() {
        return "iso8601";
    }

    public Object writeReplace() {
        return new C2239e0((byte) 1, this);
    }

    @Override // p008j$.time.chrono.InterfaceC2251l
    /* JADX INFO: renamed from: y */
    public final InterfaceC2232b mo6018y(int i, int i2) {
        return C2294h.m6123j0(i, i2);
    }
}
