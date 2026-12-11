package p008j$.time.chrono;

import io.ktor.sse.ServerSentEventKt;
import java.io.Serializable;
import p008j$.nio.file.C2207k;
import p008j$.time.AbstractC2229c;
import p008j$.time.temporal.C2325s;
import p008j$.time.temporal.ChronoUnit;
import p008j$.time.temporal.EnumC2307a;
import p008j$.time.temporal.InterfaceC2318l;
import p008j$.time.temporal.InterfaceC2320n;
import p008j$.time.temporal.InterfaceC2322p;
import p008j$.time.temporal.InterfaceC2323q;
import p008j$.time.temporal.TemporalUnit;

/* JADX INFO: renamed from: j$.time.chrono.d */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC2236d implements InterfaceC2232b, InterfaceC2318l, InterfaceC2320n, Serializable {
    private static final long serialVersionUID = 6282433883239719096L;

    /* JADX INFO: renamed from: s */
    public static InterfaceC2232b m6032s(InterfaceC2251l interfaceC2251l, InterfaceC2318l interfaceC2318l) {
        InterfaceC2232b interfaceC2232b = (InterfaceC2232b) interfaceC2318l;
        if (interfaceC2251l.equals(interfaceC2232b.mo6024f())) {
            return interfaceC2232b;
        }
        C2207k.m5935i("Chronology mismatch, expected: ", interfaceC2251l.getId(), interfaceC2232b.mo6024f().getId());
        return null;
    }

    /* JADX INFO: renamed from: F */
    public abstract InterfaceC2232b mo6026F(long j);

    /* JADX INFO: renamed from: K */
    public abstract InterfaceC2232b mo6027K(long j);

    /* JADX INFO: renamed from: N */
    public abstract InterfaceC2232b mo6028N(long j);

    @Override // p008j$.time.chrono.InterfaceC2232b
    /* JADX INFO: renamed from: X */
    public InterfaceC2232b mo6022X(InterfaceC2322p interfaceC2322p) {
        return m6032s(mo6024f(), interfaceC2322p.mo6040s(this));
    }

    @Override // p008j$.time.chrono.InterfaceC2232b, p008j$.time.temporal.InterfaceC2318l
    /* JADX INFO: renamed from: a */
    public /* bridge */ /* synthetic */ InterfaceC2318l mo5946a(long j, TemporalUnit temporalUnit) {
        return mo5946a(j, temporalUnit);
    }

    @Override // p008j$.time.temporal.InterfaceC2318l
    /* JADX INFO: renamed from: c */
    public InterfaceC2232b mo5948c(long j, InterfaceC2323q interfaceC2323q) {
        if (interfaceC2323q instanceof EnumC2307a) {
            throw new C2325s(AbstractC2229c.m5997a("Unsupported field: ", interfaceC2323q));
        }
        return m6032s(mo6024f(), interfaceC2323q.mo6169b0(this, j));
    }

    @Override // p008j$.time.temporal.InterfaceC2318l
    /* JADX INFO: renamed from: d */
    public InterfaceC2232b mo5949d(long j, TemporalUnit temporalUnit) {
        boolean z = temporalUnit instanceof ChronoUnit;
        if (!z) {
            if (!z) {
                return m6032s(mo6024f(), temporalUnit.mo6165s(this, j));
            }
            C2207k.m5930d("Unsupported unit: ", temporalUnit);
            return null;
        }
        switch (AbstractC2234c.f7830a[((ChronoUnit) temporalUnit).ordinal()]) {
            case 1:
                return mo6026F(j);
            case 2:
                return mo6026F(Math.multiplyExact(j, 7L));
            case 3:
                return mo6027K(j);
            case 4:
                return mo6028N(j);
            case 5:
                return mo6028N(Math.multiplyExact(j, 10L));
            case 6:
                return mo6028N(Math.multiplyExact(j, 100L));
            case 7:
                return mo6028N(Math.multiplyExact(j, 1000L));
            case 8:
                EnumC2307a enumC2307a = EnumC2307a.ERA;
                return mo5948c(Math.addExact(mo5953i(enumC2307a), j), (InterfaceC2323q) enumC2307a);
            default:
                C2207k.m5930d("Unsupported unit: ", temporalUnit);
                return null;
        }
    }

    @Override // p008j$.time.chrono.InterfaceC2232b
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof InterfaceC2232b) && compareTo((InterfaceC2232b) obj) == 0;
    }

    @Override // p008j$.time.chrono.InterfaceC2232b
    public int hashCode() {
        long jMo6019P = mo6019P();
        return mo6024f().hashCode() ^ ((int) (jMo6019P ^ (jMo6019P >>> 32)));
    }

    @Override // p008j$.time.temporal.InterfaceC2318l
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public InterfaceC2232b mo5994m(InterfaceC2320n interfaceC2320n) {
        return m6032s(mo6024f(), interfaceC2320n.mo5950e(this));
    }

    @Override // p008j$.time.chrono.InterfaceC2232b
    public final String toString() {
        long jMo5953i = mo5953i(EnumC2307a.YEAR_OF_ERA);
        long jMo5953i2 = mo5953i(EnumC2307a.MONTH_OF_YEAR);
        long jMo5953i3 = mo5953i(EnumC2307a.DAY_OF_MONTH);
        StringBuilder sb = new StringBuilder(30);
        sb.append(mo6024f().toString());
        sb.append(ServerSentEventKt.SPACE);
        sb.append(mo6021S());
        sb.append(ServerSentEventKt.SPACE);
        sb.append(jMo5953i);
        sb.append(jMo5953i2 < 10 ? "-0" : "-");
        sb.append(jMo5953i2);
        sb.append(jMo5953i3 < 10 ? "-0" : "-");
        sb.append(jMo5953i3);
        return sb.toString();
    }
}
