package p008j$.time;

import androidx.media3.exoplayer.rtsp.SessionDescription;
import com.google.firebase.firestore.local.SQLitePersistence;
import io.ktor.sse.ServerSentEventKt;
import java.io.DataInput;
import java.io.DataOutput;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import p008j$.nio.file.C2207k;
import p008j$.time.temporal.AbstractC2324r;
import p008j$.time.temporal.C2325s;
import p008j$.time.temporal.EnumC2307a;
import p008j$.time.temporal.InterfaceC2318l;
import p008j$.time.temporal.InterfaceC2319m;
import p008j$.time.temporal.InterfaceC2320n;
import p008j$.time.temporal.InterfaceC2323q;
import p008j$.time.zone.C2338f;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes2.dex */
public final class ZoneOffset extends ZoneId implements InterfaceC2319m, InterfaceC2320n, Comparable<ZoneOffset>, Serializable {
    private static final long serialVersionUID = 2357656521762053153L;

    /* JADX INFO: renamed from: b */
    public final int f7820b;

    /* JADX INFO: renamed from: c */
    public final transient String f7821c;

    /* JADX INFO: renamed from: d */
    public static final ConcurrentMap f7816d = new ConcurrentHashMap(16, 0.75f, 4);

    /* JADX INFO: renamed from: e */
    public static final ConcurrentMap f7817e = new ConcurrentHashMap(16, 0.75f, 4);
    public static final ZoneOffset UTC = m5981f0(0);

    /* JADX INFO: renamed from: f */
    public static final ZoneOffset f7818f = m5981f0(-64800);

    /* JADX INFO: renamed from: g */
    public static final ZoneOffset f7819g = m5981f0(64800);

