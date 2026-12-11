package p008j$.time.format;

import androidx.media3.common.C0104C;
import io.ktor.sse.ServerSentEventKt;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import p008j$.nio.file.C2207k;
import p008j$.time.AbstractC2229c;
import p008j$.time.C2228b;
import p008j$.time.C2294h;
import p008j$.time.C2297k;
import p008j$.time.C2304r;
import p008j$.time.C2331y;
import p008j$.time.Instant;
import p008j$.time.ZoneId;
import p008j$.time.ZoneOffset;
import p008j$.time.chrono.ChronoZonedDateTime;
import p008j$.time.chrono.InterfaceC2232b;
import p008j$.time.chrono.InterfaceC2251l;
import p008j$.time.temporal.AbstractC2324r;
import p008j$.time.temporal.C2325s;
import p008j$.time.temporal.EnumC2307a;
import p008j$.time.temporal.InterfaceC2319m;
import p008j$.time.temporal.InterfaceC2323q;

/* JADX INFO: renamed from: j$.time.format.u */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes2.dex */
public final class C2289u implements InterfaceC2319m {

    /* JADX INFO: renamed from: b */
    public ZoneId f7953b;

    /* JADX INFO: renamed from: c */
    public InterfaceC2251l f7954c;

    /* JADX INFO: renamed from: d */
    public boolean f7955d;

    /* JADX INFO: renamed from: e */
    public EnumC2290v f7956e;

    /* JADX INFO: renamed from: f */
    public InterfaceC2232b f7957f;

    /* JADX INFO: renamed from: g */
    public C2297k f7958g;

    /* JADX INFO: renamed from: a */
    public final Map f7952a = new HashMap();

    /* JADX INFO: renamed from: h */
    public C2304r f7959h = C2304r.f7992d;

    @Override // p008j$.time.temporal.InterfaceC2319m
    /* JADX INFO: renamed from: b */
    public final Object mo5947b(C2331y c2331y) {
        if (c2331y == AbstractC2324r.f8020a) {
            return this.f7953b;
        }
        if (c2331y == AbstractC2324r.f8021b) {
            return this.f7954c;
        }
        if (c2331y == AbstractC2324r.f8025f) {
            InterfaceC2232b interfaceC2232b = this.f7957f;
            if (interfaceC2232b != null) {
                return C2294h.m6119K(interfaceC2232b);
            }
            return null;
        }
        if (c2331y == AbstractC2324r.f8026g) {
            return this.f7958g;
        }
        if (c2331y == AbstractC2324r.f8023d) {
            Long l = (Long) ((HashMap) this.f7952a).get(EnumC2307a.OFFSET_SECONDS);
            if (l != null) {
                return ZoneOffset.m5981f0(l.intValue());
            }
            ZoneId zoneId = this.f7953b;
            return zoneId instanceof ZoneOffset ? zoneId : c2331y.m6196k(this);
        }
        if (c2331y == AbstractC2324r.f8024e) {
            return c2331y.m6196k(this);
        }
        if (c2331y == AbstractC2324r.f8022c) {
            return null;
        }
        return c2331y.m6196k(this);
    }

    @Override // p008j$.time.temporal.InterfaceC2319m
    /* JADX INFO: renamed from: h */
    public final boolean mo5952h(InterfaceC2323q interfaceC2323q) {
        if (((HashMap) this.f7952a).containsKey(interfaceC2323q)) {
            return true;
        }
        InterfaceC2232b interfaceC2232b = this.f7957f;
        if (interfaceC2232b != null && interfaceC2232b.mo5952h(interfaceC2323q)) {
            return true;
        }
        C2297k c2297k = this.f7958g;
        if (c2297k == null || !c2297k.mo5952h(interfaceC2323q)) {
            return (interfaceC2323q == null || (interfaceC2323q instanceof EnumC2307a) || !interfaceC2323q.mo6172s(this)) ? false : true;
        }
        return true;
    }

