package p008j$.time.chrono;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.util.Objects;
import p008j$.time.AbstractC2229c;
import p008j$.time.C2294h;
import p008j$.time.C2297k;
import p008j$.time.temporal.C2325s;
import p008j$.time.temporal.C2326t;
import p008j$.time.temporal.EnumC2307a;
import p008j$.time.temporal.InterfaceC2318l;
import p008j$.time.temporal.InterfaceC2320n;
import p008j$.time.temporal.InterfaceC2322p;
import p008j$.time.temporal.InterfaceC2323q;
import p008j$.time.temporal.TemporalUnit;

/* JADX INFO: renamed from: j$.time.chrono.i0 */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes2.dex */
public final class C2247i0 extends AbstractC2236d {
    private static final long serialVersionUID = -8722293800195731463L;

    /* JADX INFO: renamed from: a */
    public final transient C2294h f7847a;

    public C2247i0(C2294h c2294h) {
        Objects.requireNonNull(c2294h, "isoDate");
        this.f7847a = c2294h;
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    private Object writeReplace() {
        return new C2239e0((byte) 8, this);
    }

    @Override // p008j$.time.chrono.AbstractC2236d
    /* JADX INFO: renamed from: F */
    public final InterfaceC2232b mo6026F(long j) {
        return m6043d0(this.f7847a.m6132l0(j));
    }

    @Override // p008j$.time.chrono.AbstractC2236d
    /* JADX INFO: renamed from: K */
    public final InterfaceC2232b mo6027K(long j) {
        return m6043d0(this.f7847a.m6133m0(j));
    }

    @Override // p008j$.time.chrono.AbstractC2236d
    /* JADX INFO: renamed from: N */
    public final InterfaceC2232b mo6028N(long j) {
        return m6043d0(this.f7847a.m6135o0(j));
    }

    @Override // p008j$.time.chrono.InterfaceC2232b
    /* JADX INFO: renamed from: P */
    public final long mo6019P() {
        return this.f7847a.mo6019P();
    }

    @Override // p008j$.time.chrono.InterfaceC2232b
    /* JADX INFO: renamed from: Q */
    public final InterfaceC2238e mo6020Q(C2297k c2297k) {
        return new C2242g(this, c2297k);
    }

    @Override // p008j$.time.chrono.InterfaceC2232b
    /* JADX INFO: renamed from: S */
    public final InterfaceC2252m mo6021S() {
        return m6041V() >= 1 ? EnumC2249j0.f7849BE : EnumC2249j0.BEFORE_BE;
    }

    /* JADX INFO: renamed from: V */
    public final int m6041V() {
        return this.f7847a.f7967a + 543;
    }

    @Override // p008j$.time.chrono.AbstractC2236d, p008j$.time.chrono.InterfaceC2232b
    /* JADX INFO: renamed from: X */
    public final InterfaceC2232b mo6022X(InterfaceC2322p interfaceC2322p) {
        return (C2247i0) super.mo6022X(interfaceC2322p);
    }

    @Override // p008j$.time.chrono.AbstractC2236d, p008j$.time.chrono.InterfaceC2232b, p008j$.time.temporal.InterfaceC2318l
    /* JADX INFO: renamed from: a */
    public final InterfaceC2232b mo5946a(long j, TemporalUnit temporalUnit) {
        return (C2247i0) super.mo5946a(j, temporalUnit);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0049  */
    /* JADX WARN: Code duplicated, block: B:18:0x005b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:19:0x005d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:22:0x006a  */
    /* JADX WARN: Code duplicated, block: B:24:0x007b  */
    /* JADX WARN: Code duplicated, block: B:26:0x0088  */
    /* JADX WARN: Code duplicated, block: B:29:0x0092  */
    @Override // p008j$.time.chrono.AbstractC2236d, p008j$.time.temporal.InterfaceC2318l
    /* JADX INFO: renamed from: b0, reason: merged with bridge method [inline-methods] */
    public final C2247i0 mo5948c(long j, InterfaceC2323q interfaceC2323q) {
        int iM6180a;
        int i;
        if (!(interfaceC2323q instanceof EnumC2307a)) {
            return (C2247i0) super.mo5948c(j, interfaceC2323q);
        }
        EnumC2307a enumC2307a = (EnumC2307a) interfaceC2323q;
        if (mo5953i(enumC2307a) == j) {
            return this;
        }
        int[] iArr = AbstractC2245h0.f7845a;
        int i2 = iArr[enumC2307a.ordinal()];
        if (i2 == 4) {
            iM6180a = C2243g0.f7839c.mo6008D(enumC2307a).m6180a(j, enumC2307a);
            i = iArr[enumC2307a.ordinal()];
            if (i != 4) {
                C2294h c2294h = this.f7847a;
                if (m6041V() < 1) {
                    iM6180a = 1 - iM6180a;
                }
                return m6043d0(c2294h.m6139s0(iM6180a - 543));
            }
            if (i != 6) {
                return m6043d0(this.f7847a.m6139s0(iM6180a - 543));
            }
            if (i == 7) {
                return m6043d0(this.f7847a.m6139s0((-542) - m6041V()));
            }
        } else {
            if (i2 == 5) {
                C2243g0.f7839c.mo6008D(enumC2307a).m6181b(j, enumC2307a);
                long jM6041V = ((long) m6041V()) * 12;
                C2294h c2294h2 = this.f7847a;
                return m6043d0(c2294h2.m6133m0(j - ((jM6041V + ((long) c2294h2.f7968b)) - 1)));
            }
            if (i2 == 6 || i2 == 7) {
                iM6180a = C2243g0.f7839c.mo6008D(enumC2307a).m6180a(j, enumC2307a);
                i = iArr[enumC2307a.ordinal()];
                if (i != 4) {
                    C2294h c2294h3 = this.f7847a;
                    if (m6041V() < 1) {
                        iM6180a = 1 - iM6180a;
                    }
                    return m6043d0(c2294h3.m6139s0(iM6180a - 543));
                }
                if (i != 6) {
                    return m6043d0(this.f7847a.m6139s0(iM6180a - 543));
                }
                if (i == 7) {
                    return m6043d0(this.f7847a.m6139s0((-542) - m6041V()));
                }
            }
        }
        return m6043d0(this.f7847a.mo5948c(j, interfaceC2323q));
    }

    @Override // p008j$.time.chrono.AbstractC2236d, p008j$.time.chrono.InterfaceC2232b, p008j$.time.temporal.InterfaceC2318l
    /* JADX INFO: renamed from: d */
    public final InterfaceC2232b mo5949d(long j, TemporalUnit temporalUnit) {
        return (C2247i0) super.mo5949d(j, temporalUnit);
    }

    /* JADX INFO: renamed from: d0 */
    public final C2247i0 m6043d0(C2294h c2294h) {
        return c2294h.equals(this.f7847a) ? this : new C2247i0(c2294h);
    }

    @Override // p008j$.time.chrono.AbstractC2236d, p008j$.time.chrono.InterfaceC2232b
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2247i0) {
            return this.f7847a.equals(((C2247i0) obj).f7847a);
        }
        return false;
    }