    public ZoneOffset(int i) {
        String string;
        this.f7820b = i;
        if (i == 0) {
            string = "Z";
        } else {
            int iAbs = Math.abs(i);
            StringBuilder sb = new StringBuilder();
            int i2 = iAbs / 3600;
            int i3 = (iAbs / 60) % 60;
            sb.append(i < 0 ? "-" : "+");
            sb.append(i2 < 10 ? SessionDescription.SUPPORTED_SDP_VERSION : "");
            sb.append(i2);
            String str = ServerSentEventKt.COLON;
            sb.append(i3 < 10 ? ":0" : ServerSentEventKt.COLON);
            sb.append(i3);
            int i4 = iAbs % 60;
            if (i4 != 0) {
                sb.append(i4 < 10 ? ":0" : str);
                sb.append(i4);
            }
            string = sb.toString();
        }
        this.f7821c = string;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x009f  */
    /* JADX WARN: Code duplicated, block: B:35:0x00a7  */
    /* JADX INFO: renamed from: d0 */
    public static ZoneOffset m5979d0(String str) {
        int iM5982g0;
        int iM5982g1;
        int iM5982g2;
        char cCharAt;
        Objects.requireNonNull(str, "offsetId");
        ZoneOffset zoneOffset = (ZoneOffset) ((ConcurrentHashMap) f7817e).get(str);
        if (zoneOffset != null) {
            return zoneOffset;
        }
        int length = str.length();
        if (length != 2) {
            if (length != 3) {
                if (length == 5) {
                    iM5982g0 = m5982g0(str, 1, false);
                    iM5982g1 = m5982g0(str, 3, false);
                } else if (length == 6) {
                    iM5982g0 = m5982g0(str, 1, false);
                    iM5982g1 = m5982g0(str, 4, true);
                } else if (length == 7) {
                    iM5982g0 = m5982g0(str, 1, false);
                    iM5982g1 = m5982g0(str, 3, false);
                    iM5982g2 = m5982g0(str, 5, false);
                } else {
                    if (length != 9) {
                        C2207k.m5933g("Invalid ID for ZoneOffset, invalid format: ".concat(str));
                        return null;
                    }
                    iM5982g0 = m5982g0(str, 1, false);
                    iM5982g1 = m5982g0(str, 4, true);
                    iM5982g2 = m5982g0(str, 7, true);
                }
                iM5982g2 = 0;
            }
            cCharAt = str.charAt(0);
            if (cCharAt != '+' || cCharAt == '-') {
                return cCharAt == '-' ? m5980e0(-iM5982g0, -iM5982g1, -iM5982g2) : m5980e0(iM5982g0, iM5982g1, iM5982g2);
            }
            C2207k.m5933g("Invalid ID for ZoneOffset, plus/minus not found when expected: ".concat(str));
            return null;
        }
        str = str.charAt(0) + SessionDescription.SUPPORTED_SDP_VERSION + str.charAt(1);
        iM5982g0 = m5982g0(str, 1, false);
        iM5982g1 = 0;
        iM5982g2 = 0;
        cCharAt = str.charAt(0);
        if (cCharAt != '+') {
        }
        if (cCharAt == '-') {
        }
    }

    /* JADX INFO: renamed from: e0 */
    public static ZoneOffset m5980e0(int i, int i2, int i3) {
        if (i < -18 || i > 18) {
            C2207k.m5929c("Zone offset hours not in valid range: value ", i, " is not in the range -18 to 18");
            return null;
        }
        if (i > 0) {
            if (i2 < 0 || i3 < 0) {
                C2207k.m5933g("Zone offset minutes and seconds must be positive because hours is positive");
                return null;
            }
        } else if (i < 0) {
            if (i2 > 0 || i3 > 0) {
                C2207k.m5933g("Zone offset minutes and seconds must be negative because hours is negative");
                return null;
            }
        } else if ((i2 > 0 && i3 < 0) || (i2 < 0 && i3 > 0)) {
            C2207k.m5933g("Zone offset minutes and seconds must have the same sign");
            return null;
        }
        if (i2 < -59 || i2 > 59) {
            C2207k.m5929c("Zone offset minutes not in valid range: value ", i2, " is not in the range -59 to 59");
            return null;
        }
        if (i3 < -59 || i3 > 59) {
            C2207k.m5929c("Zone offset seconds not in valid range: value ", i3, " is not in the range -59 to 59");
            return null;
        }
        if (Math.abs(i) != 18 || (i2 | i3) == 0) {
            return m5981f0((i2 * 60) + (i * 3600) + i3);
        }
        C2207k.m5933g("Zone offset not in valid range: -18:00 to +18:00");
        return null;
    }

    /* JADX INFO: renamed from: f0 */
    public static ZoneOffset m5981f0(int i) {
        if (i < -64800 || i > 64800) {
            C2207k.m5933g("Zone offset not in valid range: -18:00 to +18:00");
            return null;
        }
        if (i % SQLitePersistence.MAX_ARGS != 0) {
            return new ZoneOffset(i);
        }
        Integer numValueOf = Integer.valueOf(i);
        ConcurrentMap concurrentMap = f7816d;
        ZoneOffset zoneOffset = (ZoneOffset) concurrentMap.get(numValueOf);
        if (zoneOffset != null) {
            return zoneOffset;
        }
        concurrentMap.putIfAbsent(numValueOf, new ZoneOffset(i));
        ZoneOffset zoneOffset2 = (ZoneOffset) concurrentMap.get(numValueOf);
        f7817e.putIfAbsent(zoneOffset2.f7821c, zoneOffset2);
        return zoneOffset2;
    }

    /* JADX INFO: renamed from: g0 */
    public static int m5982g0(CharSequence charSequence, int i, boolean z) {
        if (z) {
            String str = (String) charSequence;
            if (str.charAt(i - 1) != ':') {
                C2207k.m5934h("Invalid ID for ZoneOffset, colon not found when expected: ", str);
                return 0;
            }
        }
        String str2 = (String) charSequence;
        char cCharAt = str2.charAt(i);
        char cCharAt2 = str2.charAt(i + 1);
        if (cCharAt < '0' || cCharAt > '9' || cCharAt2 < '0' || cCharAt2 > '9') {
            C2207k.m5934h("Invalid ID for ZoneOffset, non numeric characters found: ", str2);
            return 0;
        }
        return (cCharAt2 - '0') + ((cCharAt - '0') * 10);
    }

    /* JADX INFO: renamed from: h0 */
    public static ZoneOffset m5983h0(DataInput dataInput) throws IOException {
        byte b = dataInput.readByte();
        return b == 127 ? m5981f0(dataInput.readInt()) : m5981f0(b * 900);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    private Object writeReplace() {
        return new C2305s((byte) 8, this);
    }

    @Override // p008j$.time.ZoneId
    /* JADX INFO: renamed from: F */
    public final C2338f mo5977F() {
        return new C2338f(this);
    }

    @Override // p008j$.time.temporal.InterfaceC2319m
    /* JADX INFO: renamed from: b */
    public final Object mo5947b(C2331y c2331y) {
        return (c2331y == AbstractC2324r.f8023d || c2331y == AbstractC2324r.f8024e) ? this : super.mo5947b(c2331y);
    }

    @Override // p008j$.time.ZoneId
    /* JADX INFO: renamed from: b0 */
    public final void mo5978b0(DataOutput dataOutput) throws IOException {
        dataOutput.writeByte(8);
        m5984i0(dataOutput);
    }

    @Override // java.lang.Comparable
    public final int compareTo(ZoneOffset zoneOffset) {
        return zoneOffset.f7820b - this.f7820b;
    }

    @Override // p008j$.time.temporal.InterfaceC2320n
    /* JADX INFO: renamed from: e */
    public final InterfaceC2318l mo5950e(InterfaceC2318l interfaceC2318l) {
        return interfaceC2318l.mo5948c(this.f7820b, EnumC2307a.OFFSET_SECONDS);
    }

    @Override // p008j$.time.ZoneId
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ZoneOffset) && this.f7820b == ((ZoneOffset) obj).f7820b;
    }

