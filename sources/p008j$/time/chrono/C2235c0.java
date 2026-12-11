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

/* JADX INFO: renamed from: j$.time.chrono.c0 */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes2.dex */
public final class C2235c0 extends AbstractC2236d {
    private static final long serialVersionUID = 1300372329181994526L;

    /* JADX INFO: renamed from: a */
    public final transient C2294h f7831a;

    public C2235c0(C2294h c2294h) {
        Objects.requireNonNull(c2294h, "isoDate");
        this.f7831a = c2294h;
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    private Object writeReplace() {
        return new C2239e0((byte) 7, this);
    }

    @Override // p008j$.time.chrono.AbstractC2236d
    /* JADX INFO: renamed from: F */
    public final InterfaceC2232b mo6026F(long j) {
        return m6031d0(this.f7831a.m6132l0(j));
    }

    @Override // p008j$.time.chrono.AbstractC2236d
    /* JADX INFO: renamed from: K */
    public final InterfaceC2232b mo6027K(long j) {
        return m6031d0(this.f7831a.m6133m0(j));
    }

    @Override // p008j$.time.chrono.AbstractC2236d
    /* JADX INFO: renamed from: N */
    public final InterfaceC2232b mo6028N(long j) {
        return m6031d0(this.f7831a.m6135o0(j));
    }

    @Override // p008j$.time.chrono.InterfaceC2232b
    /* JADX INFO: renamed from: P */
    public final long mo6019P() {
        return this.f7831a.mo6019P();
    }

    @Override // p008j$.time.chrono.InterfaceC2232b
    /* JADX INFO: renamed from: Q */
    public final InterfaceC2238e mo6020Q(C2297k c2297k) {
        return new C2242g(this, c2297k);
    }

    @Override // p008j$.time.chrono.InterfaceC2232b
    /* JADX INFO: renamed from: S */
    public final InterfaceC2252m mo6021S() {
        return m6029V() >= 1 ? EnumC2237d0.ROC : EnumC2237d0.BEFORE_ROC;
    }

    /* JADX INFO: renamed from: V */
    public final int m6029V() {
        return this.f7831a.f7967a - 1911;
    }

    @Override // p008j$.time.chrono.AbstractC2236d, p008j$.time.chrono.InterfaceC2232b
    /* JADX INFO: renamed from: X */
    public final InterfaceC2232b mo6022X(InterfaceC2322p interfaceC2322p) {
        return (C2235c0) super.mo6022X(interfaceC2322p);
    }

    @Override // p008j$.time.chrono.AbstractC2236d, p008j$.time.chrono.InterfaceC2232b, p008j$.time.temporal.InterfaceC2318l
    /* JADX INFO: renamed from: a */
    public final InterfaceC2232b mo5946a(long j, TemporalUnit temporalUnit) {
        return (C2235c0) super.mo5946a(j, temporalUnit);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0049  */
    /* JADX WARN: Code duplicated, block: B:18:0x005b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:19:0x005d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:22:0x006a  */
    /* JADX WARN: Code duplicated, block: B:24:0x007b  */
    /* JADX WARN: Code duplicated, block: B:26:0x0088  */
    /* JADX WARN: Code duplicated, block: B:28:0x0091  */
    /* JADX WARN: Code duplicated, block: B:29:0x0094  */
    @Override // p008j$.time.chrono.AbstractC2236d, p008j$.time.temporal.InterfaceC2318l
    /* JADX INFO: renamed from: b0, reason: merged with bridge method [inline-methods] */
    public final C2235c0 mo5948c(long j, InterfaceC2323q interfaceC2323q) {
        int iM6180a;
        int i;
        int i2;
        if (!(interfaceC2323q instanceof EnumC2307a)) {
            return (C2235c0) super.mo5948c(j, interfaceC2323q);
        }
        EnumC2307a enumC2307a = (EnumC2307a) interfaceC2323q;
        if (mo5953i(enumC2307a) == j) {
            return this;
        }
        int[] iArr = AbstractC2233b0.f7829a;
        int i3 = iArr[enumC2307a.ordinal()];
        if (i3 == 4) {
            iM6180a = C2231a0.f7828c.mo6008D(enumC2307a).m6180a(j, enumC2307a);
            i = iArr[enumC2307a.ordinal()];
            if (i != 4) {
                C2294h c2294h = this.f7831a;
                if (m6029V() >= 1) {
                    i2 = iM6180a + 1911;
                } else {
                    i2 = 1912 - iM6180a;
                }
                return m6031d0(c2294h.m6139s0(i2));
            }
            if (i != 6) {
                return m6031d0(this.f7831a.m6139s0(iM6180a + 1911));
            }
            if (i == 7) {
                return m6031d0(this.f7831a.m6139s0(1912 - m6029V()));
            }
        } else {
            if (i3 == 5) {
                C2231a0.f7828c.mo6008D(enumC2307a).m6181b(j, enumC2307a);
                long jM6029V = ((long) m6029V()) * 12;
                C2294h c2294h2 = this.f7831a;
                return m6031d0(c2294h2.m6133m0(j - ((jM6029V + ((long) c2294h2.f7968b)) - 1)));
            }
            if (i3 == 6 || i3 == 7) {
                iM6180a = C2231a0.f7828c.mo6008D(enumC2307a).m6180a(j, enumC2307a);
                i = iArr[enumC2307a.ordinal()];
                if (i != 4) {
                    C2294h c2294h3 = this.f7831a;
                    if (m6029V() >= 1) {
                        i2 = iM6180a + 1911;
                    } else {
                        i2 = 1912 - iM6180a;
                    }
                    return m6031d0(c2294h3.m6139s0(i2));
                }
                if (i != 6) {
                    return m6031d0(this.f7831a.m6139s0(iM6180a + 1911));
                }
                if (i == 7) {
                    return m6031d0(this.f7831a.m6139s0(1912 - m6029V()));
                }
            }
        }
        return m6031d0(this.f7831a.mo5948c(j, interfaceC2323q));
    }

    @Override // p008j$.time.chrono.AbstractC2236d, p008j$.time.chrono.InterfaceC2232b, p008j$.time.temporal.InterfaceC2318l
    /* JADX INFO: renamed from: d */
    public final InterfaceC2232b mo5949d(long j, TemporalUnit temporalUnit) {
        return (C2235c0) super.mo5949d(j, temporalUnit);
    }

    /* JADX INFO: renamed from: d0 */
    public final C2235c0 m6031d0(C2294h c2294h) {
        return c2294h.equals(this.f7831a) ? this : new C2235c0(c2294h);
    }

    @Override // p008j$.time.chrono.AbstractC2236d, p008j$.time.chrono.InterfaceC2232b
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2235c0) {
            return this.f7831a.equals(((C2235c0) obj).f7831a);
        }
        return false;
    }

