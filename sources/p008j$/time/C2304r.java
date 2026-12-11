package p008j$.time;

import io.ktor.util.date.GMTDateParser;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.regex.Pattern;
import p008j$.desugar.sun.nio.p009fs.AbstractC2148g;
import p008j$.time.chrono.C2258s;
import p008j$.time.chrono.InterfaceC2251l;
import p008j$.time.temporal.AbstractC2324r;
import p008j$.time.temporal.ChronoUnit;
import p008j$.time.temporal.InterfaceC2318l;
import p008j$.time.temporal.InterfaceC2322p;

/* JADX INFO: renamed from: j$.time.r */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes2.dex */
public final class C2304r implements InterfaceC2322p, Serializable {

    /* JADX INFO: renamed from: d */
    public static final C2304r f7992d = new C2304r(0, 0, 0);
    private static final long serialVersionUID = -3587258372562876L;

    /* JADX INFO: renamed from: a */
    public final int f7993a;

    /* JADX INFO: renamed from: b */
    public final int f7994b;

    /* JADX INFO: renamed from: c */
    public final int f7995c;

    static {
        Pattern.compile("([-+]?)P(?:([-+]?[0-9]+)Y)?(?:([-+]?[0-9]+)M)?(?:([-+]?[0-9]+)W)?(?:([-+]?[0-9]+)D)?", 2);
        AbstractC2148g.m5842m(new Object[]{ChronoUnit.YEARS, ChronoUnit.MONTHS, ChronoUnit.DAYS});
    }

    public C2304r(int i, int i2, int i3) {
        this.f7993a = i;
        this.f7994b = i2;
        this.f7995c = i3;
    }

    /* JADX INFO: renamed from: a */
    public static C2304r m6163a(int i, int i2, int i3) {
        return ((i | i2) | i3) == 0 ? f7992d : new C2304r(i, i2, i3);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    private Object writeReplace() {
        return new C2305s((byte) 14, this);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2304r) {
            C2304r c2304r = (C2304r) obj;
            if (this.f7993a == c2304r.f7993a && this.f7994b == c2304r.f7994b && this.f7995c == c2304r.f7995c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Integer.rotateLeft(this.f7995c, 16) + Integer.rotateLeft(this.f7994b, 8) + this.f7993a;
    }

    @Override // p008j$.time.temporal.InterfaceC2322p
    /* JADX INFO: renamed from: s */
    public final InterfaceC2318l mo6040s(InterfaceC2318l interfaceC2318l) {
        InterfaceC2251l interfaceC2251l = (InterfaceC2251l) interfaceC2318l.mo5947b(AbstractC2324r.f8021b);
        if (interfaceC2251l != null && !C2258s.f7872c.equals(interfaceC2251l)) {
            throw new C2228b("Chronology mismatch, expected: ISO, actual: " + interfaceC2251l.getId());
        }
        int i = this.f7994b;
        int i2 = this.f7993a;
        if (i != 0) {
            long j = (((long) i2) * 12) + ((long) i);
            if (j != 0) {
                interfaceC2318l = interfaceC2318l.mo5949d(j, ChronoUnit.MONTHS);
            }
        } else if (i2 != 0) {
            interfaceC2318l = interfaceC2318l.mo5949d(i2, ChronoUnit.YEARS);
        }
        int i3 = this.f7995c;
        return i3 != 0 ? interfaceC2318l.mo5949d(i3, ChronoUnit.DAYS) : interfaceC2318l;
    }

    public final String toString() {
        if (this == f7992d) {
            return "P0D";
        }
        StringBuilder sb = new StringBuilder("P");
        int i = this.f7993a;
        if (i != 0) {
            sb.append(i);
            sb.append(GMTDateParser.YEAR);
        }
        int i2 = this.f7994b;
        if (i2 != 0) {
            sb.append(i2);
            sb.append(GMTDateParser.MONTH);
        }
        int i3 = this.f7995c;
        if (i3 != 0) {
            sb.append(i3);
            sb.append('D');
        }
        return sb.toString();
    }
}
