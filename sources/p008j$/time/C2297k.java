package p008j$.time;

import androidx.media3.common.C0104C;
import androidx.media3.common.PlaybackException;
import androidx.media3.exoplayer.rtsp.SessionDescription;
import io.ktor.sse.ServerSentEventKt;
import java.io.DataInput;
import java.io.DataOutput;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Objects;
import p008j$.nio.file.C2207k;
import p008j$.time.temporal.AbstractC2324r;
import p008j$.time.temporal.C2325s;
import p008j$.time.temporal.ChronoUnit;
import p008j$.time.temporal.EnumC2307a;
import p008j$.time.temporal.InterfaceC2318l;
import p008j$.time.temporal.InterfaceC2319m;
import p008j$.time.temporal.InterfaceC2320n;
import p008j$.time.temporal.InterfaceC2323q;
import p008j$.time.temporal.TemporalUnit;

/* JADX INFO: renamed from: j$.time.k */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes2.dex */
public final class C2297k implements InterfaceC2318l, InterfaceC2320n, Comparable, Serializable {

    /* JADX INFO: renamed from: e */
    public static final C2297k f7973e;

    /* JADX INFO: renamed from: f */
    public static final C2297k f7974f;

    /* JADX INFO: renamed from: g */
    public static final C2297k f7975g;

    /* JADX INFO: renamed from: h */
    public static final C2297k[] f7976h = new C2297k[24];
    private static final long serialVersionUID = 6414437269572265201L;

    /* JADX INFO: renamed from: a */
    public final byte f7977a;

    /* JADX INFO: renamed from: b */
    public final byte f7978b;

    /* JADX INFO: renamed from: c */
    public final byte f7979c;

    /* JADX INFO: renamed from: d */
    public final int f7980d;

    static {
        int i = 0;
        while (true) {
            C2297k[] c2297kArr = f7976h;
            if (i >= c2297kArr.length) {
                C2297k c2297k = c2297kArr[0];
                f7975g = c2297k;
                C2297k c2297k2 = c2297kArr[12];
                f7973e = c2297k;
                f7974f = new C2297k(23, 59, 59, 999999999);
                return;
            }
            c2297kArr[i] = new C2297k(i, 0, 0, 0);
            i++;
        }
    }

    public C2297k(int i, int i2, int i3, int i4) {
        this.f7977a = (byte) i;
        this.f7978b = (byte) i2;
        this.f7979c = (byte) i3;
        this.f7980d = i4;
    }

    /* JADX INFO: renamed from: F */
    public static C2297k m6140F(int i, int i2, int i3, int i4) {
        return ((i2 | i3) | i4) == 0 ? f7976h[i] : new C2297k(i, i2, i3, i4);
    }

    /* JADX INFO: renamed from: K */
    public static C2297k m6141K(InterfaceC2319m interfaceC2319m) {
        Objects.requireNonNull(interfaceC2319m, "temporal");
        C2297k c2297k = (C2297k) interfaceC2319m.mo5947b(AbstractC2324r.f8026g);
        if (c2297k != null) {
            return c2297k;
        }
        C2207k.m5932f("Unable to obtain LocalTime from TemporalAccessor: ", interfaceC2319m, " of type ", interfaceC2319m.getClass().getName());
        return null;
    }

    /* JADX INFO: renamed from: V */
    public static C2297k m6142V(int i, int i2, int i3, int i4) {
        EnumC2307a.HOUR_OF_DAY.m6170d0(i);
        EnumC2307a.MINUTE_OF_HOUR.m6170d0(i2);
        EnumC2307a.SECOND_OF_MINUTE.m6170d0(i3);
        EnumC2307a.NANO_OF_SECOND.m6170d0(i4);
        return m6140F(i, i2, i3, i4);
    }

    /* JADX INFO: renamed from: b0 */
    public static C2297k m6143b0(long j) {
        EnumC2307a.NANO_OF_DAY.m6170d0(j);
        int i = (int) (j / 3600000000000L);
        long j2 = j - (((long) i) * 3600000000000L);
        int i2 = (int) (j2 / 60000000000L);
        long j3 = j2 - (((long) i2) * 60000000000L);
        int i3 = (int) (j3 / C0104C.NANOS_PER_SECOND);
        return m6140F(i, i2, i3, (int) (j3 - (((long) i3) * C0104C.NANOS_PER_SECOND)));
    }

