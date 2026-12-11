package p008j$.time.format;

import io.ktor.util.date.GMTDateParser;
import java.text.ParsePosition;
import java.util.AbstractMap;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import p008j$.time.C2228b;
import p008j$.time.C2294h;
import p008j$.time.C2297k;
import p008j$.time.C2331y;
import p008j$.time.LocalDateTime;
import p008j$.time.ZoneId;
import p008j$.time.ZoneOffset;
import p008j$.time.temporal.EnumC2307a;
import p008j$.time.temporal.InterfaceC2319m;
import p008j$.time.zone.C2340h;

/* JADX INFO: renamed from: j$.time.format.g */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes2.dex */
public final class C2275g implements InterfaceC2273e {

    /* JADX INFO: renamed from: b */
    public static volatile Map.Entry f7908b;

    /* JADX INFO: renamed from: c */
    public static volatile Map.Entry f7909c;

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f7910a;

    public /* synthetic */ C2275g(int i) {
        this.f7910a = i;
    }

    /* JADX INFO: renamed from: a */
    public static int m6079a(C2284p c2284p, CharSequence charSequence, int i, int i2, C2277i c2277i) {
        String upperCase = charSequence.subSequence(i, i2).toString().toUpperCase();
        if (i2 >= charSequence.length()) {
            c2284p.m6106e(ZoneId.m5973K(upperCase, true));
            return i2;
        }
        if (charSequence.charAt(i2) == '0' || c2284p.m6103a(charSequence.charAt(i2), 'Z')) {
            c2284p.m6106e(ZoneId.m5973K(upperCase, true));
            return i2;
        }
        C2284p c2284p2 = new C2284p(c2284p.f7940a);
        c2284p2.f7941b = c2284p.f7941b;
        c2284p2.f7942c = c2284p.f7942c;
        int iMo6074F = c2277i.mo6074F(c2284p2, charSequence, i2);
        try {
            if (iMo6074F >= 0) {
                c2284p.m6106e(ZoneId.m5974N(upperCase, ZoneOffset.m5981f0((int) c2284p2.m6105d(EnumC2307a.OFFSET_SECONDS).longValue())));
                return iMo6074F;
            }
            if (c2277i == C2277i.f7918e) {
                return ~i;
            }
            c2284p.m6106e(ZoneId.m5973K(upperCase, true));
            return i2;
        } catch (C2228b unused) {
            return ~i;
        }
    }

