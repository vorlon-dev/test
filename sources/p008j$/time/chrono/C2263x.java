package p008j$.time.chrono;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import p008j$.nio.file.C2207k;
import p008j$.time.AbstractC2229c;
import p008j$.time.C2294h;
import p008j$.time.C2297k;
import p008j$.time.C2331y;
import p008j$.time.temporal.C2325s;
import p008j$.time.temporal.C2326t;
import p008j$.time.temporal.ChronoUnit;
import p008j$.time.temporal.EnumC2307a;
import p008j$.time.temporal.InterfaceC2318l;
import p008j$.time.temporal.InterfaceC2320n;
import p008j$.time.temporal.InterfaceC2322p;
import p008j$.time.temporal.InterfaceC2323q;
import p008j$.time.temporal.TemporalUnit;

/* JADX INFO: renamed from: j$.time.chrono.x */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes2.dex */
public final class C2263x extends AbstractC2236d {

    /* JADX INFO: renamed from: d */
    public static final C2294h f7878d = C2294h.m6121h0(1873, 1, 1);
    private static final long serialVersionUID = -305327627230580483L;

    /* JADX INFO: renamed from: a */
    public final transient C2294h f7879a;

    /* JADX INFO: renamed from: b */
    public final transient C2264y f7880b;

    /* JADX INFO: renamed from: c */
    public final transient int f7881c;

