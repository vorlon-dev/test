package p008j$.time;

import androidx.media3.common.C0104C;
import io.ktor.util.date.GMTDateParser;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.math.BigInteger;
import p008j$.time.temporal.ChronoUnit;
import p008j$.time.temporal.InterfaceC2318l;
import p008j$.time.temporal.InterfaceC2322p;

/* JADX INFO: renamed from: j$.time.e */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes2.dex */
public final class C2267e implements InterfaceC2322p, Comparable, Serializable {

    /* JADX INFO: renamed from: c */
    public static final C2267e f7890c = new C2267e(0, 0);
    private static final long serialVersionUID = 3078945930695997490L;

    /* JADX INFO: renamed from: a */
    public final long f7891a;

    /* JADX INFO: renamed from: b */
    public final int f7892b;

    static {
        BigInteger.valueOf(C0104C.NANOS_PER_SECOND);
    }

    public C2267e(long j, int i) {
        this.f7891a = j;
        this.f7892b = i;
    }

    /* JADX INFO: renamed from: F */
    public static C2267e m6070F(long j, int i) {
        return (((long) i) | j) == 0 ? f7890c : new C2267e(j, i);
    }

    /* JADX INFO: renamed from: K */
    public static C2267e m6071K(long j) {
        long j2 = j / C0104C.NANOS_PER_SECOND;
        int i = (int) (j % C0104C.NANOS_PER_SECOND);
        if (i < 0) {
            i = (int) (((long) i) + C0104C.NANOS_PER_SECOND);
            j2--;
        }
        return m6070F(j2, i);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    private Object writeReplace() {
        return new C2305s((byte) 1, this);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        C2267e c2267e = (C2267e) obj;
        int iCompare = Long.compare(this.f7891a, c2267e.f7891a);
        return iCompare != 0 ? iCompare : this.f7892b - c2267e.f7892b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2267e) {
            C2267e c2267e = (C2267e) obj;
            if (this.f7891a == c2267e.f7891a && this.f7892b == c2267e.f7892b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        long j = this.f7891a;
        return (this.f7892b * 51) + ((int) (j ^ (j >>> 32)));
    }

    @Override // p008j$.time.temporal.InterfaceC2322p
    /* JADX INFO: renamed from: s */
    public final InterfaceC2318l mo6040s(InterfaceC2318l interfaceC2318l) {
        long j = this.f7891a;
        if (j != 0) {
            interfaceC2318l = interfaceC2318l.mo5949d(j, ChronoUnit.SECONDS);
        }
        int i = this.f7892b;
        return i != 0 ? interfaceC2318l.mo5949d(i, ChronoUnit.NANOS) : interfaceC2318l;
    }

    public final String toString() {
        if (this == f7890c) {
            return "PT0S";
        }
        long j = this.f7891a;
        if (j < 0 && this.f7892b > 0) {
            j++;
        }
        long j2 = j / 3600;
        int i = (int) ((j % 3600) / 60);
        int i2 = (int) (j % 60);
        StringBuilder sb = new StringBuilder(24);
        sb.append("PT");
        if (j2 != 0) {
            sb.append(j2);
            sb.append('H');
        }
        if (i != 0) {
            sb.append(i);
            sb.append(GMTDateParser.MONTH);
        }
        if (i2 == 0 && this.f7892b == 0 && sb.length() > 2) {
            return sb.toString();
        }
        if (this.f7891a >= 0 || this.f7892b <= 0 || i2 != 0) {
            sb.append(i2);
        } else {
            sb.append("-0");
        }
        if (this.f7892b > 0) {
            int length = sb.length();
            long j3 = this.f7891a;
            int i3 = this.f7892b;
            if (j3 < 0) {
                sb.append(2000000000 - ((long) i3));
            } else {
                sb.append(((long) i3) + C0104C.NANOS_PER_SECOND);
            }
            while (sb.charAt(sb.length() - 1) == '0') {
                sb.setLength(sb.length() - 1);
            }
            sb.setCharAt(length, '.');
        }
        sb.append('S');
        return sb.toString();
    }
}
