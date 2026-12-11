package p008j$.time.chrono;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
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

/* JADX INFO: renamed from: j$.time.chrono.a0 */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes2.dex */
public final class C2231a0 extends AbstractC2230a implements Serializable {

    /* JADX INFO: renamed from: c */
    public static final C2231a0 f7828c = new C2231a0();
    private static final long serialVersionUID = 1039765215346859963L;

    private C2231a0() {
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    @Override // p008j$.time.chrono.InterfaceC2251l
    /* JADX INFO: renamed from: D */
    public final C2326t mo6008D(EnumC2307a enumC2307a) {
        int i = AbstractC2265z.f7887a[enumC2307a.ordinal()];
        if (i == 1) {
            C2326t c2326t = EnumC2307a.PROLEPTIC_MONTH.f8004b;
            return C2326t.m6178f(c2326t.f8027a - 22932, c2326t.f8030d - 22932);
        }
        if (i == 2) {
            C2326t c2326t2 = EnumC2307a.YEAR.f8004b;
            return C2326t.m6179g(c2326t2.f8030d - 1911, (-c2326t2.f8027a) + 1912);
        }
        if (i != 3) {
            return enumC2307a.f8004b;
        }
        C2326t c2326t3 = EnumC2307a.YEAR.f8004b;
        return C2326t.m6178f(c2326t3.f8027a - 1911, c2326t3.f8030d - 1911);
    }

    @Override // p008j$.time.chrono.InterfaceC2251l
    /* JADX INFO: renamed from: E */
    public final List mo6009E() {
        return AbstractC2148g.m5842m(EnumC2237d0.values());
    }

    @Override // p008j$.time.chrono.InterfaceC2251l
    /* JADX INFO: renamed from: G */
    public final InterfaceC2252m mo6010G(int i) {
        if (i == 0) {
            return EnumC2237d0.BEFORE_ROC;
        }
        if (i == 1) {
            return EnumC2237d0.ROC;
        }
        C2207k.m5928b("Invalid era: ", i);
        return null;
    }

    @Override // p008j$.time.chrono.InterfaceC2251l
    /* JADX INFO: renamed from: H */
    public final int mo6011H(InterfaceC2252m interfaceC2252m, int i) {
        if (interfaceC2252m instanceof EnumC2237d0) {
            return interfaceC2252m == EnumC2237d0.ROC ? i : 1 - i;
        }
        throw new ClassCastException("Era must be MinguoEra");
    }

    @Override // p008j$.time.chrono.InterfaceC2251l
    /* JADX INFO: renamed from: L */
    public final InterfaceC2232b mo6012L(InterfaceC2319m interfaceC2319m) {
        return interfaceC2319m instanceof C2235c0 ? (C2235c0) interfaceC2319m : new C2235c0(C2294h.m6119K(interfaceC2319m));
    }

    @Override // p008j$.time.chrono.InterfaceC2251l
    /* JADX INFO: renamed from: R */
    public final InterfaceC2232b mo6013R() {
        return new C2235c0(C2294h.m6119K(C2294h.m6120g0(new C2227a(ZoneId.systemDefault()))));
    }

    @Override // p008j$.time.chrono.InterfaceC2251l
    /* JADX INFO: renamed from: W */
    public final InterfaceC2232b mo6014W(int i, int i2, int i3) {
        return new C2235c0(C2294h.m6121h0(i + 1911, i2, i3));
    }

    @Override // p008j$.time.chrono.AbstractC2230a, p008j$.time.chrono.InterfaceC2251l
    /* JADX INFO: renamed from: Y */
    public final InterfaceC2232b mo6006Y(Map map, EnumC2290v enumC2290v) {
        return (C2235c0) super.mo6006Y(map, enumC2290v);
    }

    @Override // p008j$.time.chrono.InterfaceC2251l
    /* JADX INFO: renamed from: Z */
    public final ChronoZonedDateTime mo6015Z(Instant instant, ZoneId zoneId) {
        return C2250k.m6045K(this, instant, zoneId);
    }

    @Override // p008j$.time.chrono.InterfaceC2251l
    public final String getId() {
        return "Minguo";
    }

    @Override // p008j$.time.chrono.InterfaceC2251l
    /* JADX INFO: renamed from: p */
    public final InterfaceC2232b mo6016p(long j) {
        return new C2235c0(C2294h.m6122i0(j));
    }

    @Override // p008j$.time.chrono.InterfaceC2251l
    /* JADX INFO: renamed from: w */
    public final String mo6017w() {
        return "roc";
    }

    public Object writeReplace() {
        return new C2239e0((byte) 1, this);
    }

    @Override // p008j$.time.chrono.InterfaceC2251l
    /* JADX INFO: renamed from: y */
    public final InterfaceC2232b mo6018y(int i, int i2) {
        return new C2235c0(C2294h.m6123j0(i + 1911, i2));
    }
}