    /* JADX INFO: renamed from: i0 */
    public static C2297k m6144i0(DataInput dataInput) throws IOException {
        int i;
        int i2;
        int i3 = dataInput.readByte();
        int i4 = 0;
        if (i3 < 0) {
            i3 = ~i3;
            i2 = 0;
            i = 0;
        } else {
            byte b = dataInput.readByte();
            if (b < 0) {
                int i5 = ~b;
                i = 0;
                i4 = i5;
                i2 = 0;
            } else {
                byte b2 = dataInput.readByte();
                if (b2 < 0) {
                    i2 = ~b2;
                    i = 0;
                    i4 = b;
                } else {
                    i = dataInput.readInt();
                    i4 = b;
                    i2 = b2;
                }
            }
        }
        return m6142V(i3, i4, i2, i);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    private Object writeReplace() {
        return new C2305s((byte) 4, this);
    }

    /* JADX INFO: renamed from: N */
    public final int m6145N(InterfaceC2323q interfaceC2323q) {
        switch (AbstractC2296j.f7971a[((EnumC2307a) interfaceC2323q).ordinal()]) {
            case 1:
                return this.f7980d;
            case 2:
                throw new C2325s("Invalid field 'NanoOfDay' for get() method, use getLong() instead");
            case 3:
                return this.f7980d / 1000;
            case 4:
                throw new C2325s("Invalid field 'MicroOfDay' for get() method, use getLong() instead");
            case 5:
                return this.f7980d / PlaybackException.CUSTOM_ERROR_CODE_BASE;
            case 6:
                return (int) (m6151j0() / 1000000);
            case 7:
                return this.f7979c;
            case 8:
                return m6152k0();
            case 9:
                return this.f7978b;
            case 10:
                return (this.f7977a * 60) + this.f7978b;
            case 11:
                return this.f7977a % 12;
            case 12:
                int i = this.f7977a % 12;
                if (i % 12 == 0) {
                    return 12;
                }
                return i;
            case 13:
                return this.f7977a;
            case 14:
                byte b = this.f7977a;
                if (b == 0) {
                    return 24;
                }
                return b;
            case 15:
                return this.f7977a / 12;
            default:
                throw new C2325s(AbstractC2229c.m5997a("Unsupported field: ", interfaceC2323q));
        }
    }

    @Override // p008j$.time.temporal.InterfaceC2318l
    /* JADX INFO: renamed from: a */
    public final InterfaceC2318l mo5946a(long j, TemporalUnit temporalUnit) {
        long j2;
        if (j == Long.MIN_VALUE) {
            this = mo5949d(Long.MAX_VALUE, temporalUnit);
            j2 = 1;
        } else {
            j2 = -j;
        }
        return this.mo5949d(j2, temporalUnit);
    }

    @Override // p008j$.time.temporal.InterfaceC2319m
    /* JADX INFO: renamed from: b */
    public final Object mo5947b(C2331y c2331y) {
        if (c2331y == AbstractC2324r.f8021b || c2331y == AbstractC2324r.f8020a || c2331y == AbstractC2324r.f8024e || c2331y == AbstractC2324r.f8023d) {
            return null;
        }
        if (c2331y == AbstractC2324r.f8026g) {
            return this;
        }
        if (c2331y == AbstractC2324r.f8025f) {
            return null;
        }
        return c2331y == AbstractC2324r.f8022c ? ChronoUnit.NANOS : c2331y.m6196k(this);
    }

    @Override // p008j$.time.temporal.InterfaceC2318l
    /* JADX INFO: renamed from: d0, reason: merged with bridge method [inline-methods] */
    public final C2297k mo5949d(long j, TemporalUnit temporalUnit) {
        if (!(temporalUnit instanceof ChronoUnit)) {
            return (C2297k) temporalUnit.mo6165s(this, j);
        }
        switch (AbstractC2296j.f7972b[((ChronoUnit) temporalUnit).ordinal()]) {
            case 1:
                return m6149g0(j);
            case 2:
                return m6149g0((j % 86400000000L) * 1000);
            case 3:
                return m6149g0((j % 86400000) * 1000000);
            case 4:
                return m6150h0(j);
            case 5:
                return m6148f0(j);
            case 6:
                return m6147e0(j);
            case 7:
                return m6147e0((j % 2) * 12);
            default:
                C2207k.m5930d("Unsupported unit: ", temporalUnit);
                return null;
        }
    }

    @Override // p008j$.time.temporal.InterfaceC2320n
    /* JADX INFO: renamed from: e */
    public final InterfaceC2318l mo5950e(InterfaceC2318l interfaceC2318l) {
        return interfaceC2318l.mo5948c(m6151j0(), EnumC2307a.NANO_OF_DAY);
    }

    /* JADX INFO: renamed from: e0 */
    public final C2297k m6147e0(long j) {
        return j == 0 ? this : m6140F(((((int) (j % 24)) + this.f7977a) + 24) % 24, this.f7978b, this.f7979c, this.f7980d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2297k) {
            C2297k c2297k = (C2297k) obj;
            if (this.f7977a == c2297k.f7977a && this.f7978b == c2297k.f7978b && this.f7979c == c2297k.f7979c && this.f7980d == c2297k.f7980d) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: f0 */
    public final C2297k m6148f0(long j) {
        if (j != 0) {
            int i = (this.f7977a * 60) + this.f7978b;
            int i2 = ((((int) (j % 1440)) + i) + 1440) % 1440;
            if (i != i2) {
                return m6140F(i2 / 60, i2 % 60, this.f7979c, this.f7980d);
            }
        }
        return this;
    }

    @Override // p008j$.time.temporal.InterfaceC2319m
    /* JADX INFO: renamed from: g */
    public final int mo5951g(InterfaceC2323q interfaceC2323q) {
        return interfaceC2323q instanceof EnumC2307a ? m6145N(interfaceC2323q) : super.mo5951g(interfaceC2323q);
    }

    /* JADX INFO: renamed from: g0 */
    public final C2297k m6149g0(long j) {
        if (j != 0) {
            long jM6151j0 = m6151j0();
            long j2 = (((j % 86400000000000L) + jM6151j0) + 86400000000000L) % 86400000000000L;
            if (jM6151j0 != j2) {
                return m6140F((int) (j2 / 3600000000000L), (int) ((j2 / 60000000000L) % 60), (int) ((j2 / C0104C.NANOS_PER_SECOND) % 60), (int) (j2 % C0104C.NANOS_PER_SECOND));
            }
        }
        return this;
    }

    @Override // p008j$.time.temporal.InterfaceC2319m
    /* JADX INFO: renamed from: h */
    public final boolean mo5952h(InterfaceC2323q interfaceC2323q) {
        if (interfaceC2323q instanceof EnumC2307a) {
            return ((EnumC2307a) interfaceC2323q).m6171e0();
        }
        return interfaceC2323q != null && interfaceC2323q.mo6172s(this);
    }

    /* JADX INFO: renamed from: h0 */
    public final C2297k m6150h0(long j) {
        if (j != 0) {
            int i = (this.f7978b * 60) + (this.f7977a * 3600) + this.f7979c;
            int i2 = ((((int) (j % 86400)) + i) + 86400) % 86400;
            if (i != i2) {
                return m6140F(i2 / 3600, (i2 / 60) % 60, i2 % 60, this.f7980d);
            }
        }
        return this;
    }

    public final int hashCode() {
        long jM6151j0 = m6151j0();
        return (int) (jM6151j0 ^ (jM6151j0 >>> 32));
    }

    @Override // p008j$.time.temporal.InterfaceC2319m
    /* JADX INFO: renamed from: i */
    public final long mo5953i(InterfaceC2323q interfaceC2323q) {
        if (!(interfaceC2323q instanceof EnumC2307a)) {
            return interfaceC2323q.mo6168V(this);
        }
        if (interfaceC2323q == EnumC2307a.NANO_OF_DAY) {
            return m6151j0();
        }
        return interfaceC2323q == EnumC2307a.MICRO_OF_DAY ? m6151j0() / 1000 : m6145N(interfaceC2323q);
    }

    /* JADX INFO: renamed from: j0 */
    public final long m6151j0() {
        return (((long) this.f7979c) * C0104C.NANOS_PER_SECOND) + (((long) this.f7978b) * 60000000000L) + (((long) this.f7977a) * 3600000000000L) + ((long) this.f7980d);
    }

    @Override // p008j$.time.temporal.InterfaceC2318l
    /* JADX INFO: renamed from: k */
    public final InterfaceC2318l mo5994m(C2294h c2294h) {
        return (C2297k) c2294h.mo5950e(this);
    }

    /* JADX INFO: renamed from: k0 */
    public final int m6152k0() {
        return (this.f7978b * 60) + (this.f7977a * 3600) + this.f7979c;
    }

    @Override // p008j$.time.temporal.InterfaceC2318l
    /* JADX INFO: renamed from: l0, reason: merged with bridge method [inline-methods] */
    public final C2297k mo5948c(long j, InterfaceC2323q interfaceC2323q) {
        if (!(interfaceC2323q instanceof EnumC2307a)) {
            return (C2297k) interfaceC2323q.mo6169b0(this, j);
        }
        EnumC2307a enumC2307a = (EnumC2307a) interfaceC2323q;
        enumC2307a.m6170d0(j);
        switch (AbstractC2296j.f7971a[enumC2307a.ordinal()]) {
            case 1:
                return m6154m0((int) j);
            case 2:
                return m6143b0(j);
            case 3:
                return m6154m0(((int) j) * 1000);
            case 4:
                return m6143b0(j * 1000);
            case 5:
                return m6154m0(((int) j) * PlaybackException.CUSTOM_ERROR_CODE_BASE);
            case 6:
                return m6143b0(j * 1000000);
            case 7:
                int i = (int) j;
                if (this.f7979c != i) {
                    EnumC2307a.SECOND_OF_MINUTE.m6170d0(i);
                    return m6140F(this.f7977a, this.f7978b, i, this.f7980d);
                }
                return this;
            case 8:
                return m6150h0(j - ((long) m6152k0()));
            case 9:
                int i2 = (int) j;
                if (this.f7978b != i2) {
                    EnumC2307a.MINUTE_OF_HOUR.m6170d0(i2);
                    return m6140F(this.f7977a, i2, this.f7979c, this.f7980d);
                }
                return this;
            case 10:
                return m6148f0(j - ((long) ((this.f7977a * 60) + this.f7978b)));
            case 11:
                return m6147e0(j - ((long) (this.f7977a % 12)));
            case 12:
                if (j == 12) {
                    j = 0;
                }
                return m6147e0(j - ((long) (this.f7977a % 12)));
            case 13:
                int i3 = (int) j;
                if (this.f7977a != i3) {
                    EnumC2307a.HOUR_OF_DAY.m6170d0(i3);
                    return m6140F(i3, this.f7978b, this.f7979c, this.f7980d);
                }
                return this;
            case 14:
                if (j == 24) {
                    j = 0;
                }
                int i4 = (int) j;
                if (this.f7977a != i4) {
                    EnumC2307a.HOUR_OF_DAY.m6170d0(i4);
                    return m6140F(i4, this.f7978b, this.f7979c, this.f7980d);
                }
                return this;
            case 15:
                return m6147e0((j - ((long) (this.f7977a / 12))) * 12);
            default:
                throw new C2325s(AbstractC2229c.m5997a("Unsupported field: ", interfaceC2323q));
        }
    }

    /* JADX INFO: renamed from: m0 */
    public final C2297k m6154m0(int i) {
        if (this.f7980d == i) {
            return this;
        }
        EnumC2307a.NANO_OF_SECOND.m6170d0(i);
        return m6140F(this.f7977a, this.f7978b, this.f7979c, i);
    }

    /* JADX INFO: renamed from: n0 */
    public final void m6155n0(DataOutput dataOutput) throws IOException {
        if (this.f7980d != 0) {
            dataOutput.writeByte(this.f7977a);
            dataOutput.writeByte(this.f7978b);
            dataOutput.writeByte(this.f7979c);
            dataOutput.writeInt(this.f7980d);
            return;
        }
        if (this.f7979c != 0) {
            dataOutput.writeByte(this.f7977a);
            dataOutput.writeByte(this.f7978b);
            dataOutput.writeByte(~this.f7979c);
            return;
        }
        byte b = this.f7978b;
        byte b2 = this.f7977a;
        if (b == 0) {
            dataOutput.writeByte(~b2);
        } else {
            dataOutput.writeByte(b2);
            dataOutput.writeByte(~this.f7978b);
        }
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public final int compareTo(C2297k c2297k) {
        int iCompare = Integer.compare(this.f7977a, c2297k.f7977a);
        return (iCompare == 0 && (iCompare = Integer.compare(this.f7978b, c2297k.f7978b)) == 0 && (iCompare = Integer.compare(this.f7979c, c2297k.f7979c)) == 0) ? Integer.compare(this.f7980d, c2297k.f7980d) : iCompare;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(18);
        byte b = this.f7977a;
        byte b2 = this.f7978b;
        byte b3 = this.f7979c;
        int i = this.f7980d;
        sb.append(b < 10 ? SessionDescription.SUPPORTED_SDP_VERSION : "");
        sb.append((int) b);
        String str = ServerSentEventKt.COLON;
        sb.append(b2 < 10 ? ":0" : ServerSentEventKt.COLON);
        sb.append((int) b2);
        if (b3 > 0 || i > 0) {
            if (b3 < 10) {
                str = ":0";
            }
            sb.append(str);
            sb.append((int) b3);
            if (i > 0) {
                sb.append('.');
                if (i % PlaybackException.CUSTOM_ERROR_CODE_BASE == 0) {
                    sb.append(Integer.toString((i / PlaybackException.CUSTOM_ERROR_CODE_BASE) + 1000).substring(1));
                } else if (i % 1000 == 0) {
                    sb.append(Integer.toString((i / 1000) + PlaybackException.CUSTOM_ERROR_CODE_BASE).substring(1));
                } else {
                    sb.append(Integer.toString(i + 1000000000).substring(1));
                }
            }
        }
        return sb.toString();
    }
}
