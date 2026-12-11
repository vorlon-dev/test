package p008j$.time.chrono;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p008j$.desugar.sun.nio.p009fs.AbstractC2148g;
import p008j$.nio.file.C2207k;
import p008j$.time.C2227a;
import p008j$.time.C2294h;
import p008j$.time.Instant;
import p008j$.time.ZoneId;
import p008j$.time.format.EnumC2290v;
import p008j$.time.temporal.C2326t;
import p008j$.time.temporal.EnumC2307a;
import p008j$.time.temporal.InterfaceC2319m;

/* JADX INFO: renamed from: j$.time.chrono.g0 */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes2.dex */
public final class C2243g0 extends AbstractC2230a implements Serializable {

    /* JADX INFO: renamed from: c */
    public static final C2243g0 f7839c = new C2243g0();
    private static final long serialVersionUID = 2775954514031616474L;

    static {
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        HashMap map3 = new HashMap();
        map.put("en", new String[]{"BB", "BE"});
        map.put("th", new String[]{"BB", "BE"});
        map2.put("en", new String[]{"B.B.", "B.E."});
        map2.put("th", new String[]{"พ.ศ.", "ปีก่อนคริสต์กาลที่"});
        map3.put("en", new String[]{"Before Buddhist", "Budhhist Era"});
        map3.put("th", new String[]{"พุทธศักราช", "ปีก่อนคริสต์กาลที่"});
    }

    private C2243g0() {
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    @Override // p008j$.time.chrono.InterfaceC2251l
    /* JADX INFO: renamed from: D */
    public final C2326t mo6008D(EnumC2307a enumC2307a) {
        int i = AbstractC2241f0.f7836a[enumC2307a.ordinal()];
        if (i == 1) {
            C2326t c2326t = EnumC2307a.PROLEPTIC_MONTH.f8004b;
            return C2326t.m6178f(c2326t.f8027a + 6516, c2326t.f8030d + 6516);
        }
        if (i == 2) {
            C2326t c2326t2 = EnumC2307a.YEAR.f8004b;
            return C2326t.m6179g((-(c2326t2.f8027a + 543)) + 1, c2326t2.f8030d + 543);
        }
        if (i != 3) {
            return enumC2307a.f8004b;
        }
        C2326t c2326t3 = EnumC2307a.YEAR.f8004b;
        return C2326t.m6178f(c2326t3.f8027a + 543, c2326t3.f8030d + 543);
    }

    @Override // p008j$.time.chrono.InterfaceC2251l
    /* JADX INFO: renamed from: E */
    public final List mo6009E() {
        return AbstractC2148g.m5842m(EnumC2249j0.values());
    }

    @Override // p008j$.time.chrono.InterfaceC2251l
    /* JADX INFO: renamed from: G */
    public final InterfaceC2252m mo6010G(int i) {
        if (i == 0) {
            return EnumC2249j0.BEFORE_BE;
        }
        if (i == 1) {
            return EnumC2249j0.f7849BE;
        }
        C2207k.m5928b("Invalid era: ", i);
        return null;
    }

    @Override // p008j$.time.chrono.InterfaceC2251l
    /* JADX INFO: renamed from: H */
    public final int mo6011H(InterfaceC2252m interfaceC2252m, int i) {
        if (interfaceC2252m instanceof EnumC2249j0) {
            return interfaceC2252m == EnumC2249j0.f7849BE ? i : 1 - i;
        }
        throw new ClassCastException("Era must be BuddhistEra");
    }

    @Override // p008j$.time.chrono.InterfaceC2251l
    /* JADX INFO: renamed from: L */
    public final InterfaceC2232b mo6012L(InterfaceC2319m interfaceC2319m) {
        return interfaceC2319m instanceof C2247i0 ? (C2247i0) interfaceC2319m : new C2247i0(C2294h.m6119K(interfaceC2319m));
    }

    @Override // p008j$.time.chrono.InterfaceC2251l
    /* JADX INFO: renamed from: R */
    public final InterfaceC2232b mo6013R() {
        return new C2247i0(C2294h.m6119K(C2294h.m6120g0(new C2227a(ZoneId.systemDefault()))));
    }

    @Override // p008j$.time.chrono.InterfaceC2251l
    /* JADX INFO: renamed from: W */
    public final InterfaceC2232b mo6014W(int i, int i2, int i3) {
        return new C2247i0(C2294h.m6121h0(i - 543, i2, i3));
    }

    @Override // p008j$.time.chrono.AbstractC2230a, p008j$.time.chrono.InterfaceC2251l
    /* JADX INFO: renamed from: Y */
    public final InterfaceC2232b mo6006Y(Map map, EnumC2290v enumC2290v) {
        return (C2247i0) super.mo6006Y(map, enumC2290v);
    }

    @Override // p008j$.time.chrono.InterfaceC2251l
    /* JADX INFO: renamed from: Z */
    public final ChronoZonedDateTime mo6015Z(Instant instant, ZoneId zoneId) {
        return C2250k.m6045K(this, instant, zoneId);
    }

    @Override // p008j$.time.chrono.InterfaceC2251l
    public final String getId() {
        return "ThaiBuddhist";
    }

    @Override // p008j$.time.chrono.InterfaceC2251l
    /* JADX INFO: renamed from: p */
    public final InterfaceC2232b mo6016p(long j) {
        return new C2247i0(C2294h.m6122i0(j));
    }

    @Override // p008j$.time.chrono.InterfaceC2251l
    /* JADX INFO: renamed from: w */
    public final String mo6017w() {
        return "buddhist";
    }

    public Object writeReplace() {
        return new C2239e0((byte) 1, this);
    }

    @Override // p008j$.time.chrono.InterfaceC2251l
    /* JADX INFO: renamed from: y */
    public final InterfaceC2232b mo6018y(int i, int i2) {
        return new C2247i0(C2294h.m6123j0(i - 543, i2));
    }
}
