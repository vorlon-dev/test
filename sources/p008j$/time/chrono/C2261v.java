package p008j$.time.chrono;

import io.ktor.sse.ServerSentEventKt;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import p008j$.desugar.sun.nio.p009fs.AbstractC2148g;
import p008j$.nio.file.C2207k;
import p008j$.time.C2227a;
import p008j$.time.C2228b;
import p008j$.time.C2294h;
import p008j$.time.C2331y;
import p008j$.time.Instant;
import p008j$.time.ZoneId;
import p008j$.time.format.EnumC2290v;
import p008j$.time.temporal.C2326t;
import p008j$.time.temporal.ChronoUnit;
import p008j$.time.temporal.EnumC2307a;
import p008j$.time.temporal.InterfaceC2319m;

/* JADX INFO: renamed from: j$.time.chrono.v */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes2.dex */
public final class C2261v extends AbstractC2230a implements Serializable {

    /* JADX INFO: renamed from: c */
    public static final C2261v f7876c = new C2261v();
    private static final long serialVersionUID = 459996390165777884L;

    private C2261v() {
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    @Override // p008j$.time.chrono.InterfaceC2251l
    /* JADX INFO: renamed from: D */
    public final C2326t mo6008D(EnumC2307a enumC2307a) {
        switch (AbstractC2260u.f7875a[enumC2307a.ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
                C2207k.m5930d("Unsupported field: ", enumC2307a);
                return null;
            case 5:
                C2264y[] c2264yArr = C2264y.f7883e;
                int i = c2264yArr[c2264yArr.length - 1].f7885b.f7967a;
                int iMin = 1000000000 - c2264yArr[c2264yArr.length - 1].f7885b.f7967a;
                int i2 = c2264yArr[0].f7885b.f7967a;
                int i3 = 1;
                while (true) {
                    C2264y[] c2264yArr2 = C2264y.f7883e;
                    if (i3 >= c2264yArr2.length) {
                        return C2326t.m6179g(iMin, 999999999 - i);
                    }
                    C2264y c2264y = c2264yArr2[i3];
                    iMin = Math.min(iMin, (c2264y.f7885b.f7967a - i2) + 1);
                    i2 = c2264y.f7885b.f7967a;
                    i3++;
                }
                break;
            case 6:
                C2264y c2264y2 = C2264y.f7882d;
                long jMin = EnumC2307a.DAY_OF_YEAR.f8004b.f8029c;
                for (C2264y c2264y3 : C2264y.f7883e) {
                    jMin = Math.min(jMin, ((c2264y3.f7885b.m6129e0() ? 366 : 365) - c2264y3.f7885b.m6127b0()) + 1);
                    if (c2264y3.m6068q() != null) {
                        jMin = Math.min(jMin, c2264y3.m6068q().f7885b.m6127b0() - 1);
                    }
                }
                return C2326t.m6179g(jMin, EnumC2307a.DAY_OF_YEAR.f8004b.f8030d);
            case 7:
                return C2326t.m6178f(C2263x.f7878d.f7967a, 999999999L);
            case 8:
                long j = C2264y.f7882d.f7884a;
                C2264y[] c2264yArr3 = C2264y.f7883e;
                return C2326t.m6178f(j, c2264yArr3[c2264yArr3.length - 1].f7884a);
            default:
                return enumC2307a.f8004b;
        }
    }

    @Override // p008j$.time.chrono.InterfaceC2251l
    /* JADX INFO: renamed from: E */
    public final List mo6009E() {
        C2264y[] c2264yArr = C2264y.f7883e;
        return AbstractC2148g.m5842m((C2264y[]) Arrays.copyOf(c2264yArr, c2264yArr.length));
    }

    @Override // p008j$.time.chrono.InterfaceC2251l
    /* JADX INFO: renamed from: G */
    public final InterfaceC2252m mo6010G(int i) {
        return C2264y.m6067r(i);
    }

    @Override // p008j$.time.chrono.InterfaceC2251l
    /* JADX INFO: renamed from: H */
    public final int mo6011H(InterfaceC2252m interfaceC2252m, int i) {
        if (!(interfaceC2252m instanceof C2264y)) {
            throw new ClassCastException("Era must be JapaneseEra");
        }
        int i2 = ((C2264y) interfaceC2252m).f7885b.f7967a;
        int i3 = (i2 + i) - 1;
        if (i == 1 || (i3 >= -999999999 && i3 <= 999999999 && i3 >= i2 && interfaceC2252m == C2264y.m6066p(C2294h.m6121h0(i3, 1, 1)))) {
            return i3;
        }
        C2207k.m5933g("Invalid yearOfEra value");
        return 0;
    }

    @Override // p008j$.time.chrono.InterfaceC2251l
    /* JADX INFO: renamed from: L */
    public final InterfaceC2232b mo6012L(InterfaceC2319m interfaceC2319m) {
        return interfaceC2319m instanceof C2263x ? (C2263x) interfaceC2319m : new C2263x(C2294h.m6119K(interfaceC2319m));
    }

    @Override // p008j$.time.chrono.InterfaceC2251l
    /* JADX INFO: renamed from: R */
    public final InterfaceC2232b mo6013R() {
        return new C2263x(C2294h.m6119K(C2294h.m6120g0(new C2227a(ZoneId.systemDefault()))));
    }

    @Override // p008j$.time.chrono.InterfaceC2251l
    /* JADX INFO: renamed from: W */
    public final InterfaceC2232b mo6014W(int i, int i2, int i3) {
        return new C2263x(C2294h.m6121h0(i, i2, i3));
    }

    @Override // p008j$.time.chrono.AbstractC2230a, p008j$.time.chrono.InterfaceC2251l
    /* JADX INFO: renamed from: Y */
    public final InterfaceC2232b mo6006Y(Map map, EnumC2290v enumC2290v) {
        return (C2263x) super.mo6006Y(map, enumC2290v);
    }

    @Override // p008j$.time.chrono.InterfaceC2251l
    /* JADX INFO: renamed from: Z */
    public final ChronoZonedDateTime mo6015Z(Instant instant, ZoneId zoneId) {
        return C2250k.m6045K(this, instant, zoneId);
    }

    @Override // p008j$.time.chrono.AbstractC2230a
    /* JADX INFO: renamed from: b0 */
    public final InterfaceC2232b mo6007b0(Map map, EnumC2290v enumC2290v) {
        C2263x c2263xM6065e0;
        EnumC2307a enumC2307a = EnumC2307a.ERA;
        Long l = (Long) map.get(enumC2307a);
        C2264y c2264yM6067r = l != null ? C2264y.m6067r(mo6008D(enumC2307a).m6180a(l.longValue(), enumC2307a)) : null;
        EnumC2307a enumC2307a2 = EnumC2307a.YEAR_OF_ERA;
        Long l2 = (Long) map.get(enumC2307a2);
        int iM6180a = l2 != null ? mo6008D(enumC2307a2).m6180a(l2.longValue(), enumC2307a2) : 0;
        if (c2264yM6067r == null && l2 != null && !map.containsKey(EnumC2307a.YEAR) && enumC2290v != EnumC2290v.STRICT) {
            C2264y[] c2264yArr = C2264y.f7883e;
            c2264yM6067r = ((C2264y[]) Arrays.copyOf(c2264yArr, c2264yArr.length))[((C2264y[]) Arrays.copyOf(c2264yArr, c2264yArr.length)).length - 1];
        }
        if (l2 != null && c2264yM6067r != null) {
            EnumC2307a enumC2307a3 = EnumC2307a.MONTH_OF_YEAR;
            if (map.containsKey(enumC2307a3)) {
                EnumC2307a enumC2307a4 = EnumC2307a.DAY_OF_MONTH;
                if (map.containsKey(enumC2307a4)) {
                    map.remove(enumC2307a);
                    map.remove(enumC2307a2);
                    if (enumC2290v == EnumC2290v.LENIENT) {
                        return new C2263x(C2294h.m6121h0((c2264yM6067r.f7885b.f7967a + iM6180a) - 1, 1, 1)).m6062V(Math.subtractExact(((Long) map.remove(enumC2307a3)).longValue(), 1L), ChronoUnit.MONTHS).m6062V(Math.subtractExact(((Long) map.remove(enumC2307a4)).longValue(), 1L), ChronoUnit.DAYS);
                    }
                    int iM6180a2 = mo6008D(enumC2307a3).m6180a(((Long) map.remove(enumC2307a3)).longValue(), enumC2307a3);
                    int iM6180a3 = mo6008D(enumC2307a4).m6180a(((Long) map.remove(enumC2307a4)).longValue(), enumC2307a4);
                    if (enumC2290v != EnumC2290v.SMART) {
                        C2294h c2294h = C2263x.f7878d;
                        C2294h c2294hM6121h0 = C2294h.m6121h0((c2264yM6067r.f7885b.f7967a + iM6180a) - 1, iM6180a2, iM6180a3);
                        if (!c2294hM6121h0.m6128d0(c2264yM6067r.f7885b) && c2264yM6067r == C2264y.m6066p(c2294hM6121h0)) {
                            return new C2263x(c2264yM6067r, iM6180a, c2294hM6121h0);
                        }
                        C2207k.m5933g("year, month, and day not valid for Era");
                        return null;
                    }
                    if (iM6180a < 1) {
                        C2207k.m5928b("Invalid YearOfEra: ", iM6180a);
                        return null;
                    }
                    int i = (c2264yM6067r.f7885b.f7967a + iM6180a) - 1;
                    try {
                        c2263xM6065e0 = new C2263x(C2294h.m6121h0(i, iM6180a2, iM6180a3));
                    } catch (C2228b unused) {
                        c2263xM6065e0 = new C2263x(C2294h.m6121h0(i, iM6180a2, 1)).m6065e0(new C2331y(2));
                    }
                    if (c2263xM6065e0.f7880b == c2264yM6067r || c2263xM6065e0.mo5951g(EnumC2307a.YEAR_OF_ERA) <= 1 || iM6180a <= 1) {
                        return c2263xM6065e0;
                    }
                    throw new C2228b("Invalid YearOfEra for Era: " + c2264yM6067r + ServerSentEventKt.SPACE + iM6180a);
                }
            }
            EnumC2307a enumC2307a5 = EnumC2307a.DAY_OF_YEAR;
            if (map.containsKey(enumC2307a5)) {
                map.remove(enumC2307a);
                map.remove(enumC2307a2);
                if (enumC2290v == EnumC2290v.LENIENT) {
                    return new C2263x(C2294h.m6123j0((c2264yM6067r.f7885b.f7967a + iM6180a) - 1, 1)).m6062V(Math.subtractExact(((Long) map.remove(enumC2307a5)).longValue(), 1L), ChronoUnit.DAYS);
                }
                int iM6180a4 = mo6008D(enumC2307a5).m6180a(((Long) map.remove(enumC2307a5)).longValue(), enumC2307a5);
                C2294h c2294h2 = C2263x.f7878d;
                C2294h c2294h3 = c2264yM6067r.f7885b;
                int i2 = c2294h3.f7967a;
                C2294h c2294hM6123j0 = iM6180a == 1 ? C2294h.m6123j0(i2, (c2294h3.m6127b0() + iM6180a4) - 1) : C2294h.m6123j0((i2 + iM6180a) - 1, iM6180a4);
                if (!c2294hM6123j0.m6128d0(c2264yM6067r.f7885b) && c2264yM6067r == C2264y.m6066p(c2294hM6123j0)) {
                    return new C2263x(c2264yM6067r, iM6180a, c2294hM6123j0);
                }
                C2207k.m5933g("Invalid parameters");
            }
        }
        return null;
    }

    @Override // p008j$.time.chrono.InterfaceC2251l
    public final String getId() {
        return "Japanese";
    }

    @Override // p008j$.time.chrono.InterfaceC2251l
    /* JADX INFO: renamed from: p */
    public final InterfaceC2232b mo6016p(long j) {
        return new C2263x(C2294h.m6122i0(j));
    }

    @Override // p008j$.time.chrono.InterfaceC2251l
    /* JADX INFO: renamed from: w */
    public final String mo6017w() {
        return "japanese";
    }

    public Object writeReplace() {
        return new C2239e0((byte) 1, this);
    }

    @Override // p008j$.time.chrono.InterfaceC2251l
    /* JADX INFO: renamed from: y */
    public final InterfaceC2232b mo6018y(int i, int i2) {
        return new C2263x(C2294h.m6123j0(i, i2));
    }
}
