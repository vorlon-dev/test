package p008j$.time.chrono;

import io.ktor.util.date.GMTDateParser;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import p008j$.desugar.sun.nio.p009fs.AbstractC2148g;
import p008j$.nio.file.C2207k;
import p008j$.time.temporal.AbstractC2324r;
import p008j$.time.temporal.C2326t;
import p008j$.time.temporal.ChronoUnit;
import p008j$.time.temporal.EnumC2307a;
import p008j$.time.temporal.InterfaceC2318l;
import p008j$.time.temporal.InterfaceC2322p;

/* JADX INFO: renamed from: j$.time.chrono.h */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes2.dex */
public final class C2244h implements InterfaceC2322p, Serializable {

    /* JADX INFO: renamed from: e */
    public static final /* synthetic */ int f7840e = 0;
    private static final long serialVersionUID = 57387258289L;

    /* JADX INFO: renamed from: a */
    public final InterfaceC2251l f7841a;

    /* JADX INFO: renamed from: b */
    public final int f7842b;

    /* JADX INFO: renamed from: c */
    public final int f7843c;

    /* JADX INFO: renamed from: d */
    public final int f7844d;

    static {
        AbstractC2148g.m5842m(new Object[]{ChronoUnit.YEARS, ChronoUnit.MONTHS, ChronoUnit.DAYS});
    }

    public C2244h(InterfaceC2251l interfaceC2251l, int i, int i2, int i3) {
        this.f7841a = interfaceC2251l;
        this.f7842b = i;
        this.f7843c = i2;
        this.f7844d = i3;
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2244h) {
            C2244h c2244h = (C2244h) obj;
            if (this.f7842b == c2244h.f7842b && this.f7843c == c2244h.f7843c && this.f7844d == c2244h.f7844d && this.f7841a.equals(c2244h.f7841a)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f7841a.hashCode() ^ (Integer.rotateLeft(this.f7844d, 16) + (Integer.rotateLeft(this.f7843c, 8) + this.f7842b));
    }

    @Override // p008j$.time.temporal.InterfaceC2322p
    /* JADX INFO: renamed from: s */
    public final InterfaceC2318l mo6040s(InterfaceC2318l interfaceC2318l) {
        InterfaceC2251l interfaceC2251l = (InterfaceC2251l) interfaceC2318l.mo5947b(AbstractC2324r.f8021b);
        if (interfaceC2251l != null && !this.f7841a.equals(interfaceC2251l)) {
            C2207k.m5932f("Chronology mismatch, expected: ", this.f7841a.getId(), ", actual: ", interfaceC2251l.getId());
            return null;
        }
        if (this.f7843c == 0) {
            int i = this.f7842b;
            if (i != 0) {
                interfaceC2318l = interfaceC2318l.mo5949d(i, ChronoUnit.YEARS);
            }
        } else {
            C2326t c2326tMo6008D = this.f7841a.mo6008D(EnumC2307a.MONTH_OF_YEAR);
            long j = (c2326tMo6008D.f8027a == c2326tMo6008D.f8028b && c2326tMo6008D.f8029c == c2326tMo6008D.f8030d && c2326tMo6008D.m6183d()) ? (c2326tMo6008D.f8030d - c2326tMo6008D.f8027a) + 1 : -1L;
            int i2 = this.f7842b;
            if (j > 0) {
                interfaceC2318l = interfaceC2318l.mo5949d((((long) i2) * j) + ((long) this.f7843c), ChronoUnit.MONTHS);
            } else {
                if (i2 != 0) {
                    interfaceC2318l = interfaceC2318l.mo5949d(i2, ChronoUnit.YEARS);
                }
                interfaceC2318l = interfaceC2318l.mo5949d(this.f7843c, ChronoUnit.MONTHS);
            }
        }
        int i3 = this.f7844d;
        return i3 != 0 ? interfaceC2318l.mo5949d(i3, ChronoUnit.DAYS) : interfaceC2318l;
    }

    public final String toString() {
        if (this.f7842b == 0 && this.f7843c == 0 && this.f7844d == 0) {
            return this.f7841a.toString() + " P0D";
        }
        StringBuilder sb = new StringBuilder();
        sb.append(this.f7841a.toString());
        sb.append(" P");
        int i = this.f7842b;
        if (i != 0) {
            sb.append(i);
            sb.append(GMTDateParser.YEAR);
        }
        int i2 = this.f7843c;
        if (i2 != 0) {
            sb.append(i2);
            sb.append(GMTDateParser.MONTH);
        }
        int i3 = this.f7844d;
        if (i3 != 0) {
            sb.append(i3);
            sb.append('D');
        }
        return sb.toString();
    }

    public Object writeReplace() {
        return new C2239e0((byte) 9, this);
    }
}