    @Override // p008j$.time.temporal.InterfaceC2319m
    /* JADX INFO: renamed from: i */
    public final long mo5953i(InterfaceC2323q interfaceC2323q) {
        Objects.requireNonNull(interfaceC2323q, "field");
        Long l = (Long) ((HashMap) this.f7952a).get(interfaceC2323q);
        if (l != null) {
            return l.longValue();
        }
        InterfaceC2232b interfaceC2232b = this.f7957f;
        if (interfaceC2232b != null && interfaceC2232b.mo5952h(interfaceC2323q)) {
            return this.f7957f.mo5953i(interfaceC2323q);
        }
        C2297k c2297k = this.f7958g;
        if (c2297k != null && c2297k.mo5952h(interfaceC2323q)) {
            return this.f7958g.mo5953i(interfaceC2323q);
        }
        if (interfaceC2323q instanceof EnumC2307a) {
            throw new C2325s(AbstractC2229c.m5997a("Unsupported field: ", interfaceC2323q));
        }
        return interfaceC2323q.mo6168V(this);
    }

    /* JADX INFO: renamed from: p */
    public final void m6110p(InterfaceC2319m interfaceC2319m) {
        Iterator it = ((HashMap) this.f7952a).entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            InterfaceC2323q interfaceC2323q = (InterfaceC2323q) entry.getKey();
            if (interfaceC2319m.mo5952h(interfaceC2323q)) {
                try {
                    long jMo5953i = interfaceC2319m.mo5953i(interfaceC2323q);
                    long jLongValue = ((Long) entry.getValue()).longValue();
                    if (jMo5953i != jLongValue) {
                        throw new C2228b("Conflict found: Field " + interfaceC2323q + ServerSentEventKt.SPACE + jMo5953i + " differs from " + interfaceC2323q + ServerSentEventKt.SPACE + jLongValue + " derived from " + interfaceC2319m);
                    }
                    it.remove();
                } catch (RuntimeException unused) {
                    continue;
                }
            }
        }
    }

    /* JADX INFO: renamed from: q */
    public final void m6111q() {
        if (((HashMap) this.f7952a).containsKey(EnumC2307a.INSTANT_SECONDS)) {
            ZoneId zoneId = this.f7953b;
            if (zoneId != null) {
                m6112r(zoneId);
                return;
            }
            Long l = (Long) ((HashMap) this.f7952a).get(EnumC2307a.OFFSET_SECONDS);
            if (l != null) {
                m6112r(ZoneOffset.m5981f0(l.intValue()));
            }
        }
    }

    /* JADX INFO: renamed from: r */
    public final void m6112r(ZoneId zoneId) {
        Map map = this.f7952a;
        EnumC2307a enumC2307a = EnumC2307a.INSTANT_SECONDS;
        ChronoZonedDateTime chronoZonedDateTimeMo6015Z = this.f7954c.mo6015Z(Instant.m5944s(((Long) ((HashMap) map).remove(enumC2307a)).longValue(), 0), zoneId);
        m6116w(chronoZonedDateTimeMo6015Z.mo5995n());
        m6117x(enumC2307a, EnumC2307a.SECOND_OF_DAY, Long.valueOf(chronoZonedDateTimeMo6015Z.mo5993j().m6152k0()));
    }

    /* JADX INFO: renamed from: s */
    public final void m6113s(long j, long j2, long j3, long j4) {
        if (this.f7956e == EnumC2290v.LENIENT) {
            long jAddExact = Math.addExact(Math.addExact(Math.addExact(Math.multiplyExact(j, 3600000000000L), Math.multiplyExact(j2, 60000000000L)), Math.multiplyExact(j3, C0104C.NANOS_PER_SECOND)), j4);
            m6115v(C2297k.m6143b0(Math.floorMod(jAddExact, 86400000000000L)), C2304r.m6163a(0, 0, (int) Math.floorDiv(jAddExact, 86400000000000L)));
            return;
        }
        EnumC2307a enumC2307a = EnumC2307a.MINUTE_OF_HOUR;
        int iM6180a = enumC2307a.f8004b.m6180a(j2, enumC2307a);
        EnumC2307a enumC2307a2 = EnumC2307a.NANO_OF_SECOND;
        int iM6180a2 = enumC2307a2.f8004b.m6180a(j4, enumC2307a2);
        if (this.f7956e == EnumC2290v.SMART && j == 24 && iM6180a == 0 && j3 == 0 && iM6180a2 == 0) {
            m6115v(C2297k.f7975g, C2304r.m6163a(0, 0, 1));
            return;
        }
        EnumC2307a enumC2307a3 = EnumC2307a.HOUR_OF_DAY;
        int iM6180a3 = enumC2307a3.f8004b.m6180a(j, enumC2307a3);
        EnumC2307a enumC2307a4 = EnumC2307a.SECOND_OF_MINUTE;
        m6115v(C2297k.m6142V(iM6180a3, iM6180a, enumC2307a4.f8004b.m6180a(j3, enumC2307a4), iM6180a2), C2304r.f7992d);
    }

    /* JADX INFO: renamed from: t */
    public final void m6114t() {
        Map map = this.f7952a;
        EnumC2307a enumC2307a = EnumC2307a.CLOCK_HOUR_OF_DAY;
        if (((HashMap) map).containsKey(enumC2307a)) {
            long jLongValue = ((Long) ((HashMap) this.f7952a).remove(enumC2307a)).longValue();
            EnumC2290v enumC2290v = this.f7956e;
            if (enumC2290v == EnumC2290v.STRICT || (enumC2290v == EnumC2290v.SMART && jLongValue != 0)) {
                enumC2307a.m6170d0(jLongValue);
            }
            EnumC2307a enumC2307a2 = EnumC2307a.HOUR_OF_DAY;
            if (jLongValue == 24) {
                jLongValue = 0;
            }
            m6117x(enumC2307a, enumC2307a2, Long.valueOf(jLongValue));
        }
        Map map2 = this.f7952a;
        EnumC2307a enumC2307a3 = EnumC2307a.CLOCK_HOUR_OF_AMPM;
        if (((HashMap) map2).containsKey(enumC2307a3)) {
            long jLongValue2 = ((Long) ((HashMap) this.f7952a).remove(enumC2307a3)).longValue();
            EnumC2290v enumC2290v2 = this.f7956e;
            if (enumC2290v2 == EnumC2290v.STRICT || (enumC2290v2 == EnumC2290v.SMART && jLongValue2 != 0)) {
                enumC2307a3.m6170d0(jLongValue2);
            }
            m6117x(enumC2307a3, EnumC2307a.HOUR_OF_AMPM, Long.valueOf(jLongValue2 != 12 ? jLongValue2 : 0L));
        }
        Map map3 = this.f7952a;
        EnumC2307a enumC2307a4 = EnumC2307a.AMPM_OF_DAY;
        if (((HashMap) map3).containsKey(enumC2307a4)) {
            Map map4 = this.f7952a;
            EnumC2307a enumC2307a5 = EnumC2307a.HOUR_OF_AMPM;
            if (((HashMap) map4).containsKey(enumC2307a5)) {
                long jLongValue3 = ((Long) ((HashMap) this.f7952a).remove(enumC2307a4)).longValue();
                long jLongValue4 = ((Long) ((HashMap) this.f7952a).remove(enumC2307a5)).longValue();
                if (this.f7956e == EnumC2290v.LENIENT) {
                    m6117x(enumC2307a4, EnumC2307a.HOUR_OF_DAY, Long.valueOf(Math.addExact(Math.multiplyExact(jLongValue3, 12L), jLongValue4)));
                } else {
                    enumC2307a4.m6170d0(jLongValue3);
                    enumC2307a5.m6170d0(jLongValue3);
                    m6117x(enumC2307a4, EnumC2307a.HOUR_OF_DAY, Long.valueOf((jLongValue3 * 12) + jLongValue4));
                }
            }
        }
        Map map5 = this.f7952a;
        EnumC2307a enumC2307a6 = EnumC2307a.NANO_OF_DAY;
        if (((HashMap) map5).containsKey(enumC2307a6)) {
            long jLongValue5 = ((Long) ((HashMap) this.f7952a).remove(enumC2307a6)).longValue();
            if (this.f7956e != EnumC2290v.LENIENT) {
                enumC2307a6.m6170d0(jLongValue5);
            }
            m6117x(enumC2307a6, EnumC2307a.HOUR_OF_DAY, Long.valueOf(jLongValue5 / 3600000000000L));
            m6117x(enumC2307a6, EnumC2307a.MINUTE_OF_HOUR, Long.valueOf((jLongValue5 / 60000000000L) % 60));
            m6117x(enumC2307a6, EnumC2307a.SECOND_OF_MINUTE, Long.valueOf((jLongValue5 / C0104C.NANOS_PER_SECOND) % 60));
            m6117x(enumC2307a6, EnumC2307a.NANO_OF_SECOND, Long.valueOf(jLongValue5 % C0104C.NANOS_PER_SECOND));
        }
        Map map6 = this.f7952a;
        EnumC2307a enumC2307a7 = EnumC2307a.MICRO_OF_DAY;
        if (((HashMap) map6).containsKey(enumC2307a7)) {
            long jLongValue6 = ((Long) ((HashMap) this.f7952a).remove(enumC2307a7)).longValue();
            if (this.f7956e != EnumC2290v.LENIENT) {
                enumC2307a7.m6170d0(jLongValue6);
            }
            m6117x(enumC2307a7, EnumC2307a.SECOND_OF_DAY, Long.valueOf(jLongValue6 / 1000000));
            m6117x(enumC2307a7, EnumC2307a.MICRO_OF_SECOND, Long.valueOf(jLongValue6 % 1000000));
        }
        Map map7 = this.f7952a;
        EnumC2307a enumC2307a8 = EnumC2307a.MILLI_OF_DAY;
        if (((HashMap) map7).containsKey(enumC2307a8)) {
            long jLongValue7 = ((Long) ((HashMap) this.f7952a).remove(enumC2307a8)).longValue();
            if (this.f7956e != EnumC2290v.LENIENT) {
                enumC2307a8.m6170d0(jLongValue7);
            }
            m6117x(enumC2307a8, EnumC2307a.SECOND_OF_DAY, Long.valueOf(jLongValue7 / 1000));
            m6117x(enumC2307a8, EnumC2307a.MILLI_OF_SECOND, Long.valueOf(jLongValue7 % 1000));
        }
        Map map8 = this.f7952a;
        EnumC2307a enumC2307a9 = EnumC2307a.SECOND_OF_DAY;
        if (((HashMap) map8).containsKey(enumC2307a9)) {
            long jLongValue8 = ((Long) ((HashMap) this.f7952a).remove(enumC2307a9)).longValue();
            if (this.f7956e != EnumC2290v.LENIENT) {
                enumC2307a9.m6170d0(jLongValue8);
            }
            m6117x(enumC2307a9, EnumC2307a.HOUR_OF_DAY, Long.valueOf(jLongValue8 / 3600));
            m6117x(enumC2307a9, EnumC2307a.MINUTE_OF_HOUR, Long.valueOf((jLongValue8 / 60) % 60));
            m6117x(enumC2307a9, EnumC2307a.SECOND_OF_MINUTE, Long.valueOf(jLongValue8 % 60));
        }
        Map map9 = this.f7952a;
        EnumC2307a enumC2307a10 = EnumC2307a.MINUTE_OF_DAY;
        if (((HashMap) map9).containsKey(enumC2307a10)) {
            long jLongValue9 = ((Long) ((HashMap) this.f7952a).remove(enumC2307a10)).longValue();
            if (this.f7956e != EnumC2290v.LENIENT) {
                enumC2307a10.m6170d0(jLongValue9);
            }
            m6117x(enumC2307a10, EnumC2307a.HOUR_OF_DAY, Long.valueOf(jLongValue9 / 60));
            m6117x(enumC2307a10, EnumC2307a.MINUTE_OF_HOUR, Long.valueOf(jLongValue9 % 60));
        }
        Map map10 = this.f7952a;
        EnumC2307a enumC2307a11 = EnumC2307a.NANO_OF_SECOND;
        if (((HashMap) map10).containsKey(enumC2307a11)) {
            long jLongValue10 = ((Long) ((HashMap) this.f7952a).get(enumC2307a11)).longValue();
            EnumC2290v enumC2290v3 = this.f7956e;
            EnumC2290v enumC2290v4 = EnumC2290v.LENIENT;
            if (enumC2290v3 != enumC2290v4) {
                enumC2307a11.m6170d0(jLongValue10);
            }
            Map map11 = this.f7952a;
            EnumC2307a enumC2307a12 = EnumC2307a.MICRO_OF_SECOND;
            if (((HashMap) map11).containsKey(enumC2307a12)) {
                long jLongValue11 = ((Long) ((HashMap) this.f7952a).remove(enumC2307a12)).longValue();
                if (this.f7956e != enumC2290v4) {
                    enumC2307a12.m6170d0(jLongValue11);
                }
                jLongValue10 = (jLongValue10 % 1000) + (jLongValue11 * 1000);
                m6117x(enumC2307a12, enumC2307a11, Long.valueOf(jLongValue10));
            }
            Map map12 = this.f7952a;
            EnumC2307a enumC2307a13 = EnumC2307a.MILLI_OF_SECOND;
            if (((HashMap) map12).containsKey(enumC2307a13)) {
                long jLongValue12 = ((Long) ((HashMap) this.f7952a).remove(enumC2307a13)).longValue();
                if (this.f7956e != enumC2290v4) {
                    enumC2307a13.m6170d0(jLongValue12);
                }
                m6117x(enumC2307a13, enumC2307a11, Long.valueOf((jLongValue10 % 1000000) + (jLongValue12 * 1000000)));
            }
        }
        Map map13 = this.f7952a;
        EnumC2307a enumC2307a14 = EnumC2307a.HOUR_OF_DAY;
        if (((HashMap) map13).containsKey(enumC2307a14)) {
            Map map14 = this.f7952a;
            EnumC2307a enumC2307a15 = EnumC2307a.MINUTE_OF_HOUR;
            if (((HashMap) map14).containsKey(enumC2307a15)) {
                Map map15 = this.f7952a;
                EnumC2307a enumC2307a16 = EnumC2307a.SECOND_OF_MINUTE;
                if (((HashMap) map15).containsKey(enumC2307a16) && ((HashMap) this.f7952a).containsKey(enumC2307a11)) {
                    m6113s(((Long) ((HashMap) this.f7952a).remove(enumC2307a14)).longValue(), ((Long) ((HashMap) this.f7952a).remove(enumC2307a15)).longValue(), ((Long) ((HashMap) this.f7952a).remove(enumC2307a16)).longValue(), ((Long) ((HashMap) this.f7952a).remove(enumC2307a11)).longValue());
                }
            }
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(64);
        sb.append(this.f7952a);
        sb.append(',');
        sb.append(this.f7954c);
        if (this.f7953b != null) {
            sb.append(',');
            sb.append(this.f7953b);
        }
        if (this.f7957f != null || this.f7958g != null) {
            sb.append(" resolved to ");
            InterfaceC2232b interfaceC2232b = this.f7957f;
            if (interfaceC2232b != null) {
                sb.append(interfaceC2232b);
                if (this.f7958g != null) {
                    sb.append('T');
                    sb.append(this.f7958g);
                }
            } else {
                sb.append(this.f7958g);
            }
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: v */
    public final void m6115v(C2297k c2297k, C2304r c2304r) {
        C2297k c2297k2 = this.f7958g;
        if (c2297k2 == null) {
            this.f7958g = c2297k;
            this.f7959h = c2304r;
            return;
        }
        if (!c2297k2.equals(c2297k)) {
            C2207k.m5932f("Conflict found: Fields resolved to different times: ", this.f7958g, ServerSentEventKt.SPACE, c2297k);
            return;
        }
        C2304r c2304r2 = this.f7959h;
        c2304r2.getClass();
        C2304r c2304r3 = C2304r.f7992d;
        if (c2304r2 == c2304r3 || c2304r == c2304r3 || this.f7959h.equals(c2304r)) {
            this.f7959h = c2304r;
        } else {
            C2207k.m5932f("Conflict found: Fields resolved to different excess periods: ", this.f7959h, ServerSentEventKt.SPACE, c2304r);
        }
    }

    /* JADX INFO: renamed from: w */
    public final void m6116w(InterfaceC2232b interfaceC2232b) {
        InterfaceC2232b interfaceC2232b2 = this.f7957f;
        if (interfaceC2232b2 != null) {
            if (interfaceC2232b == null || interfaceC2232b2.equals(interfaceC2232b)) {
                return;
            }
            C2207k.m5932f("Conflict found: Fields resolved to two different dates: ", this.f7957f, ServerSentEventKt.SPACE, interfaceC2232b);
            return;
        }
        if (interfaceC2232b != null) {
            if (this.f7954c.equals(interfaceC2232b.mo6024f())) {
                this.f7957f = interfaceC2232b;
                return;
            }
            throw new C2228b("ChronoLocalDate must use the effective parsed chronology: " + this.f7954c);
        }
    }

    /* JADX INFO: renamed from: x */
    public final void m6117x(InterfaceC2323q interfaceC2323q, EnumC2307a enumC2307a, Long l) {
        Long l2 = (Long) ((HashMap) this.f7952a).put(enumC2307a, l);
        if (l2 == null || l2.longValue() == l.longValue()) {
            return;
        }
        throw new C2228b("Conflict found: " + enumC2307a + ServerSentEventKt.SPACE + l2 + " differs from " + enumC2307a + ServerSentEventKt.SPACE + l + " while resolving  " + interfaceC2323q);
    }
}