    @Override // p008j$.time.temporal.InterfaceC2319m
    /* JADX INFO: renamed from: g */
    public final int mo5951g(InterfaceC2323q interfaceC2323q) {
        if (interfaceC2323q == EnumC2307a.OFFSET_SECONDS) {
            return this.f7820b;
        }
        if (interfaceC2323q == null) {
            return super.mo5967l(interfaceC2323q).m6180a(mo5953i(interfaceC2323q), interfaceC2323q);
        }
        throw new C2325s(AbstractC2229c.m5997a("Unsupported field: ", interfaceC2323q));
    }

    @Override // p008j$.time.ZoneId
    public final String getId() {
        return this.f7821c;
    }

    @Override // p008j$.time.temporal.InterfaceC2319m
    /* JADX INFO: renamed from: h */
    public final boolean mo5952h(InterfaceC2323q interfaceC2323q) {
        if (interfaceC2323q instanceof EnumC2307a) {
            return interfaceC2323q == EnumC2307a.OFFSET_SECONDS;
        }
        return interfaceC2323q != null && interfaceC2323q.mo6172s(this);
    }

    @Override // p008j$.time.ZoneId
    public final int hashCode() {
        return this.f7820b;
    }

    @Override // p008j$.time.temporal.InterfaceC2319m
    /* JADX INFO: renamed from: i */
    public final long mo5953i(InterfaceC2323q interfaceC2323q) {
        if (interfaceC2323q == EnumC2307a.OFFSET_SECONDS) {
            return this.f7820b;
        }
        if (interfaceC2323q instanceof EnumC2307a) {
            throw new C2325s(AbstractC2229c.m5997a("Unsupported field: ", interfaceC2323q));
        }
        return interfaceC2323q.mo6168V(this);
    }

    /* JADX INFO: renamed from: i0 */
    public final void m5984i0(DataOutput dataOutput) throws IOException {
        int i = this.f7820b;
        int i2 = i % SQLitePersistence.MAX_ARGS == 0 ? i / SQLitePersistence.MAX_ARGS : 127;
        dataOutput.writeByte(i2);
        if (i2 == 127) {
            dataOutput.writeInt(i);
        }
    }

    @Override // p008j$.time.ZoneId
    public final String toString() {
        return this.f7821c;
    }
}
