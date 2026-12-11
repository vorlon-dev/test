package p008j$.time.format;

import java.io.IOException;
import java.text.ParsePosition;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import p008j$.nio.file.C2207k;
import p008j$.time.C2228b;
import p008j$.time.C2297k;
import p008j$.time.C2304r;
import p008j$.time.ZoneId;
import p008j$.time.ZoneOffset;
import p008j$.time.chrono.C2258s;
import p008j$.time.chrono.ChronoZonedDateTime;
import p008j$.time.chrono.InterfaceC2232b;
import p008j$.time.chrono.InterfaceC2238e;
import p008j$.time.chrono.InterfaceC2251l;
import p008j$.time.temporal.AbstractC2315i;
import p008j$.time.temporal.EnumC2307a;
import p008j$.time.temporal.InterfaceC2319m;
import p008j$.time.temporal.InterfaceC2323q;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes2.dex */
public final class DateTimeFormatter {
    public static final DateTimeFormatter ISO_LOCAL_DATE;
    public static final DateTimeFormatter RFC_1123_DATE_TIME;

    /* JADX INFO: renamed from: f */
    public static final DateTimeFormatter f7895f;

    /* JADX INFO: renamed from: a */
    public final C2272d f7896a;

    /* JADX INFO: renamed from: b */
    public final Locale f7897b;

    /* JADX INFO: renamed from: c */
    public final C2288t f7898c;

    /* JADX INFO: renamed from: d */
    public final EnumC2290v f7899d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC2251l f7900e;

