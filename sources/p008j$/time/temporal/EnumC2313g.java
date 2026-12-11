package p008j$.time.temporal;

import java.util.Map;
import p008j$.nio.file.C2207k;
import p008j$.time.C2294h;
import p008j$.time.EnumC2266d;
import p008j$.time.chrono.C2258s;
import p008j$.time.chrono.InterfaceC2251l;
import p008j$.time.format.C2289u;
import p008j$.time.format.EnumC2290v;

/* JADX WARN: Enum visitor error
java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.nodes.MethodNode.getBasicBlocks()" is null
	at jadx.core.dex.visitors.EnumVisitor.searchEnumSuperCtrInsn(EnumVisitor.java:495)
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:473)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:153)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: renamed from: j$.time.temporal.g */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class EnumC2313g implements InterfaceC2323q {
    public static final EnumC2313g DAY_OF_QUARTER;
    public static final EnumC2313g QUARTER_OF_YEAR;
    public static final EnumC2313g WEEK_BASED_YEAR;
    public static final EnumC2313g WEEK_OF_WEEK_BASED_YEAR;

    /* JADX INFO: renamed from: a */
    public static final int[] f8006a;

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ EnumC2313g[] f8007b;

    static {
        EnumC2313g enumC2313g = new EnumC2313g() { // from class: j$.time.temporal.c
            @Override // p008j$.time.temporal.InterfaceC2323q
            /* JADX INFO: renamed from: F */
            public final C2326t mo6166F(InterfaceC2319m interfaceC2319m) {
                if (!mo6172s(interfaceC2319m)) {
                    throw new C2325s("Unsupported field: DayOfQuarter");
                }
                long jMo5953i = interfaceC2319m.mo5953i(EnumC2313g.QUARTER_OF_YEAR);
                if (jMo5953i == 1) {
                    long jMo5953i2 = interfaceC2319m.mo5953i(EnumC2307a.YEAR);
                    C2258s.f7872c.getClass();
                    return C2258s.m6061d0(jMo5953i2) ? C2326t.m6178f(1L, 91L) : C2326t.m6178f(1L, 90L);
                }
                if (jMo5953i == 2) {
                    return C2326t.m6178f(1L, 91L);
                }
                return (jMo5953i == 3 || jMo5953i == 4) ? C2326t.m6178f(1L, 92L) : mo6167N();
            }

            @Override // p008j$.time.temporal.InterfaceC2323q
            /* JADX INFO: renamed from: K */
            public final InterfaceC2319m mo6173K(Map map, C2289u c2289u, EnumC2290v enumC2290v) {
                C2294h c2294hM6121h0;
                long jSubtractExact;
                EnumC2307a enumC2307a = EnumC2307a.YEAR;
                Long l = (Long) map.get(enumC2307a);
                InterfaceC2323q interfaceC2323q = EnumC2313g.QUARTER_OF_YEAR;
                Long l2 = (Long) map.get(interfaceC2323q);
                if (l != null && l2 != null) {
                    int iM6180a = enumC2307a.f8004b.m6180a(l.longValue(), enumC2307a);
                    long jLongValue = ((Long) map.get(EnumC2313g.DAY_OF_QUARTER)).longValue();
                    EnumC2313g enumC2313g2 = AbstractC2315i.f8010a;
                    if (InterfaceC2251l.m6048r(c2289u).equals(C2258s.f7872c)) {
                        if (enumC2290v == EnumC2290v.LENIENT) {
                            c2294hM6121h0 = C2294h.m6121h0(iM6180a, 1, 1).m6133m0(Math.multiplyExact(Math.subtractExact(l2.longValue(), 1L), 3L));
                            jSubtractExact = Math.subtractExact(jLongValue, 1L);
                        } else {
                            c2294hM6121h0 = C2294h.m6121h0(iM6180a, ((interfaceC2323q.mo6167N().m6180a(l2.longValue(), interfaceC2323q) - 1) * 3) + 1, 1);
                            if (jLongValue < 1 || jLongValue > 90) {
                                if (enumC2290v == EnumC2290v.STRICT) {
                                    mo6166F(c2294hM6121h0).m6181b(jLongValue, this);
                                } else {
                                    mo6167N().m6181b(jLongValue, this);
                                }
                            }
                            jSubtractExact = jLongValue - 1;
                        }
                        map.remove(this);
                        map.remove(enumC2307a);
                        map.remove(interfaceC2323q);
                        return c2294hM6121h0.m6132l0(jSubtractExact);
                    }
                    C2207k.m5933g("Resolve requires IsoChronology");
                }
                return null;
            }

            @Override // p008j$.time.temporal.InterfaceC2323q
            /* JADX INFO: renamed from: N */
            public final C2326t mo6167N() {
                return C2326t.m6179g(90L, 92L);
            }

            @Override // p008j$.time.temporal.InterfaceC2323q
            /* JADX INFO: renamed from: V */
            public final long mo6168V(InterfaceC2319m interfaceC2319m) {
                if (!mo6172s(interfaceC2319m)) {
                    throw new C2325s("Unsupported field: DayOfQuarter");
                }
                int iMo5951g = interfaceC2319m.mo5951g(EnumC2307a.DAY_OF_YEAR);
                int iMo5951g2 = interfaceC2319m.mo5951g(EnumC2307a.MONTH_OF_YEAR);
                long jMo5953i = interfaceC2319m.mo5953i(EnumC2307a.YEAR);
                int i = (iMo5951g2 - 1) / 3;
                C2258s.f7872c.getClass();
                return iMo5951g - EnumC2313g.f8006a[i + (C2258s.m6061d0(jMo5953i) ? 4 : 0)];
            }

            @Override // p008j$.time.temporal.InterfaceC2323q
            /* JADX INFO: renamed from: b0 */
            public final InterfaceC2318l mo6169b0(InterfaceC2318l interfaceC2318l, long j) {
                long jMo6168V = mo6168V(interfaceC2318l);
                mo6167N().m6181b(j, this);
                EnumC2307a enumC2307a = EnumC2307a.DAY_OF_YEAR;
                return interfaceC2318l.mo5948c((j - jMo6168V) + interfaceC2318l.mo5953i(enumC2307a), enumC2307a);
            }

            @Override // p008j$.time.temporal.InterfaceC2323q
            /* JADX INFO: renamed from: s */
            public final boolean mo6172s(InterfaceC2319m interfaceC2319m) {
                if (!interfaceC2319m.mo5952h(EnumC2307a.DAY_OF_YEAR) || !interfaceC2319m.mo5952h(EnumC2307a.MONTH_OF_YEAR) || !interfaceC2319m.mo5952h(EnumC2307a.YEAR)) {
                    return false;
                }
                EnumC2313g enumC2313g2 = AbstractC2315i.f8010a;
                return InterfaceC2251l.m6048r(interfaceC2319m).equals(C2258s.f7872c);
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "DayOfQuarter";
            }
        };
        DAY_OF_QUARTER = enumC2313g;
        EnumC2313g enumC2313g2 = new EnumC2313g() { // from class: j$.time.temporal.d
            @Override // p008j$.time.temporal.InterfaceC2323q
            /* JADX INFO: renamed from: F */
            public final C2326t mo6166F(InterfaceC2319m interfaceC2319m) {
                if (mo6172s(interfaceC2319m)) {
                    return mo6167N();
                }
                throw new C2325s("Unsupported field: QuarterOfYear");
            }

            @Override // p008j$.time.temporal.InterfaceC2323q
            /* JADX INFO: renamed from: N */
            public final C2326t mo6167N() {
                return C2326t.m6178f(1L, 4L);
            }

            @Override // p008j$.time.temporal.InterfaceC2323q
            /* JADX INFO: renamed from: V */
            public final long mo6168V(InterfaceC2319m interfaceC2319m) {
                if (mo6172s(interfaceC2319m)) {
                    return (interfaceC2319m.mo5953i(EnumC2307a.MONTH_OF_YEAR) + 2) / 3;
                }
                throw new C2325s("Unsupported field: QuarterOfYear");
            }

            @Override // p008j$.time.temporal.InterfaceC2323q
            /* JADX INFO: renamed from: b0 */
            public final InterfaceC2318l mo6169b0(InterfaceC2318l interfaceC2318l, long j) {
                long jMo6168V = mo6168V(interfaceC2318l);
                mo6167N().m6181b(j, this);
                EnumC2307a enumC2307a = EnumC2307a.MONTH_OF_YEAR;
                return interfaceC2318l.mo5948c(((j - jMo6168V) * 3) + interfaceC2318l.mo5953i(enumC2307a), enumC2307a);
            }

            @Override // p008j$.time.temporal.InterfaceC2323q
            /* JADX INFO: renamed from: s */
            public final boolean mo6172s(InterfaceC2319m interfaceC2319m) {
                if (!interfaceC2319m.mo5952h(EnumC2307a.MONTH_OF_YEAR)) {
                    return false;
                }
                EnumC2313g enumC2313g3 = AbstractC2315i.f8010a;
                return InterfaceC2251l.m6048r(interfaceC2319m).equals(C2258s.f7872c);
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "QuarterOfYear";
            }
        };
        QUARTER_OF_YEAR = enumC2313g2;
        EnumC2313g enumC2313g3 = new EnumC2313g() { // from class: j$.time.temporal.e
            @Override // p008j$.time.temporal.InterfaceC2323q
            /* JADX INFO: renamed from: F */
            public final C2326t mo6166F(InterfaceC2319m interfaceC2319m) {
                if (mo6172s(interfaceC2319m)) {
                    return EnumC2313g.m6177g0(C2294h.m6119K(interfaceC2319m));
                }
                throw new C2325s("Unsupported field: WeekOfWeekBasedYear");
            }

            @Override // p008j$.time.temporal.InterfaceC2323q
            /* JADX INFO: renamed from: K */
            public final InterfaceC2319m mo6173K(Map map, C2289u c2289u, EnumC2290v enumC2290v) {
                C2294h c2294hMo5948c;
                long j;
                InterfaceC2323q interfaceC2323q = EnumC2313g.WEEK_BASED_YEAR;
                Long l = (Long) map.get(interfaceC2323q);
                EnumC2307a enumC2307a = EnumC2307a.DAY_OF_WEEK;
                Long l2 = (Long) map.get(enumC2307a);
                if (l != null && l2 != null) {
                    int iM6180a = interfaceC2323q.mo6167N().m6180a(l.longValue(), interfaceC2323q);
                    long jLongValue = ((Long) map.get(EnumC2313g.WEEK_OF_WEEK_BASED_YEAR)).longValue();
                    EnumC2313g enumC2313g4 = AbstractC2315i.f8010a;
                    if (InterfaceC2251l.m6048r(c2289u).equals(C2258s.f7872c)) {
                        C2294h c2294hM6121h0 = C2294h.m6121h0(iM6180a, 1, 4);
                        if (enumC2290v == EnumC2290v.LENIENT) {
                            long jLongValue2 = l2.longValue();
                            if (jLongValue2 > 7) {
                                long j2 = jLongValue2 - 1;
                                c2294hM6121h0 = c2294hM6121h0.m6134n0(j2 / 7);
                                j = j2 % 7;
                            } else {
                                if (jLongValue2 < 1) {
                                    c2294hM6121h0 = c2294hM6121h0.m6134n0(Math.subtractExact(jLongValue2, 7L) / 7);
                                    j = (jLongValue2 + 6) % 7;
                                }
                                c2294hMo5948c = c2294hM6121h0.m6134n0(Math.subtractExact(jLongValue, 1L)).mo5948c(jLongValue2, enumC2307a);
                            }
                            jLongValue2 = j + 1;
                            c2294hMo5948c = c2294hM6121h0.m6134n0(Math.subtractExact(jLongValue, 1L)).mo5948c(jLongValue2, enumC2307a);
                        } else {
                            int iM6180a2 = enumC2307a.f8004b.m6180a(l2.longValue(), enumC2307a);
                            if (jLongValue < 1 || jLongValue > 52) {
                                if (enumC2290v == EnumC2290v.STRICT) {
                                    EnumC2313g.m6177g0(c2294hM6121h0).m6181b(jLongValue, this);
                                } else {
                                    mo6167N().m6181b(jLongValue, this);
                                }
                            }
                            c2294hMo5948c = c2294hM6121h0.m6134n0(jLongValue - 1).mo5948c(iM6180a2, enumC2307a);
                        }
                        map.remove(this);
                        map.remove(interfaceC2323q);
                        map.remove(enumC2307a);
                        return c2294hMo5948c;
                    }
                    C2207k.m5933g("Resolve requires IsoChronology");
                }
                return null;
            }

            @Override // p008j$.time.temporal.InterfaceC2323q
            /* JADX INFO: renamed from: N */
            public final C2326t mo6167N() {
                return C2326t.m6179g(52L, 53L);
            }

            @Override // p008j$.time.temporal.InterfaceC2323q
            /* JADX INFO: renamed from: V */
            public final long mo6168V(InterfaceC2319m interfaceC2319m) {
                if (mo6172s(interfaceC2319m)) {
                    return EnumC2313g.m6174d0(C2294h.m6119K(interfaceC2319m));
                }
                throw new C2325s("Unsupported field: WeekOfWeekBasedYear");
            }

            @Override // p008j$.time.temporal.InterfaceC2323q
            /* JADX INFO: renamed from: b0 */
            public final InterfaceC2318l mo6169b0(InterfaceC2318l interfaceC2318l, long j) {
                mo6167N().m6181b(j, this);
                return interfaceC2318l.mo5949d(Math.subtractExact(j, mo6168V(interfaceC2318l)), ChronoUnit.WEEKS);
            }

            @Override // p008j$.time.temporal.InterfaceC2323q
            /* JADX INFO: renamed from: s */
            public final boolean mo6172s(InterfaceC2319m interfaceC2319m) {
                if (!interfaceC2319m.mo5952h(EnumC2307a.EPOCH_DAY)) {
                    return false;
                }
                EnumC2313g enumC2313g4 = AbstractC2315i.f8010a;
                return InterfaceC2251l.m6048r(interfaceC2319m).equals(C2258s.f7872c);
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "WeekOfWeekBasedYear";
            }
        };
        WEEK_OF_WEEK_BASED_YEAR = enumC2313g3;
        EnumC2313g enumC2313g4 = new EnumC2313g() { // from class: j$.time.temporal.f
            @Override // p008j$.time.temporal.InterfaceC2323q
            /* JADX INFO: renamed from: F */
            public final C2326t mo6166F(InterfaceC2319m interfaceC2319m) {
                if (mo6172s(interfaceC2319m)) {
                    return EnumC2307a.YEAR.f8004b;
                }
                throw new C2325s("Unsupported field: WeekBasedYear");
            }

            @Override // p008j$.time.temporal.InterfaceC2323q
            /* JADX INFO: renamed from: N */
            public final C2326t mo6167N() {
                return EnumC2307a.YEAR.f8004b;
            }

            @Override // p008j$.time.temporal.InterfaceC2323q
            /* JADX INFO: renamed from: V */
            public final long mo6168V(InterfaceC2319m interfaceC2319m) {
                if (mo6172s(interfaceC2319m)) {
                    return EnumC2313g.m6175e0(C2294h.m6119K(interfaceC2319m));
                }
                throw new C2325s("Unsupported field: WeekBasedYear");
            }

            @Override // p008j$.time.temporal.InterfaceC2323q
            /* JADX INFO: renamed from: b0 */
            public final InterfaceC2318l mo6169b0(InterfaceC2318l interfaceC2318l, long j) {
                if (!mo6172s(interfaceC2318l)) {
                    throw new C2325s("Unsupported field: WeekBasedYear");
                }
                int iM6180a = EnumC2307a.YEAR.f8004b.m6180a(j, EnumC2313g.WEEK_BASED_YEAR);
                C2294h c2294hM6119K = C2294h.m6119K(interfaceC2318l);
                EnumC2307a enumC2307a = EnumC2307a.DAY_OF_WEEK;
                int iMo5951g = c2294hM6119K.mo5951g(enumC2307a);
                int iM6174d0 = EnumC2313g.m6174d0(c2294hM6119K);
                if (iM6174d0 == 53 && EnumC2313g.m6176f0(iM6180a) == 52) {
                    iM6174d0 = 52;
                }
                C2294h c2294hM6121h0 = C2294h.m6121h0(iM6180a, 1, 4);
                return interfaceC2318l.mo6025m(c2294hM6121h0.m6132l0(((iM6174d0 - 1) * 7) + (iMo5951g - c2294hM6121h0.mo5951g(enumC2307a))));
            }

            @Override // p008j$.time.temporal.InterfaceC2323q
            /* JADX INFO: renamed from: s */
            public final boolean mo6172s(InterfaceC2319m interfaceC2319m) {
                if (!interfaceC2319m.mo5952h(EnumC2307a.EPOCH_DAY)) {
                    return false;
                }
                EnumC2313g enumC2313g5 = AbstractC2315i.f8010a;
                return InterfaceC2251l.m6048r(interfaceC2319m).equals(C2258s.f7872c);
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "WeekBasedYear";
            }
        };
        WEEK_BASED_YEAR = enumC2313g4;
        f8007b = new EnumC2313g[]{enumC2313g, enumC2313g2, enumC2313g3, enumC2313g4};
        f8006a = new int[]{0, 90, 181, 273, 0, 91, 182, 274};
    }

    /* JADX INFO: renamed from: d0 */
    public static int m6174d0(C2294h c2294h) {
        int iOrdinal = c2294h.m6126V().ordinal();
        int iM6127b0 = c2294h.m6127b0() - 1;
        int i = (3 - iOrdinal) + iM6127b0;
        int i2 = i - ((i / 7) * 7);
        int i3 = i2 - 3;
        if (i3 < -3) {
            i3 = i2 + 4;
        }
        if (iM6127b0 < i3) {
            if (c2294h.m6127b0() != 180) {
                c2294h = C2294h.m6123j0(c2294h.f7967a, 180);
            }
            return (int) m6177g0(c2294h.m6135o0(-1L)).f8030d;
        }
        int i4 = ((iM6127b0 - i3) / 7) + 1;
        if (i4 != 53 || i3 == -3 || (i3 == -2 && c2294h.m6129e0())) {
            return i4;
        }
        return 1;
    }

    /* JADX INFO: renamed from: e0 */
    public static int m6175e0(C2294h c2294h) {
        int i = c2294h.f7967a;
        int iM6127b0 = c2294h.m6127b0();
        if (iM6127b0 <= 3) {
            return iM6127b0 - c2294h.m6126V().ordinal() < -2 ? i - 1 : i;
        }
        if (iM6127b0 >= 363) {
            return ((iM6127b0 - 363) - (c2294h.m6129e0() ? 1 : 0)) - c2294h.m6126V().ordinal() >= 0 ? i + 1 : i;
        }
        return i;
    }

    /* JADX INFO: renamed from: f0 */
    public static int m6176f0(int i) {
        C2294h c2294hM6121h0 = C2294h.m6121h0(i, 1, 1);
        if (c2294hM6121h0.m6126V() != EnumC2266d.THURSDAY) {
            return (c2294hM6121h0.m6126V() == EnumC2266d.WEDNESDAY && c2294hM6121h0.m6129e0()) ? 53 : 52;
        }
        return 53;
    }

    /* JADX INFO: renamed from: g0 */
    public static C2326t m6177g0(C2294h c2294h) {
        return C2326t.m6178f(1L, m6176f0(m6175e0(c2294h)));
    }

    public static EnumC2313g valueOf(String str) {
        return (EnumC2313g) Enum.valueOf(EnumC2313g.class, str);
    }

    public static EnumC2313g[] values() {
        return (EnumC2313g[]) f8007b.clone();
    }

    @Override // p008j$.time.temporal.InterfaceC2323q
    public final boolean isDateBased() {
        return true;
    }
}
