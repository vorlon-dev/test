package p008j$.time.chrono;

import io.ktor.sse.ServerSentEventKt;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import p008j$.nio.file.C2207k;
import p008j$.time.C2228b;
import p008j$.time.C2331y;
import p008j$.time.EnumC2266d;
import p008j$.time.format.EnumC2290v;
import p008j$.time.temporal.C2321o;
import p008j$.time.temporal.ChronoUnit;
import p008j$.time.temporal.EnumC2307a;
import p008j$.time.temporal.InterfaceC2323q;
import p008j$.time.temporal.TemporalUnit;

/* JADX INFO: renamed from: j$.time.chrono.a */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC2230a implements InterfaceC2251l {

    /* JADX INFO: renamed from: a */
    public static final ConcurrentHashMap f7826a = new ConcurrentHashMap();

    /* JADX INFO: renamed from: b */
    public static final ConcurrentHashMap f7827b = new ConcurrentHashMap();

    static {
        new Locale("ja", "JP", "JP");
    }

    /* JADX INFO: renamed from: F */
    public static InterfaceC2251l m6001F(InterfaceC2251l interfaceC2251l, String str) {
        String strMo6017w;
        InterfaceC2251l interfaceC2251l2 = (InterfaceC2251l) f7826a.putIfAbsent(str, interfaceC2251l);
        if (interfaceC2251l2 == null && (strMo6017w = interfaceC2251l.mo6017w()) != null) {
            f7827b.putIfAbsent(strMo6017w, interfaceC2251l);
        }
        return interfaceC2251l2;
    }

    /* JADX INFO: renamed from: K */
    public static InterfaceC2232b m6002K(InterfaceC2232b interfaceC2232b, long j, long j2, long j3) {
        long j4;
        InterfaceC2232b interfaceC2232bMo5949d = interfaceC2232b.mo5949d(j, (TemporalUnit) ChronoUnit.MONTHS);
        ChronoUnit chronoUnit = ChronoUnit.WEEKS;
        InterfaceC2232b interfaceC2232bMo5949d2 = interfaceC2232bMo5949d.mo5949d(j2, (TemporalUnit) chronoUnit);
        if (j3 <= 7) {
            if (j3 < 1) {
                interfaceC2232bMo5949d2 = interfaceC2232bMo5949d2.mo5949d(Math.subtractExact(j3, 7L) / 7, (TemporalUnit) chronoUnit);
                j4 = (j3 + 6) % 7;
            }
            return interfaceC2232bMo5949d2.mo5994m(new C2321o(EnumC2266d.m6069s((int) j3).getValue(), 0));
        }
        long j5 = j3 - 1;
        interfaceC2232bMo5949d2 = interfaceC2232bMo5949d2.mo5949d(j5 / 7, (TemporalUnit) chronoUnit);
        j4 = j5 % 7;
        j3 = j4 + 1;
        return interfaceC2232bMo5949d2.mo5994m(new C2321o(EnumC2266d.m6069s((int) j3).getValue(), 0));
    }

    /* JADX INFO: renamed from: s */
    public static void m6003s(Map map, EnumC2307a enumC2307a, long j) {
        Long l = (Long) map.get(enumC2307a);
        if (l == null || l.longValue() == j) {
            map.put(enumC2307a, Long.valueOf(j));
            return;
        }
        throw new C2228b("Conflict found: " + enumC2307a + ServerSentEventKt.SPACE + l + " differs from " + enumC2307a + ServerSentEventKt.SPACE + j);
    }

    /* JADX INFO: renamed from: N */
    public void mo6004N(Map map, EnumC2290v enumC2290v) {
        EnumC2307a enumC2307a = EnumC2307a.PROLEPTIC_MONTH;
        Long l = (Long) map.remove(enumC2307a);
        if (l != null) {
            if (enumC2290v != EnumC2290v.LENIENT) {
                enumC2307a.m6170d0(l.longValue());
            }
            InterfaceC2232b interfaceC2232bMo5948c = mo6013R().mo5948c(1L, (InterfaceC2323q) EnumC2307a.DAY_OF_MONTH).mo5948c(l.longValue(), (InterfaceC2323q) enumC2307a);
            EnumC2307a enumC2307a2 = EnumC2307a.MONTH_OF_YEAR;
            m6003s(map, enumC2307a2, interfaceC2232bMo5948c.mo5951g(enumC2307a2));
            EnumC2307a enumC2307a3 = EnumC2307a.YEAR;
            m6003s(map, enumC2307a3, interfaceC2232bMo5948c.mo5951g(enumC2307a3));
        }
    }

    /* JADX INFO: renamed from: V */
    public InterfaceC2232b mo6005V(Map map, EnumC2290v enumC2290v) {
        EnumC2307a enumC2307a = EnumC2307a.YEAR;
        int iM6180a = mo6008D(enumC2307a).m6180a(((Long) map.remove(enumC2307a)).longValue(), enumC2307a);
        if (enumC2290v == EnumC2290v.LENIENT) {
            long jSubtractExact = Math.subtractExact(((Long) map.remove(EnumC2307a.MONTH_OF_YEAR)).longValue(), 1L);
            return mo6014W(iM6180a, 1, 1).mo5949d(jSubtractExact, (TemporalUnit) ChronoUnit.MONTHS).mo5949d(Math.subtractExact(((Long) map.remove(EnumC2307a.DAY_OF_MONTH)).longValue(), 1L), (TemporalUnit) ChronoUnit.DAYS);
        }
        EnumC2307a enumC2307a2 = EnumC2307a.MONTH_OF_YEAR;
        int iM6180a2 = mo6008D(enumC2307a2).m6180a(((Long) map.remove(enumC2307a2)).longValue(), enumC2307a2);
        EnumC2307a enumC2307a3 = EnumC2307a.DAY_OF_MONTH;
        int iM6180a3 = mo6008D(enumC2307a3).m6180a(((Long) map.remove(enumC2307a3)).longValue(), enumC2307a3);
        if (enumC2290v != EnumC2290v.SMART) {
            return mo6014W(iM6180a, iM6180a2, iM6180a3);
        }
        try {
            return mo6014W(iM6180a, iM6180a2, iM6180a3);
        } catch (C2228b unused) {
            return mo6014W(iM6180a, iM6180a2, 1).mo5994m(new C2331y(2));
        }
    }

    @Override // p008j$.time.chrono.InterfaceC2251l
    /* JADX INFO: renamed from: Y */
    public InterfaceC2232b mo6006Y(Map map, EnumC2290v enumC2290v) {
        EnumC2307a enumC2307a = EnumC2307a.EPOCH_DAY;
        if (map.containsKey(enumC2307a)) {
            return mo6016p(((Long) map.remove(enumC2307a)).longValue());
        }
        mo6004N(map, enumC2290v);
        InterfaceC2232b interfaceC2232bMo6007b0 = mo6007b0(map, enumC2290v);
        if (interfaceC2232bMo6007b0 != null) {
            return interfaceC2232bMo6007b0;
        }
        EnumC2307a enumC2307a2 = EnumC2307a.YEAR;
        if (map.containsKey(enumC2307a2)) {
            EnumC2307a enumC2307a3 = EnumC2307a.MONTH_OF_YEAR;
            if (map.containsKey(enumC2307a3)) {
                if (map.containsKey(EnumC2307a.DAY_OF_MONTH)) {
                    return mo6005V(map, enumC2290v);
                }
                EnumC2307a enumC2307a4 = EnumC2307a.ALIGNED_WEEK_OF_MONTH;
                if (map.containsKey(enumC2307a4)) {
                    EnumC2307a enumC2307a5 = EnumC2307a.ALIGNED_DAY_OF_WEEK_IN_MONTH;
                    if (map.containsKey(enumC2307a5)) {
                        int iM6180a = mo6008D(enumC2307a2).m6180a(((Long) map.remove(enumC2307a2)).longValue(), enumC2307a2);
                        if (enumC2290v == EnumC2290v.LENIENT) {
                            long jSubtractExact = Math.subtractExact(((Long) map.remove(enumC2307a3)).longValue(), 1L);
                            return mo6014W(iM6180a, 1, 1).mo5949d(jSubtractExact, (TemporalUnit) ChronoUnit.MONTHS).mo5949d(Math.subtractExact(((Long) map.remove(enumC2307a4)).longValue(), 1L), (TemporalUnit) ChronoUnit.WEEKS).mo5949d(Math.subtractExact(((Long) map.remove(enumC2307a5)).longValue(), 1L), (TemporalUnit) ChronoUnit.DAYS);
                        }
                        int iM6180a2 = mo6008D(enumC2307a3).m6180a(((Long) map.remove(enumC2307a3)).longValue(), enumC2307a3);
                        InterfaceC2232b interfaceC2232bMo5949d = mo6014W(iM6180a, iM6180a2, 1).mo5949d((mo6008D(enumC2307a5).m6180a(((Long) map.remove(enumC2307a5)).longValue(), enumC2307a5) - 1) + ((mo6008D(enumC2307a4).m6180a(((Long) map.remove(enumC2307a4)).longValue(), enumC2307a4) - 1) * 7), (TemporalUnit) ChronoUnit.DAYS);
                        if (enumC2290v != EnumC2290v.STRICT || interfaceC2232bMo5949d.mo5951g(enumC2307a3) == iM6180a2) {
                            return interfaceC2232bMo5949d;
                        }
                        C2207k.m5933g("Strict mode rejected resolved date as it is in a different month");
                        return null;
                    }
                    EnumC2307a enumC2307a6 = EnumC2307a.DAY_OF_WEEK;
                    if (map.containsKey(enumC2307a6)) {
                        int iM6180a3 = mo6008D(enumC2307a2).m6180a(((Long) map.remove(enumC2307a2)).longValue(), enumC2307a2);
                        if (enumC2290v == EnumC2290v.LENIENT) {
                            return m6002K(mo6014W(iM6180a3, 1, 1), Math.subtractExact(((Long) map.remove(enumC2307a3)).longValue(), 1L), Math.subtractExact(((Long) map.remove(enumC2307a4)).longValue(), 1L), Math.subtractExact(((Long) map.remove(enumC2307a6)).longValue(), 1L));
                        }
                        int iM6180a4 = mo6008D(enumC2307a3).m6180a(((Long) map.remove(enumC2307a3)).longValue(), enumC2307a3);
                        InterfaceC2232b interfaceC2232bMo6025m = mo6014W(iM6180a3, iM6180a4, 1).mo5949d((mo6008D(enumC2307a4).m6180a(((Long) map.remove(enumC2307a4)).longValue(), enumC2307a4) - 1) * 7, (TemporalUnit) ChronoUnit.DAYS).mo5994m(new C2321o(EnumC2266d.m6069s(mo6008D(enumC2307a6).m6180a(((Long) map.remove(enumC2307a6)).longValue(), enumC2307a6)).getValue(), 0));
                        if (enumC2290v != EnumC2290v.STRICT || interfaceC2232bMo6025m.mo5951g(enumC2307a3) == iM6180a4) {
                            return interfaceC2232bMo6025m;
                        }
                        C2207k.m5933g("Strict mode rejected resolved date as it is in a different month");
                        return null;
                    }
                }
            }
            EnumC2307a enumC2307a7 = EnumC2307a.DAY_OF_YEAR;
            if (map.containsKey(enumC2307a7)) {
                int iM6180a5 = mo6008D(enumC2307a2).m6180a(((Long) map.remove(enumC2307a2)).longValue(), enumC2307a2);
                if (enumC2290v != EnumC2290v.LENIENT) {
                    return mo6018y(iM6180a5, mo6008D(enumC2307a7).m6180a(((Long) map.remove(enumC2307a7)).longValue(), enumC2307a7));
                }
                return mo6018y(iM6180a5, 1).mo5949d(Math.subtractExact(((Long) map.remove(enumC2307a7)).longValue(), 1L), (TemporalUnit) ChronoUnit.DAYS);
            }
            EnumC2307a enumC2307a8 = EnumC2307a.ALIGNED_WEEK_OF_YEAR;
            if (map.containsKey(enumC2307a8)) {
                EnumC2307a enumC2307a9 = EnumC2307a.ALIGNED_DAY_OF_WEEK_IN_YEAR;
                if (map.containsKey(enumC2307a9)) {
                    int iM6180a6 = mo6008D(enumC2307a2).m6180a(((Long) map.remove(enumC2307a2)).longValue(), enumC2307a2);
                    if (enumC2290v == EnumC2290v.LENIENT) {
                        return mo6018y(iM6180a6, 1).mo5949d(Math.subtractExact(((Long) map.remove(enumC2307a8)).longValue(), 1L), (TemporalUnit) ChronoUnit.WEEKS).mo5949d(Math.subtractExact(((Long) map.remove(enumC2307a9)).longValue(), 1L), (TemporalUnit) ChronoUnit.DAYS);
                    }
                    InterfaceC2232b interfaceC2232bMo5949d2 = mo6018y(iM6180a6, 1).mo5949d((mo6008D(enumC2307a9).m6180a(((Long) map.remove(enumC2307a9)).longValue(), enumC2307a9) - 1) + ((mo6008D(enumC2307a8).m6180a(((Long) map.remove(enumC2307a8)).longValue(), enumC2307a8) - 1) * 7), (TemporalUnit) ChronoUnit.DAYS);
                    if (enumC2290v != EnumC2290v.STRICT || interfaceC2232bMo5949d2.mo5951g(enumC2307a2) == iM6180a6) {
                        return interfaceC2232bMo5949d2;
                    }
                    C2207k.m5933g("Strict mode rejected resolved date as it is in a different year");
                    return null;
                }
                EnumC2307a enumC2307a10 = EnumC2307a.DAY_OF_WEEK;
                if (map.containsKey(enumC2307a10)) {
                    int iM6180a7 = mo6008D(enumC2307a2).m6180a(((Long) map.remove(enumC2307a2)).longValue(), enumC2307a2);
                    if (enumC2290v == EnumC2290v.LENIENT) {
                        return m6002K(mo6018y(iM6180a7, 1), 0L, Math.subtractExact(((Long) map.remove(enumC2307a8)).longValue(), 1L), Math.subtractExact(((Long) map.remove(enumC2307a10)).longValue(), 1L));
                    }
                    InterfaceC2232b interfaceC2232bMo6025m2 = mo6018y(iM6180a7, 1).mo5949d((mo6008D(enumC2307a8).m6180a(((Long) map.remove(enumC2307a8)).longValue(), enumC2307a8) - 1) * 7, (TemporalUnit) ChronoUnit.DAYS).mo5994m(new C2321o(EnumC2266d.m6069s(mo6008D(enumC2307a10).m6180a(((Long) map.remove(enumC2307a10)).longValue(), enumC2307a10)).getValue(), 0));
                    if (enumC2290v != EnumC2290v.STRICT || interfaceC2232bMo6025m2.mo5951g(enumC2307a2) == iM6180a7) {
                        return interfaceC2232bMo6025m2;
                    }
                    C2207k.m5933g("Strict mode rejected resolved date as it is in a different year");
                    return null;
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: b0 */
    public InterfaceC2232b mo6007b0(Map map, EnumC2290v enumC2290v) {
        EnumC2307a enumC2307a = EnumC2307a.YEAR_OF_ERA;
        Long l = (Long) map.remove(enumC2307a);
        if (l == null) {
            EnumC2307a enumC2307a2 = EnumC2307a.ERA;
            if (!map.containsKey(enumC2307a2)) {
                return null;
            }
            mo6008D(enumC2307a2).m6181b(((Long) map.get(enumC2307a2)).longValue(), enumC2307a2);
            return null;
        }
        EnumC2307a enumC2307a3 = EnumC2307a.ERA;
        Long l2 = (Long) map.remove(enumC2307a3);
        int iM6180a = enumC2290v != EnumC2290v.LENIENT ? mo6008D(enumC2307a).m6180a(l.longValue(), enumC2307a) : Math.toIntExact(l.longValue());
        if (l2 != null) {
            m6003s(map, EnumC2307a.YEAR, mo6011H(mo6010G(mo6008D(enumC2307a3).m6180a(l2.longValue(), enumC2307a3)), iM6180a));
            return null;
        }
        EnumC2307a enumC2307a4 = EnumC2307a.YEAR;
        if (map.containsKey(enumC2307a4)) {
            m6003s(map, enumC2307a4, mo6011H(mo6018y(mo6008D(enumC2307a4).m6180a(((Long) map.get(enumC2307a4)).longValue(), enumC2307a4), 1).mo6021S(), iM6180a));
            return null;
        }
        if (enumC2290v == EnumC2290v.STRICT) {
            map.put(enumC2307a, l);
            return null;
        }
        List listMo6009E = mo6009E();
        if (listMo6009E.isEmpty()) {
            m6003s(map, enumC2307a4, iM6180a);
            return null;
        }
        m6003s(map, enumC2307a4, mo6011H((InterfaceC2252m) listMo6009E.get(listMo6009E.size() - 1), iM6180a));
        return null;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return getId().compareTo(((InterfaceC2251l) obj).getId());
    }

    @Override // p008j$.time.chrono.InterfaceC2251l
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof AbstractC2230a) && getId().compareTo(((AbstractC2230a) obj).getId()) == 0;
    }

    @Override // p008j$.time.chrono.InterfaceC2251l
    public final int hashCode() {
        return getId().hashCode() ^ getClass().hashCode();
    }

    @Override // p008j$.time.chrono.InterfaceC2251l
    public final String toString() {
        return getId();
    }
}