    @Override // p008j$.time.format.InterfaceC2273e
    /* JADX INFO: renamed from: F */
    public final int mo6074F(C2284p c2284p, CharSequence charSequence, int i) {
        int i2;
        int i3 = 1;
        switch (this.f7910a) {
            case 0:
                C2283o c2283o = new C2283o();
                c2283o.m6090a(DateTimeFormatter.ISO_LOCAL_DATE);
                c2283o.m6092c('T');
                EnumC2307a enumC2307a = EnumC2307a.HOUR_OF_DAY;
                c2283o.m6096g(enumC2307a, 2);
                c2283o.m6092c(':');
                EnumC2307a enumC2307a2 = EnumC2307a.MINUTE_OF_HOUR;
                c2283o.m6096g(enumC2307a2, 2);
                c2283o.m6092c(':');
                EnumC2307a enumC2307a3 = EnumC2307a.SECOND_OF_MINUTE;
                c2283o.m6096g(enumC2307a3, 2);
                EnumC2307a enumC2307a4 = EnumC2307a.NANO_OF_SECOND;
                c2283o.m6091b(new C2274f(enumC2307a4));
                c2283o.m6092c('Z');
                C2272d c2272d = c2283o.m6101l(Locale.getDefault(), EnumC2290v.SMART, null).f7896a;
                if (c2272d.f7906b) {
                    c2272d = new C2272d(c2272d.f7905a, false);
                }
                C2284p c2284p2 = new C2284p(c2284p.f7940a);
                c2284p2.f7941b = c2284p.f7941b;
                c2284p2.f7942c = c2284p.f7942c;
                int iMo6074F = c2272d.mo6074F(c2284p2, charSequence, i);
                if (iMo6074F < 0) {
                    return iMo6074F;
                }
                long jLongValue = c2284p2.m6105d(EnumC2307a.YEAR).longValue();
                int iIntValue = c2284p2.m6105d(EnumC2307a.MONTH_OF_YEAR).intValue();
                int iIntValue2 = c2284p2.m6105d(EnumC2307a.DAY_OF_MONTH).intValue();
                int iIntValue3 = c2284p2.m6105d(enumC2307a).intValue();
                int iIntValue4 = c2284p2.m6105d(enumC2307a2).intValue();
                Long lM6105d = c2284p2.m6105d(enumC2307a3);
                Long lM6105d2 = c2284p2.m6105d(enumC2307a4);
                int iIntValue5 = lM6105d != null ? lM6105d.intValue() : 0;
                int iIntValue6 = lM6105d2 != null ? lM6105d2.intValue() : 0;
                if (iIntValue3 == 24 && iIntValue4 == 0 && iIntValue5 == 0 && iIntValue6 == 0) {
                    iIntValue3 = 0;
                } else {
                    if (iIntValue3 == 23 && iIntValue4 == 59 && iIntValue5 == 60) {
                        c2284p.m6104c().f7955d = true;
                        iIntValue5 = 59;
                    }
                    i3 = 0;
                }
                int i4 = ((int) jLongValue) % 10000;
                try {
                    LocalDateTime localDateTime = LocalDateTime.f7808c;
                    C2294h c2294hM6121h0 = C2294h.m6121h0(i4, iIntValue, iIntValue2);
                    C2297k c2297kM6142V = C2297k.m6142V(iIntValue3, iIntValue4, iIntValue5, 0);
                    return c2284p.m6107f(enumC2307a4, iIntValue6, i, c2284p.m6107f(EnumC2307a.INSTANT_SECONDS, new LocalDateTime(c2294hM6121h0, c2297kM6142V).m5965g0(c2294hM6121h0.m6132l0(i3), c2297kM6142V).m6033A(ZoneOffset.UTC) + Math.multiplyExact(jLongValue / 10000, 315569520000L), i, iMo6074F));
                } catch (RuntimeException unused) {
                    return ~i;
                }
            default:
                int length = charSequence.length();
                if (i > length) {
                    throw new IndexOutOfBoundsException();
                }
                if (i != length) {
                    char cCharAt = charSequence.charAt(i);
                    if (cCharAt == '+' || cCharAt == '-') {
                        return m6079a(c2284p, charSequence, i, i, C2277i.f7918e);
                    }
                    int i5 = i + 2;
                    if (length >= i5) {
                        char cCharAt2 = charSequence.charAt(i + 1);
                        if (c2284p.m6103a(cCharAt, 'U') && c2284p.m6103a(cCharAt2, 'T')) {
                            int i6 = i + 3;
                            return (length < i6 || !c2284p.m6103a(charSequence.charAt(i5), 'C')) ? m6079a(c2284p, charSequence, i, i5, C2277i.f7919f) : m6079a(c2284p, charSequence, i, i6, C2277i.f7919f);
                        }
                        if (c2284p.m6103a(cCharAt, 'G') && length >= (i2 = i + 3) && c2284p.m6103a(cCharAt2, GMTDateParser.MONTH) && c2284p.m6103a(charSequence.charAt(i5), 'T')) {
                            int i7 = i + 4;
                            if (length < i7 || !c2284p.m6103a(charSequence.charAt(i2), '0')) {
                                return m6079a(c2284p, charSequence, i, i2, C2277i.f7919f);
                            }
                            c2284p.m6106e(ZoneId.m5973K("GMT0", true));
                            return i7;
                        }
                    }
                    Set<String> set = C2340h.f8075d;
                    int size = set.size();
                    Map.Entry simpleImmutableEntry = c2284p.f7941b ? f7908b : f7909c;
                    if (simpleImmutableEntry == null || ((Integer) simpleImmutableEntry.getKey()).intValue() != size) {
                        synchronized (this) {
                            try {
                                simpleImmutableEntry = c2284p.f7941b ? f7908b : f7909c;
                                if (simpleImmutableEntry == null || ((Integer) simpleImmutableEntry.getKey()).intValue() != size) {
                                    Integer numValueOf = Integer.valueOf(size);
                                    C2279k c2279k = c2284p.f7941b ? new C2279k("", null, null) : new C2278j("", null, null);
                                    for (String str : set) {
                                        c2279k.m6088a(str, str);
                                    }
                                    simpleImmutableEntry = new AbstractMap.SimpleImmutableEntry(numValueOf, c2279k);
                                    if (c2284p.f7941b) {
                                        f7908b = simpleImmutableEntry;
                                    } else {
                                        f7909c = simpleImmutableEntry;
                                    }
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    }
                    C2279k c2279k2 = (C2279k) simpleImmutableEntry.getValue();
                    ParsePosition parsePosition = new ParsePosition(i);
                    String strM6089c = c2279k2.m6089c(charSequence, parsePosition);
                    if (strM6089c != null) {
                        c2284p.m6106e(ZoneId.m5973K(strM6089c, true));
                        return parsePosition.getIndex();
                    }
                    if (c2284p.m6103a(cCharAt, 'Z')) {
                        c2284p.m6106e(ZoneOffset.UTC);
                        return i + 1;
                    }
                    break;
                }
                return ~i;
        }
    }

    @Override // p008j$.time.format.InterfaceC2273e
    /* JADX INFO: renamed from: s */
    public final boolean mo6075s(C2286r c2286r, StringBuilder sb) {
        int i = 0;
        switch (this.f7910a) {
            case 0:
                Long lM6109a = c2286r.m6109a(EnumC2307a.INSTANT_SECONDS);
                InterfaceC2319m interfaceC2319m = c2286r.f7948a;
                EnumC2307a enumC2307a = EnumC2307a.NANO_OF_SECOND;
                Long lValueOf = interfaceC2319m.mo5952h(enumC2307a) ? Long.valueOf(interfaceC2319m.mo5953i(enumC2307a)) : null;
                if (lM6109a == null) {
                    return false;
                }
                long jLongValue = lM6109a.longValue();
                int iM6180a = enumC2307a.f8004b.m6180a(lValueOf != null ? lValueOf.longValue() : 0L, enumC2307a);
                if (jLongValue >= -62167219200L) {
                    long j = jLongValue - 253402300800L;
                    long jFloorDiv = Math.floorDiv(j, 315569520000L) + 1;
                    LocalDateTime localDateTimeM5957V = LocalDateTime.m5957V(Math.floorMod(j, 315569520000L) - 62167219200L, 0, ZoneOffset.UTC);
                    if (jFloorDiv > 0) {
                        sb.append('+');
                        sb.append(jFloorDiv);
                    }
                    sb.append(localDateTimeM5957V);
                    if (localDateTimeM5957V.f7811b.f7979c == 0) {
                        sb.append(":00");
                    }
                } else {
                    long j2 = jLongValue + 62167219200L;
                    long j3 = j2 / 315569520000L;
                    long j4 = j2 % 315569520000L;
                    LocalDateTime localDateTimeM5957V2 = LocalDateTime.m5957V(j4 - 62167219200L, 0, ZoneOffset.UTC);
                    int length = sb.length();
                    sb.append(localDateTimeM5957V2);
                    if (localDateTimeM5957V2.f7811b.f7979c == 0) {
                        sb.append(":00");
                    }
                    if (j3 < 0) {
                        if (localDateTimeM5957V2.f7810a.f7967a == -10000) {
                            sb.replace(length, length + 2, Long.toString(j3 - 1));
                        } else if (j4 == 0) {
                            sb.insert(length, j3);
                        } else {
                            sb.insert(length + 1, Math.abs(j3));
                        }
                    }
                }
                if (iM6180a > 0) {
                    sb.append('.');
                    int i2 = 100000000;
                    while (true) {
                        if (iM6180a > 0 || i % 3 != 0 || i < -2) {
                            int i3 = iM6180a / i2;
                            sb.append((char) (i3 + 48));
                            iM6180a -= i3 * i2;
                            i2 /= 10;
                            i++;
                        }
                    }
                }
                sb.append('Z');
                return true;
            default:
                C2331y c2331y = C2283o.f7934f;
                InterfaceC2319m interfaceC2319m2 = c2286r.f7948a;
                Object objMo5947b = interfaceC2319m2.mo5947b(c2331y);
                if (objMo5947b == null && c2286r.f7950c == 0) {
                    throw new C2228b("Unable to extract " + c2331y + " from temporal " + interfaceC2319m2);
                }
                ZoneId zoneId = (ZoneId) objMo5947b;
                if (zoneId == null) {
                    return false;
                }
                sb.append(zoneId.getId());
                return true;
        }
    }

    public final String toString() {
        switch (this.f7910a) {
            case 0:
                return "Instant()";
            default:
                return "ZoneRegionId()";
        }
    }
}
