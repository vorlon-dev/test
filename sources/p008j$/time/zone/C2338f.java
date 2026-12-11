package p008j$.time.zone;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.TimeZone;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import p008j$.desugar.sun.nio.p009fs.AbstractC2148g;
import p008j$.time.C2294h;
import p008j$.time.C2297k;
import p008j$.time.EnumC2266d;
import p008j$.time.EnumC2299m;
import p008j$.time.Instant;
import p008j$.time.LocalDateTime;
import p008j$.time.ZoneOffset;
import p008j$.time.chrono.C2258s;
import p008j$.time.temporal.C2321o;
import p008j$.time.temporal.EnumC2307a;

/* JADX INFO: renamed from: j$.time.zone.f */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes2.dex */
public final class C2338f implements Serializable {

    /* JADX INFO: renamed from: i */
    public static final long[] f8061i = new long[0];

    /* JADX INFO: renamed from: j */
    public static final C2337e[] f8062j = new C2337e[0];

    /* JADX INFO: renamed from: k */
    public static final LocalDateTime[] f8063k = new LocalDateTime[0];

    /* JADX INFO: renamed from: l */
    public static final C2334b[] f8064l = new C2334b[0];
    private static final long serialVersionUID = 3044319355680032515L;

    /* JADX INFO: renamed from: a */
    public final long[] f8065a;

    /* JADX INFO: renamed from: b */
    public final ZoneOffset[] f8066b;

    /* JADX INFO: renamed from: c */
    public final long[] f8067c;

    /* JADX INFO: renamed from: d */
    public final LocalDateTime[] f8068d;

    /* JADX INFO: renamed from: e */
    public final ZoneOffset[] f8069e;

    /* JADX INFO: renamed from: f */
    public final C2337e[] f8070f;

    /* JADX INFO: renamed from: g */
    public final TimeZone f8071g;

    /* JADX INFO: renamed from: h */
    public final transient ConcurrentMap f8072h = new ConcurrentHashMap();

    public C2338f(long[] jArr, ZoneOffset[] zoneOffsetArr, long[] jArr2, ZoneOffset[] zoneOffsetArr2, C2337e[] c2337eArr) {
        this.f8065a = jArr;
        this.f8066b = zoneOffsetArr;
        this.f8067c = jArr2;
        this.f8069e = zoneOffsetArr2;
        this.f8070f = c2337eArr;
        if (jArr2.length == 0) {
            this.f8068d = f8063k;
        } else {
            ArrayList arrayList = new ArrayList();
            int i = 0;
            while (i < jArr2.length) {
                int i2 = i + 1;
                C2334b c2334b = new C2334b(jArr2[i], zoneOffsetArr2[i], zoneOffsetArr2[i2]);
                boolean zM6201s = c2334b.m6201s();
                LocalDateTime localDateTime = c2334b.f8047b;
                if (zM6201s) {
                    arrayList.add(localDateTime);
                    arrayList.add(c2334b.f8047b.m5962d0(c2334b.f8049d.f7820b - c2334b.f8048c.f7820b));
                } else {
                    arrayList.add(localDateTime.m5962d0(c2334b.f8049d.f7820b - c2334b.f8048c.f7820b));
                    arrayList.add(c2334b.f8047b);
                }
                i = i2;
            }
            this.f8068d = (LocalDateTime[]) arrayList.toArray(new LocalDateTime[arrayList.size()]);
        }
        this.f8071g = null;
    }

    /* JADX INFO: renamed from: a */
    public static Object m6204a(LocalDateTime localDateTime, C2334b c2334b) {
        LocalDateTime localDateTime2 = c2334b.f8047b;
        if (c2334b.m6201s()) {
            if (localDateTime.m5959K(localDateTime2)) {
                return c2334b.f8048c;
            }
            if (!localDateTime.m5959K(c2334b.f8047b.m5962d0(c2334b.f8049d.f7820b - c2334b.f8048c.f7820b))) {
                return c2334b.f8049d;
            }
        } else {
            if (!localDateTime.m5959K(localDateTime2)) {
                return c2334b.f8049d;
            }
            if (localDateTime.m5959K(c2334b.f8047b.m5962d0(c2334b.f8049d.f7820b - c2334b.f8048c.f7820b))) {
                return c2334b.f8048c;
            }
        }
        return c2334b;
    }

    /* JADX INFO: renamed from: c */
    public static int m6205c(long j, ZoneOffset zoneOffset) {
        return C2294h.m6122i0(Math.floorDiv(j + ((long) zoneOffset.f7820b), 86400L)).f7967a;
    }