    static {
        C2283o c2283o = new C2283o();
        EnumC2307a enumC2307a = EnumC2307a.YEAR;
        EnumC2291w enumC2291w = EnumC2291w.EXCEEDS_PAD;
        c2283o.m6097h(enumC2307a, 4, 10, enumC2291w);
        c2283o.m6092c('-');
        EnumC2307a enumC2307a2 = EnumC2307a.MONTH_OF_YEAR;
        c2283o.m6096g(enumC2307a2, 2);
        c2283o.m6092c('-');
        EnumC2307a enumC2307a3 = EnumC2307a.DAY_OF_MONTH;
        c2283o.m6096g(enumC2307a3, 2);
        EnumC2290v enumC2290v = EnumC2290v.STRICT;
        C2258s c2258s = C2258s.f7872c;
        DateTimeFormatter dateTimeFormatterM6100k = c2283o.m6100k(enumC2290v, c2258s);
        ISO_LOCAL_DATE = dateTimeFormatterM6100k;
        C2283o c2283o2 = new C2283o();
        EnumC2280l enumC2280l = EnumC2280l.INSENSITIVE;
        c2283o2.m6091b(enumC2280l);
        c2283o2.m6090a(dateTimeFormatterM6100k);
        C2277i c2277i = C2277i.f7918e;
        c2283o2.m6091b(c2277i);
        c2283o2.m6100k(enumC2290v, c2258s);
        C2283o c2283o3 = new C2283o();
        c2283o3.m6091b(enumC2280l);
        c2283o3.m6090a(dateTimeFormatterM6100k);
        c2283o3.m6099j();
        c2283o3.m6091b(c2277i);
        c2283o3.m6100k(enumC2290v, c2258s);
        C2283o c2283o4 = new C2283o();
        EnumC2307a enumC2307a4 = EnumC2307a.HOUR_OF_DAY;
        c2283o4.m6096g(enumC2307a4, 2);
        c2283o4.m6092c(':');
        EnumC2307a enumC2307a5 = EnumC2307a.MINUTE_OF_HOUR;
        c2283o4.m6096g(enumC2307a5, 2);
        c2283o4.m6099j();
        c2283o4.m6092c(':');
        EnumC2307a enumC2307a6 = EnumC2307a.SECOND_OF_MINUTE;
        c2283o4.m6096g(enumC2307a6, 2);
        c2283o4.m6099j();
        c2283o4.m6091b(new C2274f(EnumC2307a.NANO_OF_SECOND));
        DateTimeFormatter dateTimeFormatterM6100k2 = c2283o4.m6100k(enumC2290v, null);
        C2283o c2283o5 = new C2283o();
        c2283o5.m6091b(enumC2280l);
        c2283o5.m6090a(dateTimeFormatterM6100k2);
        c2283o5.m6091b(c2277i);
        c2283o5.m6100k(enumC2290v, null);
        C2283o c2283o6 = new C2283o();
        c2283o6.m6091b(enumC2280l);
        c2283o6.m6090a(dateTimeFormatterM6100k2);
        c2283o6.m6099j();
        c2283o6.m6091b(c2277i);
        c2283o6.m6100k(enumC2290v, null);
        C2283o c2283o7 = new C2283o();
        c2283o7.m6091b(enumC2280l);
        c2283o7.m6090a(dateTimeFormatterM6100k);
        c2283o7.m6092c('T');
        c2283o7.m6090a(dateTimeFormatterM6100k2);
        DateTimeFormatter dateTimeFormatterM6100k3 = c2283o7.m6100k(enumC2290v, c2258s);
        C2283o c2283o8 = new C2283o();
        c2283o8.m6091b(enumC2280l);
        c2283o8.m6090a(dateTimeFormatterM6100k3);
        EnumC2280l enumC2280l2 = EnumC2280l.LENIENT;
        c2283o8.m6091b(enumC2280l2);
        c2283o8.m6091b(c2277i);
        EnumC2280l enumC2280l3 = EnumC2280l.STRICT;
        c2283o8.m6091b(enumC2280l3);
        DateTimeFormatter dateTimeFormatterM6100k4 = c2283o8.m6100k(enumC2290v, c2258s);
        C2283o c2283o9 = new C2283o();
        c2283o9.m6090a(dateTimeFormatterM6100k4);
        c2283o9.m6099j();
        c2283o9.m6092c('[');
        EnumC2280l enumC2280l4 = EnumC2280l.SENSITIVE;
        c2283o9.m6091b(enumC2280l4);
        int i = 1;
        c2283o9.m6091b(new C2275g(i));
        c2283o9.m6092c(']');
        c2283o9.m6100k(enumC2290v, c2258s);
        C2283o c2283o10 = new C2283o();
        c2283o10.m6090a(dateTimeFormatterM6100k3);
        c2283o10.m6099j();
        c2283o10.m6091b(c2277i);
        c2283o10.m6099j();
        c2283o10.m6092c('[');
        c2283o10.m6091b(enumC2280l4);
        c2283o10.m6091b(new C2275g(i));
        c2283o10.m6092c(']');
        c2283o10.m6100k(enumC2290v, c2258s);
        C2283o c2283o11 = new C2283o();
        c2283o11.m6091b(enumC2280l);
        c2283o11.m6097h(enumC2307a, 4, 10, enumC2291w);
        c2283o11.m6092c('-');
        c2283o11.m6096g(EnumC2307a.DAY_OF_YEAR, 3);
        c2283o11.m6099j();
        c2283o11.m6091b(c2277i);
        c2283o11.m6100k(enumC2290v, c2258s);
        C2283o c2283o12 = new C2283o();
        c2283o12.m6091b(enumC2280l);
        c2283o12.m6097h(AbstractC2315i.f8012c, 4, 10, enumC2291w);
        c2283o12.m6093d("-W");
        c2283o12.m6096g(AbstractC2315i.f8011b, 2);
        c2283o12.m6092c('-');
        EnumC2307a enumC2307a7 = EnumC2307a.DAY_OF_WEEK;
        c2283o12.m6096g(enumC2307a7, 1);
        c2283o12.m6099j();
        c2283o12.m6091b(c2277i);
        c2283o12.m6100k(enumC2290v, c2258s);
        C2283o c2283o13 = new C2283o();
        c2283o13.m6091b(enumC2280l);
        c2283o13.m6091b(new C2275g(0));
        f7895f = c2283o13.m6100k(enumC2290v, null);
        C2283o c2283o14 = new C2283o();
        c2283o14.m6091b(enumC2280l);
        c2283o14.m6096g(enumC2307a, 4);
        c2283o14.m6096g(enumC2307a2, 2);
        c2283o14.m6096g(enumC2307a3, 2);
        c2283o14.m6099j();
        c2283o14.m6091b(enumC2280l2);
        c2283o14.m6091b(new C2277i("+HHMMss", "Z"));
        c2283o14.m6091b(enumC2280l3);
        c2283o14.m6100k(enumC2290v, c2258s);
        HashMap map = new HashMap();
        map.put(1L, "Mon");
        map.put(2L, "Tue");
        map.put(3L, "Wed");
        map.put(4L, "Thu");
        map.put(5L, "Fri");
        map.put(6L, "Sat");
        map.put(7L, "Sun");
        HashMap map2 = new HashMap();
        map2.put(1L, "Jan");
        map2.put(2L, "Feb");
        map2.put(3L, "Mar");
        map2.put(4L, "Apr");
        map2.put(5L, "May");
        map2.put(6L, "Jun");
        map2.put(7L, "Jul");
        map2.put(8L, "Aug");
        map2.put(9L, "Sep");
        map2.put(10L, "Oct");
        map2.put(11L, "Nov");
        map2.put(12L, "Dec");
        C2283o c2283o15 = new C2283o();
        c2283o15.m6091b(enumC2280l);
        c2283o15.m6091b(enumC2280l2);
        c2283o15.m6099j();
        c2283o15.m6094e(enumC2307a7, map);
        c2283o15.m6093d(", ");
        c2283o15.m6098i();
        c2283o15.m6097h(enumC2307a3, 1, 2, EnumC2291w.NOT_NEGATIVE);
        c2283o15.m6092c(' ');
        c2283o15.m6094e(enumC2307a2, map2);
        c2283o15.m6092c(' ');
        c2283o15.m6096g(enumC2307a, 4);
        c2283o15.m6092c(' ');
        c2283o15.m6096g(enumC2307a4, 2);
        c2283o15.m6092c(':');
        c2283o15.m6096g(enumC2307a5, 2);
        c2283o15.m6099j();
        c2283o15.m6092c(':');
        c2283o15.m6096g(enumC2307a6, 2);
        c2283o15.m6098i();
        c2283o15.m6092c(' ');
        c2283o15.m6091b(new C2277i("+HHMM", "GMT"));
        RFC_1123_DATE_TIME = c2283o15.m6100k(EnumC2290v.SMART, c2258s);
    }