    public C2263x(C2294h c2294h) {
        if (c2294h.m6128d0(f7878d)) {
            C2207k.m5933g("JapaneseDate before Meiji 6 is not supported");
            throw null;
        }
        C2264y c2264yM6066p = C2264y.m6066p(c2294h);
        this.f7880b = c2264yM6066p;
        this.f7881c = (c2294h.f7967a - c2264yM6066p.f7885b.f7967a) + 1;
        this.f7879a = c2294h;
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    private Object writeReplace() {
        return new C2239e0((byte) 4, this);
    }

    @Override // p008j$.time.chrono.AbstractC2236d
    /* JADX INFO: renamed from: F */
    public final InterfaceC2232b mo6026F(long j) {
        return m6064d0(this.f7879a.m6132l0(j));
    }

    @Override // p008j$.time.chrono.AbstractC2236d
    /* JADX INFO: renamed from: K */
    public final InterfaceC2232b mo6027K(long j) {
        return m6064d0(this.f7879a.m6133m0(j));
    }

    @Override // p008j$.time.chrono.AbstractC2236d
    /* JADX INFO: renamed from: N */
    public final InterfaceC2232b mo6028N(long j) {
        return m6064d0(this.f7879a.m6135o0(j));
    }

    @Override // p008j$.time.chrono.InterfaceC2232b
    /* JADX INFO: renamed from: P */
    public final long mo6019P() {
        return this.f7879a.mo6019P();
    }

    @Override // p008j$.time.chrono.InterfaceC2232b
    /* JADX INFO: renamed from: Q */
    public final InterfaceC2238e mo6020Q(C2297k c2297k) {
        return new C2242g(this, c2297k);
    }

    @Override // p008j$.time.chrono.InterfaceC2232b
    /* JADX INFO: renamed from: S */
    public final InterfaceC2252m mo6021S() {
        return this.f7880b;
    }

    /* JADX INFO: renamed from: V */
    public final C2263x m6062V(long j, ChronoUnit chronoUnit) {
        return (C2263x) super.mo5949d(j, (TemporalUnit) chronoUnit);
    }

    @Override // p008j$.time.chrono.AbstractC2236d, p008j$.time.chrono.InterfaceC2232b
    /* JADX INFO: renamed from: X */
    public final InterfaceC2232b mo6022X(InterfaceC2322p interfaceC2322p) {
        return (C2263x) super.mo6022X(interfaceC2322p);
    }

    @Override // p008j$.time.chrono.AbstractC2236d, p008j$.time.chrono.InterfaceC2232b, p008j$.time.temporal.InterfaceC2318l
    /* JADX INFO: renamed from: a */
    public final InterfaceC2232b mo5946a(long j, TemporalUnit temporalUnit) {
        return (C2263x) super.mo5946a(j, temporalUnit);
    }

    @Override // p008j$.time.chrono.AbstractC2236d, p008j$.time.temporal.InterfaceC2318l
    /* JADX INFO: renamed from: b0, reason: merged with bridge method [inline-methods] */
    public final C2263x mo5948c(long j, InterfaceC2323q interfaceC2323q) {
        if (!(interfaceC2323q instanceof EnumC2307a)) {
            return (C2263x) super.mo5948c(j, interfaceC2323q);
        }
        EnumC2307a enumC2307a = (EnumC2307a) interfaceC2323q;
        if (mo5953i(enumC2307a) == j) {
            return this;
        }
        int[] iArr = AbstractC2262w.f7877a;
        int i = iArr[enumC2307a.ordinal()];
        if (i == 3 || i == 8 || i == 9) {
            C2261v c2261v = C2261v.f7876c;
            int iM6180a = c2261v.mo6008D(enumC2307a).m6180a(j, enumC2307a);
            int i2 = iArr[enumC2307a.ordinal()];
            if (i2 == 3) {
                return m6064d0(this.f7879a.m6139s0(c2261v.mo6011H(this.f7880b, iM6180a)));
            }
            if (i2 == 8) {
                return m6064d0(this.f7879a.m6139s0(c2261v.mo6011H(C2264y.m6067r(iM6180a), this.f7881c)));
            }
            if (i2 == 9) {
                return m6064d0(this.f7879a.m6139s0(iM6180a));
            }
        }
        return m6064d0(this.f7879a.mo5948c(j, interfaceC2323q));
    }

    @Override // p008j$.time.chrono.AbstractC2236d, p008j$.time.chrono.InterfaceC2232b, p008j$.time.temporal.InterfaceC2318l
    /* JADX INFO: renamed from: d */
    public final InterfaceC2232b mo5949d(long j, TemporalUnit temporalUnit) {
        return (C2263x) super.mo5949d(j, temporalUnit);
    }

    /* JADX INFO: renamed from: d0 */
    public final C2263x m6064d0(C2294h c2294h) {
        return c2294h.equals(this.f7879a) ? this : new C2263x(c2294h);
    }

    /* JADX INFO: renamed from: e0 */
    public final C2263x m6065e0(C2331y c2331y) {
        return (C2263x) super.mo5994m(c2331y);
    }

    @Override // p008j$.time.chrono.AbstractC2236d, p008j$.time.chrono.InterfaceC2232b
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2263x) {
            return this.f7879a.equals(((C2263x) obj).f7879a);
        }
        return false;
    }

    @Override // p008j$.time.chrono.InterfaceC2232b
    /* JADX INFO: renamed from: f */
    public final InterfaceC2251l mo6024f() {
        return C2261v.f7876c;
    }

    @Override // p008j$.time.chrono.InterfaceC2232b, p008j$.time.temporal.InterfaceC2319m
    /* JADX INFO: renamed from: h */
    public final boolean mo5952h(InterfaceC2323q interfaceC2323q) {
        if (interfaceC2323q == EnumC2307a.ALIGNED_DAY_OF_WEEK_IN_MONTH || interfaceC2323q == EnumC2307a.ALIGNED_DAY_OF_WEEK_IN_YEAR || interfaceC2323q == EnumC2307a.ALIGNED_WEEK_OF_MONTH || interfaceC2323q == EnumC2307a.ALIGNED_WEEK_OF_YEAR) {
            return false;
        }
        if (interfaceC2323q instanceof EnumC2307a) {
            return ((EnumC2307a) interfaceC2323q).isDateBased();
        }
        return interfaceC2323q != null && interfaceC2323q.mo6172s(this);
    }

    @Override // p008j$.time.chrono.AbstractC2236d, p008j$.time.chrono.InterfaceC2232b
    public final int hashCode() {
        C2261v.f7876c.getClass();
        return this.f7879a.hashCode() ^ (-688086063);
    }

    @Override // p008j$.time.temporal.InterfaceC2319m
    /* JADX INFO: renamed from: i */
    public final long mo5953i(InterfaceC2323q interfaceC2323q) {
        if (!(interfaceC2323q instanceof EnumC2307a)) {
            return interfaceC2323q.mo6168V(this);
        }
        switch (AbstractC2262w.f7877a[((EnumC2307a) interfaceC2323q).ordinal()]) {
            case 2:
                int i = this.f7881c;
                C2294h c2294h = this.f7879a;
                return i == 1 ? (c2294h.m6127b0() - this.f7880b.f7885b.m6127b0()) + 1 : c2294h.m6127b0();
            case 3:
                return this.f7881c;
            case 4:
            case 5:
            case 6:
            case 7:
                throw new C2325s(AbstractC2229c.m5997a("Unsupported field: ", interfaceC2323q));
            case 8:
                return this.f7880b.f7884a;
            default:
                return this.f7879a.mo5953i(interfaceC2323q);
        }
    }

    @Override // p008j$.time.chrono.AbstractC2236d, p008j$.time.temporal.InterfaceC2318l
    /* JADX INFO: renamed from: k */
    public final InterfaceC2318l mo5994m(C2294h c2294h) {
        return (C2263x) super.mo5994m(c2294h);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0060  */
    /* JADX WARN: Code duplicated, block: B:27:0x0068  */
    /* JADX WARN: Code duplicated, block: B:28:0x006b  */
    @Override // p008j$.time.temporal.InterfaceC2319m
    /* JADX INFO: renamed from: l */
    public final C2326t mo5967l(InterfaceC2323q interfaceC2323q) {
        int iM6127b0;
        if (!(interfaceC2323q instanceof EnumC2307a)) {
            return interfaceC2323q.mo6166F(this);
        }
        if (!mo5952h(interfaceC2323q)) {
            throw new C2325s(AbstractC2229c.m5997a("Unsupported field: ", interfaceC2323q));
        }
        EnumC2307a enumC2307a = (EnumC2307a) interfaceC2323q;
        int i = AbstractC2262w.f7877a[enumC2307a.ordinal()];
        if (i == 1) {
            return C2326t.m6178f(1L, this.f7879a.m6130f0());
        }
        if (i != 2) {
            if (i != 3) {
                return C2261v.f7876c.mo6008D(enumC2307a);
            }
            C2264y c2264y = this.f7880b;
            int i2 = c2264y.f7885b.f7967a;
            C2264y c2264yM6068q = c2264y.m6068q();
            return c2264yM6068q != null ? C2326t.m6178f(1L, (c2264yM6068q.f7885b.f7967a - i2) + 1) : C2326t.m6178f(1L, 999999999 - i2);
        }
        C2264y c2264yM6068q2 = this.f7880b.m6068q();
        if (c2264yM6068q2 != null) {
            C2294h c2294h = c2264yM6068q2.f7885b;
            if (c2294h.f7967a == this.f7879a.f7967a) {
                iM6127b0 = c2294h.m6127b0() - 1;
            } else if (this.f7879a.m6129e0()) {
                iM6127b0 = 366;
            } else {
                iM6127b0 = 365;
            }
        } else if (this.f7879a.m6129e0()) {
            iM6127b0 = 366;
        } else {
            iM6127b0 = 365;
        }
        if (this.f7881c == 1) {
            iM6127b0 -= this.f7880b.f7885b.m6127b0() - 1;
        }
        return C2326t.m6178f(1L, iM6127b0);
    }

    @Override // p008j$.time.chrono.AbstractC2236d, p008j$.time.chrono.InterfaceC2232b
    /* JADX INFO: renamed from: m */
    public final InterfaceC2232b mo5994m(InterfaceC2320n interfaceC2320n) {
        return (C2263x) super.mo5994m(interfaceC2320n);
    }

    @Override // p008j$.time.chrono.AbstractC2236d, p008j$.time.chrono.InterfaceC2232b, p008j$.time.temporal.InterfaceC2318l
    /* JADX INFO: renamed from: a */
    public final InterfaceC2318l mo5946a(long j, TemporalUnit temporalUnit) {
        return (C2263x) super.mo5946a(j, temporalUnit);
    }

    @Override // p008j$.time.chrono.AbstractC2236d, p008j$.time.temporal.InterfaceC2318l
    /* JADX INFO: renamed from: d */
    public final InterfaceC2318l mo5949d(long j, TemporalUnit temporalUnit) {
        return (C2263x) super.mo5949d(j, temporalUnit);
    }

    public C2263x(C2264y c2264y, int i, C2294h c2294h) {
        if (!c2294h.m6128d0(f7878d)) {
            this.f7880b = c2264y;
            this.f7881c = i;
            this.f7879a = c2294h;
            return;
        }
        C2207k.m5933g("JapaneseDate before Meiji 6 is not supported");
        throw null;
    }
}