    /* JADX INFO: renamed from: g */
    public static ZoneOffset m6206g(int i) {
        return ZoneOffset.m5981f0(i / 1000);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    private Object writeReplace() {
        return new C2333a(this.f8071g != null ? (byte) 100 : (byte) 1, this);
    }

    /* JADX INFO: renamed from: b */
    public final C2334b[] m6207b(int i) {
        C2294h c2294hM6118F;
        C2334b[] c2334bArr = f8064l;
        Integer numValueOf = Integer.valueOf(i);
        C2334b[] c2334bArr2 = (C2334b[]) ((ConcurrentHashMap) this.f8072h).get(numValueOf);
        if (c2334bArr2 != null) {
            return c2334bArr2;
        }
        long j = 1;
        int i2 = 0;
        int i3 = 1;
        if (this.f8071g != null) {
            if (i < 1800) {
                return c2334bArr;
            }
            LocalDateTime localDateTime = LocalDateTime.f7808c;
            C2294h c2294hM6121h0 = C2294h.m6121h0(i - 1, 12, 31);
            EnumC2307a.HOUR_OF_DAY.m6170d0(0L);
            long jM6033A = new LocalDateTime(c2294hM6121h0, C2297k.f7976h[0]).m6033A(this.f8066b[0]);
            long j2 = 1000;
            int offset = this.f8071g.getOffset(jM6033A * 1000);
            long j3 = 31968000 + jM6033A;
            while (jM6033A < j3) {
                long j4 = jM6033A + 7776000;
                long j5 = j2;
                if (offset != this.f8071g.getOffset(j4 * j5)) {
                    while (j4 - jM6033A > j) {
                        long jFloorDiv = Math.floorDiv(j4 + jM6033A, 2L);
                        if (this.f8071g.getOffset(jFloorDiv * j5) == offset) {
                            jM6033A = jFloorDiv;
                        } else {
                            j4 = jFloorDiv;
                        }
                        j = 1;
                    }
                    if (this.f8071g.getOffset(jM6033A * j5) == offset) {
                        jM6033A = j4;
                    }
                    ZoneOffset zoneOffsetM6206g = m6206g(offset);
                    int offset2 = this.f8071g.getOffset(jM6033A * j5);
                    ZoneOffset zoneOffsetM6206g2 = m6206g(offset2);
                    if (m6205c(jM6033A, zoneOffsetM6206g2) == i) {
                        c2334bArr = (C2334b[]) Arrays.copyOf(c2334bArr, c2334bArr.length + 1);
                        c2334bArr[c2334bArr.length - 1] = new C2334b(jM6033A, zoneOffsetM6206g, zoneOffsetM6206g2);
                    }
                    offset = offset2;
                } else {
                    jM6033A = j4;
                }
                j2 = j5;
                j = 1;
            }
            if (1916 <= i && i < 2100) {
                ((ConcurrentHashMap) this.f8072h).putIfAbsent(numValueOf, c2334bArr);
            }
            return c2334bArr;
        }
        C2337e[] c2337eArr = this.f8070f;
        C2334b[] c2334bArr3 = new C2334b[c2337eArr.length];
        int i4 = 0;
        while (i4 < c2337eArr.length) {
            C2337e c2337e = c2337eArr[i4];
            byte b = c2337e.f8053b;
            EnumC2299m enumC2299m = c2337e.f8052a;
            if (b < 0) {
                long j6 = i;
                C2258s.f7872c.getClass();
                int iM6158F = enumC2299m.m6158F(C2258s.m6061d0(j6)) + 1 + c2337e.f8053b;
                C2294h c2294h = C2294h.f7965d;
                EnumC2307a.YEAR.m6170d0(j6);
                EnumC2307a.DAY_OF_MONTH.m6170d0(iM6158F);
                c2294hM6118F = C2294h.m6118F(i, enumC2299m.getValue(), iM6158F);
                EnumC2266d enumC2266d = c2337e.f8054c;
                if (enumC2266d != null) {
                    c2294hM6118F = c2294hM6118F.mo5954k(new C2321o(enumC2266d.getValue(), i3));
                }
            } else {
                C2294h c2294h2 = C2294h.f7965d;
                EnumC2307a.YEAR.m6170d0(i);
                EnumC2307a.DAY_OF_MONTH.m6170d0(b);
                c2294hM6118F = C2294h.m6118F(i, enumC2299m.getValue(), b);
                EnumC2266d enumC2266d2 = c2337e.f8054c;
                if (enumC2266d2 != null) {
                    c2294hM6118F = c2294hM6118F.mo5954k(new C2321o(enumC2266d2.getValue(), i2));
                }
            }
            if (c2337e.f8056e) {
                c2294hM6118F = c2294hM6118F.m6132l0(1L);
            }
            LocalDateTime localDateTimeM5956N = LocalDateTime.m5956N(c2294hM6118F, c2337e.f8055d);
            EnumC2336d enumC2336d = c2337e.f8057f;
            ZoneOffset zoneOffset = c2337e.f8058g;
            ZoneOffset zoneOffset2 = c2337e.f8059h;
            int i5 = AbstractC2335c.f8050a[enumC2336d.ordinal()];
            if (i5 == 1) {
                localDateTimeM5956N = localDateTimeM5956N.m5962d0(zoneOffset2.f7820b - ZoneOffset.UTC.f7820b);
            } else if (i5 == 2) {
                localDateTimeM5956N = localDateTimeM5956N.m5962d0(zoneOffset2.f7820b - zoneOffset.f7820b);
            }
            c2334bArr3[i4] = new C2334b(localDateTimeM5956N, c2337e.f8059h, c2337e.f8060i);
            i4++;
            i2 = 0;
        }
        if (i < 2100) {
            ((ConcurrentHashMap) this.f8072h).putIfAbsent(numValueOf, c2334bArr3);
        }
        return c2334bArr3;
    }

    /* JADX INFO: renamed from: d */
    public final ZoneOffset m6208d(Instant instant) {
        TimeZone timeZone = this.f8071g;
        if (timeZone != null) {
            return m6206g(timeZone.getOffset(instant.toEpochMilli()));
        }
        if (this.f8067c.length == 0) {
            return this.f8066b[0];
        }
        long epochSecond = instant.getEpochSecond();
        if (this.f8070f.length > 0) {
            long[] jArr = this.f8067c;
            if (epochSecond > jArr[jArr.length - 1]) {
                ZoneOffset[] zoneOffsetArr = this.f8069e;
                C2334b[] c2334bArrM6207b = m6207b(m6205c(epochSecond, zoneOffsetArr[zoneOffsetArr.length - 1]));
                C2334b c2334b = null;
                for (int i = 0; i < c2334bArrM6207b.length; i++) {
                    c2334b = c2334bArrM6207b[i];
                    if (epochSecond < c2334b.f8046a) {
                        return c2334b.f8048c;
                    }
                }
                return c2334b.f8049d;
            }
        }
        int iBinarySearch = Arrays.binarySearch(this.f8067c, epochSecond);
        if (iBinarySearch < 0) {
            iBinarySearch = (-iBinarySearch) - 2;
        }
        return this.f8069e[iBinarySearch + 1];
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0064  */
    /* JADX WARN: Code duplicated, block: B:29:0x0066  */
    /* JADX INFO: renamed from: e */
    public final Object m6209e(LocalDateTime localDateTime) {
        boolean z;
        Object obj = null;
        int i = 0;
        if (this.f8071g != null) {
            C2334b[] c2334bArrM6207b = m6207b(localDateTime.f7810a.f7967a);
            if (c2334bArrM6207b.length == 0) {
                return m6206g(this.f8071g.getOffset(localDateTime.m6033A(this.f8066b[0]) * 1000));
            }
            int length = c2334bArrM6207b.length;
            while (i < length) {
                C2334b c2334b = c2334bArrM6207b[i];
                Object objM6204a = m6204a(localDateTime, c2334b);
                if ((objM6204a instanceof C2334b) || objM6204a.equals(c2334b.f8048c)) {
                    return objM6204a;
                }
                i++;
                obj = objM6204a;
            }
            return obj;
        }
        if (this.f8067c.length == 0) {
            return this.f8066b[0];
        }
        if (this.f8070f.length > 0) {
            LocalDateTime[] localDateTimeArr = this.f8068d;
            LocalDateTime localDateTime2 = localDateTimeArr[localDateTimeArr.length - 1];
            if (localDateTime2 != null) {
                localDateTime.getClass();
                if (localDateTime.m5969s(localDateTime2) > 0) {
                    z = true;
                } else {
                    z = false;
                }
            } else {
                long jMo6019P = localDateTime.f7810a.mo6019P();
                long jMo6019P2 = localDateTime2.f7810a.mo6019P();
                if (jMo6019P > jMo6019P2 || (jMo6019P == jMo6019P2 && localDateTime.f7811b.m6151j0() > localDateTime2.f7811b.m6151j0())) {
                    z = true;
                } else {
                    z = false;
                }
            }
            if (z) {
                C2334b[] c2334bArrM6207b2 = m6207b(localDateTime.f7810a.f7967a);
                int length2 = c2334bArrM6207b2.length;
                while (i < length2) {
                    C2334b c2334b2 = c2334bArrM6207b2[i];
                    Object objM6204a2 = m6204a(localDateTime, c2334b2);
                    if ((objM6204a2 instanceof C2334b) || objM6204a2.equals(c2334b2.f8048c)) {
                        return objM6204a2;
                    }
                    i++;
                    obj = objM6204a2;
                }
                return obj;
            }
        }
        int iBinarySearch = Arrays.binarySearch(this.f8068d, localDateTime);
        if (iBinarySearch == -1) {
            return this.f8069e[0];
        }
        if (iBinarySearch < 0) {
            iBinarySearch = (-iBinarySearch) - 2;
        } else {
            Object[] objArr = this.f8068d;
            if (iBinarySearch < objArr.length - 1) {
                int i2 = iBinarySearch + 1;
                if (objArr[iBinarySearch].equals(objArr[i2])) {
                    iBinarySearch = i2;
                }
            }
        }
        if ((iBinarySearch & 1) != 0) {
            return this.f8069e[(iBinarySearch / 2) + 1];
        }
        LocalDateTime[] localDateTimeArr2 = this.f8068d;
        LocalDateTime localDateTime3 = localDateTimeArr2[iBinarySearch];
        LocalDateTime localDateTime4 = localDateTimeArr2[iBinarySearch + 1];
        ZoneOffset[] zoneOffsetArr = this.f8069e;
        int i3 = iBinarySearch / 2;
        ZoneOffset zoneOffset = zoneOffsetArr[i3];
        ZoneOffset zoneOffset2 = zoneOffsetArr[i3 + 1];
        return zoneOffset2.f7820b > zoneOffset.f7820b ? new C2334b(localDateTime3, zoneOffset, zoneOffset2) : new C2334b(localDateTime4, zoneOffset, zoneOffset2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2338f) {
            C2338f c2338f = (C2338f) obj;
            if (Objects.equals(this.f8071g, c2338f.f8071g) && Arrays.equals(this.f8065a, c2338f.f8065a) && Arrays.equals(this.f8066b, c2338f.f8066b) && Arrays.equals(this.f8067c, c2338f.f8067c) && Arrays.equals(this.f8069e, c2338f.f8069e) && Arrays.equals(this.f8070f, c2338f.f8070f)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public final List m6210f(LocalDateTime localDateTime) {
        Object objM6209e = m6209e(localDateTime);
        if (!(objM6209e instanceof C2334b)) {
            return Collections.singletonList((ZoneOffset) objM6209e);
        }
        C2334b c2334b = (C2334b) objM6209e;
        return c2334b.m6201s() ? Collections.EMPTY_LIST : AbstractC2148g.m5842m(new Object[]{c2334b.f8048c, c2334b.f8049d});
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f8070f) ^ ((((Objects.hashCode(this.f8071g) ^ Arrays.hashCode(this.f8065a)) ^ Arrays.hashCode(this.f8066b)) ^ Arrays.hashCode(this.f8067c)) ^ Arrays.hashCode(this.f8069e));
    }

    public final String toString() {
        TimeZone timeZone = this.f8071g;
        if (timeZone != null) {
            return "ZoneRules[timeZone=" + timeZone.getID() + "]";
        }
        ZoneOffset[] zoneOffsetArr = this.f8066b;
        return "ZoneRules[currentStandardOffset=" + zoneOffsetArr[zoneOffsetArr.length - 1] + "]";
    }

    public C2338f(ZoneOffset zoneOffset) {
        ZoneOffset[] zoneOffsetArr = {zoneOffset};
        this.f8066b = zoneOffsetArr;
        long[] jArr = f8061i;
        this.f8065a = jArr;
        this.f8067c = jArr;
        this.f8068d = f8063k;
        this.f8069e = zoneOffsetArr;
        this.f8070f = f8062j;
        this.f8071g = null;
    }

    public C2338f(TimeZone timeZone) {
        ZoneOffset[] zoneOffsetArr = {m6206g(timeZone.getRawOffset())};
        this.f8066b = zoneOffsetArr;
        long[] jArr = f8061i;
        this.f8065a = jArr;
        this.f8067c = jArr;
        this.f8068d = f8063k;
        this.f8069e = zoneOffsetArr;
        this.f8070f = f8062j;
        this.f8071g = timeZone;
    }
}