    @Override // p008j$.time.chrono.InterfaceC2232b
    /* JADX INFO: renamed from: f */
    public final InterfaceC2251l mo6024f() {
        return C2243g0.f7839c;
    }

    @Override // p008j$.time.chrono.AbstractC2236d, p008j$.time.chrono.InterfaceC2232b
    public final int hashCode() {
        C2243g0.f7839c.getClass();
        return this.f7847a.hashCode() ^ 146118545;
    }

    @Override // p008j$.time.temporal.InterfaceC2319m
    /* JADX INFO: renamed from: i */
    public final long mo5953i(InterfaceC2323q interfaceC2323q) {
        if (!(interfaceC2323q instanceof EnumC2307a)) {
            return interfaceC2323q.mo6168V(this);
        }
        int i = AbstractC2245h0.f7845a[((EnumC2307a) interfaceC2323q).ordinal()];
        if (i == 4) {
            int iM6041V = m6041V();
            if (iM6041V < 1) {
                iM6041V = 1 - iM6041V;
            }
            return iM6041V;
        }
        if (i == 5) {
            return ((((long) m6041V()) * 12) + ((long) this.f7847a.f7968b)) - 1;
        }
        if (i == 6) {
            return m6041V();
        }
        if (i != 7) {
            return this.f7847a.mo5953i(interfaceC2323q);
        }
        return m6041V() < 1 ? 0 : 1;
    }

    @Override // p008j$.time.chrono.AbstractC2236d, p008j$.time.temporal.InterfaceC2318l
    /* JADX INFO: renamed from: k */
    public final InterfaceC2318l mo5994m(C2294h c2294h) {
        return (C2247i0) super.mo5994m(c2294h);
    }

    @Override // p008j$.time.temporal.InterfaceC2319m
    /* JADX INFO: renamed from: l */
    public final C2326t mo5967l(InterfaceC2323q interfaceC2323q) {
        if (!(interfaceC2323q instanceof EnumC2307a)) {
            return interfaceC2323q.mo6166F(this);
        }
        if (!mo5952h(interfaceC2323q)) {
            throw new C2325s(AbstractC2229c.m5997a("Unsupported field: ", interfaceC2323q));
        }
        EnumC2307a enumC2307a = (EnumC2307a) interfaceC2323q;
        int i = AbstractC2245h0.f7845a[enumC2307a.ordinal()];
        if (i == 1 || i == 2 || i == 3) {
            return this.f7847a.mo5967l(interfaceC2323q);
        }
        if (i != 4) {
            return C2243g0.f7839c.mo6008D(enumC2307a);
        }
        C2326t c2326t = EnumC2307a.YEAR.f8004b;
        return C2326t.m6178f(1L, m6041V() <= 0 ? (-(c2326t.f8027a + 543)) + 1 : c2326t.f8030d + 543);
    }

    @Override // p008j$.time.chrono.AbstractC2236d, p008j$.time.chrono.InterfaceC2232b
    /* JADX INFO: renamed from: m */
    public final InterfaceC2232b mo5994m(InterfaceC2320n interfaceC2320n) {
        return (C2247i0) super.mo5994m(interfaceC2320n);
    }

    @Override // p008j$.time.chrono.AbstractC2236d, p008j$.time.chrono.InterfaceC2232b, p008j$.time.temporal.InterfaceC2318l
    /* JADX INFO: renamed from: a */
    public final InterfaceC2318l mo5946a(long j, TemporalUnit temporalUnit) {
        return (C2247i0) super.mo5946a(j, temporalUnit);
    }

    @Override // p008j$.time.chrono.AbstractC2236d, p008j$.time.temporal.InterfaceC2318l
    /* JADX INFO: renamed from: d */
    public final InterfaceC2318l mo5949d(long j, TemporalUnit temporalUnit) {
        return (C2247i0) super.mo5949d(j, temporalUnit);
    }
}