    @Override // p008j$.time.chrono.InterfaceC2232b
    /* JADX INFO: renamed from: f */
    public final InterfaceC2251l mo6024f() {
        return C2231a0.f7828c;
    }

    @Override // p008j$.time.chrono.AbstractC2236d, p008j$.time.chrono.InterfaceC2232b
    public final int hashCode() {
        C2231a0.f7828c.getClass();
        return this.f7831a.hashCode() ^ (-1990173233);
    }

    @Override // p008j$.time.temporal.InterfaceC2319m
    /* JADX INFO: renamed from: i */
    public final long mo5953i(InterfaceC2323q interfaceC2323q) {
        if (!(interfaceC2323q instanceof EnumC2307a)) {
            return interfaceC2323q.mo6168V(this);
        }
        int i = AbstractC2233b0.f7829a[((EnumC2307a) interfaceC2323q).ordinal()];
        if (i == 4) {
            int iM6029V = m6029V();
            if (iM6029V < 1) {
                iM6029V = 1 - iM6029V;
            }
            return iM6029V;
        }
        if (i == 5) {
            return ((((long) m6029V()) * 12) + ((long) this.f7831a.f7968b)) - 1;
        }
        if (i == 6) {
            return m6029V();
        }
        if (i != 7) {
            return this.f7831a.mo5953i(interfaceC2323q);
        }
        return m6029V() < 1 ? 0 : 1;
    }

    @Override // p008j$.time.chrono.AbstractC2236d, p008j$.time.temporal.InterfaceC2318l
    /* JADX INFO: renamed from: k */
    public final InterfaceC2318l mo5994m(C2294h c2294h) {
        return (C2235c0) super.mo5994m(c2294h);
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
        int i = AbstractC2233b0.f7829a[enumC2307a.ordinal()];
        if (i == 1 || i == 2 || i == 3) {
            return this.f7831a.mo5967l(interfaceC2323q);
        }
        if (i != 4) {
            return C2231a0.f7828c.mo6008D(enumC2307a);
        }
        C2326t c2326t = EnumC2307a.YEAR.f8004b;
        return C2326t.m6178f(1L, m6029V() <= 0 ? (-c2326t.f8027a) + 1912 : c2326t.f8030d - 1911);
    }

    @Override // p008j$.time.chrono.AbstractC2236d, p008j$.time.chrono.InterfaceC2232b
    /* JADX INFO: renamed from: m */
    public final InterfaceC2232b mo5994m(InterfaceC2320n interfaceC2320n) {
        return (C2235c0) super.mo5994m(interfaceC2320n);
    }

    @Override // p008j$.time.chrono.AbstractC2236d, p008j$.time.chrono.InterfaceC2232b, p008j$.time.temporal.InterfaceC2318l
    /* JADX INFO: renamed from: a */
    public final InterfaceC2318l mo5946a(long j, TemporalUnit temporalUnit) {
        return (C2235c0) super.mo5946a(j, temporalUnit);
    }

    @Override // p008j$.time.chrono.AbstractC2236d, p008j$.time.temporal.InterfaceC2318l
    /* JADX INFO: renamed from: d */
    public final InterfaceC2318l mo5949d(long j, TemporalUnit temporalUnit) {
        return (C2235c0) super.mo5949d(j, temporalUnit);
    }
}
