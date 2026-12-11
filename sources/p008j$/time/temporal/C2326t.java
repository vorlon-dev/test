package p008j$.time.temporal;

import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import p008j$.nio.file.C2207k;

/* JADX INFO: renamed from: j$.time.temporal.t */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes2.dex */
public final class C2326t implements Serializable {
    private static final long serialVersionUID = -7317881728594519368L;

    /* JADX INFO: renamed from: a */
    public final long f8027a;

    /* JADX INFO: renamed from: b */
    public final long f8028b;

    /* JADX INFO: renamed from: c */
    public final long f8029c;

    /* JADX INFO: renamed from: d */
    public final long f8030d;

    public C2326t(long j, long j2, long j3, long j4) {
        this.f8027a = j;
        this.f8028b = j2;
        this.f8029c = j3;
        this.f8030d = j4;
    }

    /* JADX INFO: renamed from: f */
    public static C2326t m6178f(long j, long j2) {
        if (j <= j2) {
            return new C2326t(j, j, j2, j2);
        }
        C2207k.m5927a("Minimum value must be less than maximum value");
        return null;
    }

    /* JADX INFO: renamed from: g */
    public static C2326t m6179g(long j, long j2) {
        if (j > j2) {
            C2207k.m5927a("Smallest maximum value must be less than largest maximum value");
            return null;
        }
        if (1 <= j2) {
            return new C2326t(1L, 1L, j, j2);
        }
        C2207k.m5927a("Minimum value must be less than maximum value");
        return null;
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        long j = this.f8027a;
        long j2 = this.f8028b;
        if (j > j2) {
            throw new InvalidObjectException("Smallest minimum value must be less than largest minimum value");
        }
        long j3 = this.f8029c;
        long j4 = this.f8030d;
        if (j3 > j4) {
            throw new InvalidObjectException("Smallest maximum value must be less than largest maximum value");
        }
        if (j2 > j4) {
            throw new InvalidObjectException("Minimum value must be less than maximum value");
        }
    }

    /* JADX INFO: renamed from: a */
    public final int m6180a(long j, InterfaceC2323q interfaceC2323q) {
        if (m6183d() && m6184e(j)) {
            return (int) j;
        }
        C2207k.m5933g(m6182c(j, interfaceC2323q));
        return 0;
    }

    /* JADX INFO: renamed from: b */
    public final void m6181b(long j, InterfaceC2323q interfaceC2323q) {
        if (m6184e(j)) {
            return;
        }
        C2207k.m5933g(m6182c(j, interfaceC2323q));
    }

    /* JADX INFO: renamed from: c */
    public final String m6182c(long j, InterfaceC2323q interfaceC2323q) {
        if (interfaceC2323q == null) {
            return "Invalid value (valid values " + this + "): " + j;
        }
        return "Invalid value for " + interfaceC2323q + " (valid values " + this + "): " + j;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m6183d() {
        return this.f8027a >= -2147483648L && this.f8030d <= 2147483647L;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m6184e(long j) {
        return j >= this.f8027a && j <= this.f8030d;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C2326t) {
            C2326t c2326t = (C2326t) obj;
            if (this.f8027a == c2326t.f8027a && this.f8028b == c2326t.f8028b && this.f8029c == c2326t.f8029c && this.f8030d == c2326t.f8030d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        long j = this.f8027a;
        long j2 = this.f8028b;
        long j3 = j + (j2 << 16) + (j2 >> 48);
        long j4 = this.f8029c;
        long j5 = j3 + (j4 << 32) + (j4 >> 32);
        long j6 = this.f8030d;
        long j7 = j5 + (j6 << 48) + (j6 >> 16);
        return (int) (j7 ^ (j7 >>> 32));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f8027a);
        if (this.f8027a != this.f8028b) {
            sb.append('/');
            sb.append(this.f8028b);
        }
        sb.append(" - ");
        sb.append(this.f8029c);
        if (this.f8029c != this.f8030d) {
            sb.append('/');
            sb.append(this.f8030d);
        }
        return sb.toString();
    }
}