    public DateTimeFormatter(C2272d c2272d, Locale locale, EnumC2290v enumC2290v, InterfaceC2251l interfaceC2251l) {
        C2288t c2288t = C2288t.f7951a;
        this.f7896a = c2272d;
        Objects.requireNonNull(locale, "locale");
        this.f7897b = locale;
        this.f7898c = c2288t;
        Objects.requireNonNull(enumC2290v, "resolverStyle");
        this.f7899d = enumC2290v;
        this.f7900e = interfaceC2251l;
    }

    /* JADX INFO: renamed from: a */
    public final String m6072a(InterfaceC2319m interfaceC2319m) {
        StringBuilder sb = new StringBuilder(32);
        try {
            this.f7896a.mo6075s(new C2286r(interfaceC2319m, this), sb);
            return sb.toString();
        } catch (IOException e) {
            throw new C2228b(e.getMessage(), e);
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x027f  */
    /* JADX WARN: Code duplicated, block: B:132:0x0316  */
    /* JADX WARN: Code duplicated, block: B:134:0x0324  */
    /* JADX WARN: Code duplicated, block: B:135:0x034f  */
    /* JADX WARN: Code duplicated, block: B:169:0x028f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:170:0x0297 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:172:0x0279 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:173:0x0279 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:93:0x025b  */
    /* JADX INFO: renamed from: b */
    public final C2289u m6073b(CharSequence charSequence) {
        InterfaceC2323q interfaceC2323q;
        EnumC2307a enumC2307a;
        EnumC2307a enumC2307a2;
        boolean zContainsKey;
        Map map;
        InterfaceC2323q interfaceC2323q2;
        int i = 0;
        ParsePosition parsePosition = new ParsePosition(0);
        C2284p c2284p = new C2284p(this);
        int iMo6074F = this.f7896a.mo6074F(c2284p, charSequence, parsePosition.getIndex());
        if (iMo6074F < 0) {
            parsePosition.setErrorIndex(~iMo6074F);
            c2284p = null;
        } else {
            parsePosition.setIndex(iMo6074F);
        }
        if (c2284p != null) {
            DateTimeFormatter dateTimeFormatter = c2284p.f7940a;
            if (parsePosition.getErrorIndex() < 0 && parsePosition.getIndex() >= charSequence.length()) {
                C2289u c2289uM6104c = c2284p.m6104c();
                InterfaceC2251l interfaceC2251l = c2284p.m6104c().f7954c;
                if (interfaceC2251l == null && (interfaceC2251l = dateTimeFormatter.f7900e) == null) {
                    interfaceC2251l = C2258s.f7872c;
                }
                c2289uM6104c.f7954c = interfaceC2251l;
                ZoneId zoneId = c2289uM6104c.f7953b;
                if (zoneId == null) {
                    dateTimeFormatter.getClass();
                    zoneId = null;
                }
                c2289uM6104c.f7953b = zoneId;
                c2289uM6104c.f7956e = this.f7899d;
                c2289uM6104c.m6111q();
                c2289uM6104c.m6116w(c2289uM6104c.f7954c.mo6006Y(c2289uM6104c.f7952a, c2289uM6104c.f7956e));
                c2289uM6104c.m6114t();
                if (((HashMap) c2289uM6104c.f7952a).size() > 0) {
                    loop0: while (i < 50) {
                        Iterator it = ((HashMap) c2289uM6104c.f7952a).entrySet().iterator();
                        do {
                            if (!it.hasNext()) {
                                break loop0;
                            }
                            interfaceC2323q2 = (InterfaceC2323q) ((Map.Entry) it.next()).getKey();
                            InterfaceC2319m interfaceC2319mMo6173K = interfaceC2323q2.mo6173K(c2289uM6104c.f7952a, c2289uM6104c, c2289uM6104c.f7956e);
                            if (interfaceC2319mMo6173K != null) {
                                if (interfaceC2319mMo6173K instanceof ChronoZonedDateTime) {
                                    ChronoZonedDateTime chronoZonedDateTime = (ChronoZonedDateTime) interfaceC2319mMo6173K;
                                    ZoneId zoneId2 = c2289uM6104c.f7953b;
                                    if (zoneId2 == null) {
                                        c2289uM6104c.f7953b = chronoZonedDateTime.mo5991O();
                                    } else if (!zoneId2.equals(chronoZonedDateTime.mo5991O())) {
                                        throw new C2228b("ChronoZonedDateTime must use the effective parsed zone: " + c2289uM6104c.f7953b);
                                    }
                                    interfaceC2319mMo6173K = chronoZonedDateTime.mo5987C();
                                }
                                if (interfaceC2319mMo6173K instanceof InterfaceC2238e) {
                                    InterfaceC2238e interfaceC2238e = (InterfaceC2238e) interfaceC2319mMo6173K;
                                    c2289uM6104c.m6115v(interfaceC2238e.mo5966j(), C2304r.f7992d);
                                    c2289uM6104c.m6116w(interfaceC2238e.mo5968n());
                                    break;
                                }
                                if (interfaceC2319mMo6173K instanceof InterfaceC2232b) {
                                    c2289uM6104c.m6116w((InterfaceC2232b) interfaceC2319mMo6173K);
                                    break;
                                }
                                if (interfaceC2319mMo6173K instanceof C2297k) {
                                    c2289uM6104c.m6115v((C2297k) interfaceC2319mMo6173K, C2304r.f7992d);
                                    break;
                                }
                                C2207k.m5933g("Method resolve() can only return ChronoZonedDateTime, ChronoLocalDateTime, ChronoLocalDate or LocalTime");
                                return null;
                            }
                        } while (((HashMap) c2289uM6104c.f7952a).containsKey(interfaceC2323q2));
                        i++;
                    }
                    if (i == 50) {
                        C2207k.m5933g("One of the parsed fields has an incorrectly implemented resolve method");
                        return null;
                    }
                    if (i > 0) {
                        c2289uM6104c.m6111q();
                        c2289uM6104c.m6116w(c2289uM6104c.f7954c.mo6006Y(c2289uM6104c.f7952a, c2289uM6104c.f7956e));
                        c2289uM6104c.m6114t();
                    }
                }
                long j = 1000000;
                if (c2289uM6104c.f7958g == null) {
                    Map map2 = c2289uM6104c.f7952a;
                    EnumC2307a enumC2307a3 = EnumC2307a.MILLI_OF_SECOND;
                    boolean zContainsKey2 = ((HashMap) map2).containsKey(enumC2307a3);
                    Map map3 = c2289uM6104c.f7952a;
                    if (zContainsKey2) {
                        long jLongValue = ((Long) ((HashMap) map3).remove(enumC2307a3)).longValue();
                        Map map4 = c2289uM6104c.f7952a;
                        EnumC2307a enumC2307a4 = EnumC2307a.MICRO_OF_SECOND;
                        boolean zContainsKey3 = ((HashMap) map4).containsKey(enumC2307a4);
                        Map map5 = c2289uM6104c.f7952a;
                        if (zContainsKey3) {
                            long jLongValue2 = (((Long) ((HashMap) map5).get(enumC2307a4)).longValue() % 1000) + (jLongValue * 1000);
                            c2289uM6104c.m6117x(enumC2307a3, enumC2307a4, Long.valueOf(jLongValue2));
                            ((HashMap) c2289uM6104c.f7952a).remove(enumC2307a4);
                            ((HashMap) c2289uM6104c.f7952a).put(EnumC2307a.NANO_OF_SECOND, Long.valueOf(jLongValue2 * 1000));
                        } else {
                            ((HashMap) map5).put(EnumC2307a.NANO_OF_SECOND, Long.valueOf(jLongValue * 1000000));
                        }
                    } else {
                        EnumC2307a enumC2307a5 = EnumC2307a.MICRO_OF_SECOND;
                        if (((HashMap) map3).containsKey(enumC2307a5)) {
                            ((HashMap) c2289uM6104c.f7952a).put(EnumC2307a.NANO_OF_SECOND, Long.valueOf(((Long) ((HashMap) c2289uM6104c.f7952a).remove(enumC2307a5)).longValue() * 1000));
                        }
                    }
                    Map map6 = c2289uM6104c.f7952a;
                    EnumC2307a enumC2307a6 = EnumC2307a.HOUR_OF_DAY;
                    Long l = (Long) ((HashMap) map6).get(enumC2307a6);
                    if (l != null) {
                        Map map7 = c2289uM6104c.f7952a;
                        EnumC2307a enumC2307a7 = EnumC2307a.MINUTE_OF_HOUR;
                        Long l2 = (Long) ((HashMap) map7).get(enumC2307a7);
                        Map map8 = c2289uM6104c.f7952a;
                        EnumC2307a enumC2307a8 = EnumC2307a.SECOND_OF_MINUTE;
                        Long l3 = (Long) ((HashMap) map8).get(enumC2307a8);
                        Map map9 = c2289uM6104c.f7952a;
                        EnumC2307a enumC2307a9 = EnumC2307a.NANO_OF_SECOND;
                        Long l4 = (Long) ((HashMap) map9).get(enumC2307a9);
                        if ((l2 != null || (l3 == null && l4 == null)) && (l2 == null || l3 != null || l4 == null)) {
                            c2289uM6104c.m6113s(l.longValue(), l2 != null ? l2.longValue() : 0L, l3 != null ? l3.longValue() : 0L, l4 != null ? l4.longValue() : 0L);
                            ((HashMap) c2289uM6104c.f7952a).remove(enumC2307a6);
                            ((HashMap) c2289uM6104c.f7952a).remove(enumC2307a7);
                            ((HashMap) c2289uM6104c.f7952a).remove(enumC2307a8);
                            ((HashMap) c2289uM6104c.f7952a).remove(enumC2307a9);
                        } else {
                            j = 1000000;
                        }
                    }
                    if (c2289uM6104c.f7956e != EnumC2290v.LENIENT && ((HashMap) c2289uM6104c.f7952a).size() > 0) {
                        for (Map.Entry entry : ((HashMap) c2289uM6104c.f7952a).entrySet()) {
                            interfaceC2323q = (InterfaceC2323q) entry.getKey();
                            if (interfaceC2323q instanceof EnumC2307a) {
                                enumC2307a = (EnumC2307a) interfaceC2323q;
                                if (enumC2307a.m6171e0()) {
                                    enumC2307a.m6170d0(((Long) entry.getValue()).longValue());
                                }
                            }
                        }
                    }
                } else if (c2289uM6104c.f7956e != EnumC2290v.LENIENT) {
                    while (r0.hasNext()) {
                        interfaceC2323q = (InterfaceC2323q) entry.getKey();
                        if (interfaceC2323q instanceof EnumC2307a) {
                            enumC2307a = (EnumC2307a) interfaceC2323q;
                            if (enumC2307a.m6171e0()) {
                                enumC2307a.m6170d0(((Long) entry.getValue()).longValue());
                            }
                        }
                    }
                }
                InterfaceC2232b interfaceC2232b = c2289uM6104c.f7957f;
                if (interfaceC2232b != null) {
                    c2289uM6104c.m6110p(interfaceC2232b);
                }
                C2297k c2297k = c2289uM6104c.f7958g;
                if (c2297k != null) {
                    c2289uM6104c.m6110p(c2297k);
                    if (c2289uM6104c.f7957f != null && ((HashMap) c2289uM6104c.f7952a).size() > 0) {
                        c2289uM6104c.m6110p(c2289uM6104c.f7957f.mo6020Q(c2289uM6104c.f7958g));
                    }
                }
                if (c2289uM6104c.f7957f != null && c2289uM6104c.f7958g != null) {
                    C2304r c2304r = c2289uM6104c.f7959h;
                    c2304r.getClass();
                    C2304r c2304r2 = C2304r.f7992d;
                    if (c2304r != c2304r2) {
                        c2289uM6104c.f7957f = c2289uM6104c.f7957f.mo6022X(c2289uM6104c.f7959h);
                        c2289uM6104c.f7959h = c2304r2;
                    }
                }
                if (c2289uM6104c.f7958g == null) {
                    if (((HashMap) c2289uM6104c.f7952a).containsKey(EnumC2307a.INSTANT_SECONDS)) {
                        Map map10 = c2289uM6104c.f7952a;
                        enumC2307a2 = EnumC2307a.NANO_OF_SECOND;
                        zContainsKey = ((HashMap) map10).containsKey(enumC2307a2);
                        map = c2289uM6104c.f7952a;
                        if (zContainsKey) {
                            long jLongValue3 = ((Long) ((HashMap) map).get(enumC2307a2)).longValue();
                            ((HashMap) c2289uM6104c.f7952a).put(EnumC2307a.MICRO_OF_SECOND, Long.valueOf(jLongValue3 / 1000));
                            ((HashMap) c2289uM6104c.f7952a).put(EnumC2307a.MILLI_OF_SECOND, Long.valueOf(jLongValue3 / j));
                        } else {
                            ((HashMap) map).put(enumC2307a2, 0L);
                            ((HashMap) c2289uM6104c.f7952a).put(EnumC2307a.MICRO_OF_SECOND, 0L);
                            ((HashMap) c2289uM6104c.f7952a).put(EnumC2307a.MILLI_OF_SECOND, 0L);
                        }
                    } else if (((HashMap) c2289uM6104c.f7952a).containsKey(EnumC2307a.SECOND_OF_DAY)) {
                        Map map11 = c2289uM6104c.f7952a;
                        enumC2307a2 = EnumC2307a.NANO_OF_SECOND;
                        zContainsKey = ((HashMap) map11).containsKey(enumC2307a2);
                        map = c2289uM6104c.f7952a;
                        if (zContainsKey) {
                            long jLongValue4 = ((Long) ((HashMap) map).get(enumC2307a2)).longValue();
                            ((HashMap) c2289uM6104c.f7952a).put(EnumC2307a.MICRO_OF_SECOND, Long.valueOf(jLongValue4 / 1000));
                            ((HashMap) c2289uM6104c.f7952a).put(EnumC2307a.MILLI_OF_SECOND, Long.valueOf(jLongValue4 / j));
                        } else {
                            ((HashMap) map).put(enumC2307a2, 0L);
                            ((HashMap) c2289uM6104c.f7952a).put(EnumC2307a.MICRO_OF_SECOND, 0L);
                            ((HashMap) c2289uM6104c.f7952a).put(EnumC2307a.MILLI_OF_SECOND, 0L);
                        }
                    } else if (((HashMap) c2289uM6104c.f7952a).containsKey(EnumC2307a.SECOND_OF_MINUTE)) {
                        Map map12 = c2289uM6104c.f7952a;
                        enumC2307a2 = EnumC2307a.NANO_OF_SECOND;
                        zContainsKey = ((HashMap) map12).containsKey(enumC2307a2);
                        map = c2289uM6104c.f7952a;
                        if (zContainsKey) {
                            long jLongValue5 = ((Long) ((HashMap) map).get(enumC2307a2)).longValue();
                            ((HashMap) c2289uM6104c.f7952a).put(EnumC2307a.MICRO_OF_SECOND, Long.valueOf(jLongValue5 / 1000));
                            ((HashMap) c2289uM6104c.f7952a).put(EnumC2307a.MILLI_OF_SECOND, Long.valueOf(jLongValue5 / j));
                        } else {
                            ((HashMap) map).put(enumC2307a2, 0L);
                            ((HashMap) c2289uM6104c.f7952a).put(EnumC2307a.MICRO_OF_SECOND, 0L);
                            ((HashMap) c2289uM6104c.f7952a).put(EnumC2307a.MILLI_OF_SECOND, 0L);
                        }
                    }
                }
                if (c2289uM6104c.f7957f != null && c2289uM6104c.f7958g != null) {
                    Long l5 = (Long) ((HashMap) c2289uM6104c.f7952a).get(EnumC2307a.OFFSET_SECONDS);
                    if (l5 != null) {
                        ((HashMap) c2289uM6104c.f7952a).put(EnumC2307a.INSTANT_SECONDS, Long.valueOf(c2289uM6104c.f7957f.mo6020Q(c2289uM6104c.f7958g).mo5958J(ZoneOffset.m5981f0(l5.intValue())).m5998c0()));
                        return c2289uM6104c;
                    }
                    if (c2289uM6104c.f7953b != null) {
                        ((HashMap) c2289uM6104c.f7952a).put(EnumC2307a.INSTANT_SECONDS, Long.valueOf(c2289uM6104c.f7957f.mo6020Q(c2289uM6104c.f7958g).mo5958J(c2289uM6104c.f7953b).m5998c0()));
                    }
                }
                return c2289uM6104c;
            }
        }
        String string = charSequence.length() > 64 ? charSequence.subSequence(0, 64).toString() + "..." : charSequence.toString();
        if (parsePosition.getErrorIndex() >= 0) {
            String str = "Text '" + string + "' could not be parsed at index " + parsePosition.getErrorIndex();
            parsePosition.getErrorIndex();
            throw new DateTimeParseException(str, charSequence);
        }
        String str2 = "Text '" + string + "' could not be parsed, unparsed text found at index " + parsePosition.getIndex();
        parsePosition.getIndex();
        throw new DateTimeParseException(str2, charSequence);
    }

    public final String toString() {
        String string = this.f7896a.toString();
        return string.startsWith("[") ? string : string.substring(1, string.length() - 1);
    }
}
