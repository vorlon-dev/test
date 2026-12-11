package p008j$.time.chrono;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.util.Arrays;
import p008j$.nio.file.C2207k;
import p008j$.time.AbstractC2229c;
import p008j$.time.C2228b;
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

/* JADX INFO: renamed from: j$.time.chrono.q */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes2.dex */
public final class C2256q extends AbstractC2236d {
    private static final long serialVersionUID = -5207853542612002020L;

    /* JADX INFO: renamed from: a */
    public final transient C2254o f7866a;

    /* JADX INFO: renamed from: b */
    public final transient int f7867b;

    /* JADX INFO: renamed from: c */
    public final transient int f7868c;

    /* JADX INFO: renamed from: d */
    public final transient int f7869d;

    public C2256q(C2254o c2254o, long j) {
        int i = (int) j;
        c2254o.m6051d0();
        if (i < c2254o.f7858e || i >= c2254o.f7859f) {
            C2207k.m5933g("Hijrah date out of range");
            throw null;
        }
        int iBinarySearch = Arrays.binarySearch(c2254o.f7857d, i);
        iBinarySearch = iBinarySearch < 0 ? (-iBinarySearch) - 2 : iBinarySearch;
        int i2 = c2254o.f7860g;
        int[] iArr = {(iBinarySearch + i2) / 12, ((i2 + iBinarySearch) % 12) + 1, (i - c2254o.f7857d[iBinarySearch]) + 1};
        this.f7866a = c2254o;
        this.f7867b = iArr[0];
        this.f7868c = iArr[1];
        this.f7869d = iArr[2];
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    private Object writeReplace() {
        return new C2239e0((byte) 6, this);
    }

    @Override // p008j$.time.chrono.AbstractC2236d
    /* JADX INFO: renamed from: N */
    public final InterfaceC2232b mo6028N(long j) {
        return j == 0 ? this : m6059e0(Math.addExact(this.f7867b, (int) j), this.f7868c, this.f7869d);
    }

    @Override // p008j$.time.chrono.InterfaceC2232b
    /* JADX INFO: renamed from: P */
    public final long mo6019P() {
        return this.f7866a.m6053f0(this.f7867b, this.f7868c, this.f7869d);
    }

    @Override // p008j$.time.chrono.InterfaceC2232b
    /* JADX INFO: renamed from: Q */
    public final InterfaceC2238e mo6020Q(C2297k c2297k) {
        return new C2242g(this, c2297k);
    }

    @Override // p008j$.time.chrono.InterfaceC2232b
    /* JADX INFO: renamed from: S */
    public final InterfaceC2252m mo6021S() {
        return EnumC2257r.f7870AH;
    }

    /* JADX INFO: renamed from: V */
    public final int m6056V() {
        return this.f7866a.m6055i0(this.f7867b, this.f7868c - 1) + this.f7869d;
    }

    @Override // p008j$.time.chrono.AbstractC2236d, p008j$.time.chrono.InterfaceC2232b
    /* JADX INFO: renamed from: X */
    public final InterfaceC2232b mo6022X(InterfaceC2322p interfaceC2322p) {
        return (C2256q) super.mo6022X(interfaceC2322p);
    }

    @Override // p008j$.time.chrono.AbstractC2236d, p008j$.time.chrono.InterfaceC2232b, p008j$.time.temporal.InterfaceC2318l
    /* JADX INFO: renamed from: a */
    public final InterfaceC2232b mo5946a(long j, TemporalUnit temporalUnit) {
        return (C2256q) super.mo5946a(j, temporalUnit);
    }

    @Override // p008j$.time.chrono.AbstractC2236d
    /* JADX INFO: renamed from: b0, reason: merged with bridge method [inline-methods] */
    public final C2256q mo6026F(long j) {
        return new C2256q(this.f7866a, mo6019P() + j);
    }

    @Override // p008j$.time.chrono.AbstractC2236d, p008j$.time.chrono.InterfaceC2232b, p008j$.time.temporal.InterfaceC2318l
    /* JADX INFO: renamed from: d */
    public final InterfaceC2232b mo5949d(long j, TemporalUnit temporalUnit) {
        return (C2256q) super.mo5949d(j, temporalUnit);
    }

    @Override // p008j$.time.chrono.AbstractC2236d
    /* JADX INFO: renamed from: d0, reason: merged with bridge method [inline-methods] */
    public final C2256q mo6027K(long j) {
        if (j == 0) {
            return this;
        }
        long j2 = (((long) this.f7867b) * 12) + ((long) (this.f7868c - 1)) + j;
        C2254o c2254o = this.f7866a;
        long jFloorDiv = Math.floorDiv(j2, 12L);
        int i = c2254o.f7860g;
        if (jFloorDiv >= i / 12 && jFloorDiv <= (((c2254o.f7857d.length - 1) + i) / 12) - 1) {
            return m6059e0((int) jFloorDiv, ((int) Math.floorMod(j2, 12L)) + 1, this.f7869d);
        }
        throw new C2228b("Invalid Hijrah year: " + jFloorDiv);
    }

    /* JADX INFO: renamed from: e0 */
    public final C2256q m6059e0(int i, int i2, int i3) {
        int iM6054g0 = this.f7866a.m6054g0(i, i2);
        if (i3 > iM6054g0) {
            i3 = iM6054g0;
        }
        return new C2256q(this.f7866a, i, i2, i3);
    }

    @Override // p008j$.time.chrono.AbstractC2236d, p008j$.time.chrono.InterfaceC2232b
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2256q) {
            C2256q c2256q = (C2256q) obj;
            if (this.f7867b == c2256q.f7867b && this.f7868c == c2256q.f7868c && this.f7869d == c2256q.f7869d && this.f7866a.equals(c2256q.f7866a)) {
                return true;
            }
        }
        return false;
    }

    @Override // p008j$.time.chrono.InterfaceC2232b
    /* JADX INFO: renamed from: f */
    public final InterfaceC2251l mo6024f() {
        return this.f7866a;
    }

    @Override // p008j$.time.chrono.AbstractC2236d, p008j$.time.temporal.InterfaceC2318l
    /* JADX INFO: renamed from: f0, reason: merged with bridge method [inline-methods] */
    public final C2256q mo5948c(long j, InterfaceC2323q interfaceC2323q) {
        if (!(interfaceC2323q instanceof EnumC2307a)) {
            return (C2256q) super.mo5948c(j, interfaceC2323q);
        }
        EnumC2307a enumC2307a = (EnumC2307a) interfaceC2323q;
        this.f7866a.mo6008D(enumC2307a).m6181b(j, enumC2307a);
        int i = (int) j;
        switch (AbstractC2255p.f7865a[enumC2307a.ordinal()]) {
            case 1:
                return m6059e0(this.f7867b, this.f7868c, i);
            case 2:
                return mo6026F(Math.min(i, this.f7866a.m6055i0(this.f7867b, 12)) - m6056V());
            case 3:
                return mo6026F((j - mo5953i(EnumC2307a.ALIGNED_WEEK_OF_MONTH)) * 7);
            case 4:
                return mo6026F(j - ((long) (((int) Math.floorMod(mo6019P() + 3, 7L)) + 1)));
            case 5:
                return mo6026F(j - mo5953i(EnumC2307a.ALIGNED_DAY_OF_WEEK_IN_MONTH));
            case 6:
                return mo6026F(j - mo5953i(EnumC2307a.ALIGNED_DAY_OF_WEEK_IN_YEAR));
            case 7:
                return new C2256q(this.f7866a, j);
            case 8:
                return mo6026F((j - mo5953i(EnumC2307a.ALIGNED_WEEK_OF_YEAR)) * 7);
            case 9:
                return m6059e0(this.f7867b, i, this.f7869d);
            case 10:
                return mo6027K(j - (((((long) this.f7867b) * 12) + ((long) this.f7868c)) - 1));
            case 11:
                if (this.f7867b < 1) {
                    i = 1 - i;
                }
                return m6059e0(i, this.f7868c, this.f7869d);
            case 12:
                return m6059e0(i, this.f7868c, this.f7869d);
            case 13:
                return m6059e0(1 - this.f7867b, this.f7868c, this.f7869d);
            default:
                throw new C2325s(AbstractC2229c.m5997a("Unsupported field: ", interfaceC2323q));
        }
    }

    @Override // p008j$.time.chrono.AbstractC2236d, p008j$.time.chrono.InterfaceC2232b
    public final int hashCode() {
        int i = this.f7867b;
        int i2 = this.f7868c;
        int i3 = this.f7869d;
        this.f7866a.getClass();
        return ((i & (-2048)) ^ 2100100019) ^ (((i << 11) + (i2 << 6)) + i3);
    }

    @Override // p008j$.time.temporal.InterfaceC2319m
    /* JADX INFO: renamed from: i */
    public final long mo5953i(InterfaceC2323q interfaceC2323q) {
        int iM6056V;
        int iFloorMod;
        if (!(interfaceC2323q instanceof EnumC2307a)) {
            return interfaceC2323q.mo6168V(this);
        }
        switch (AbstractC2255p.f7865a[((EnumC2307a) interfaceC2323q).ordinal()]) {
            case 1:
                iM6056V = this.f7869d;
                return iM6056V;
            case 2:
                iM6056V = m6056V();
                return iM6056V;
            case 3:
                iFloorMod = (this.f7869d - 1) / 7;
                iM6056V = iFloorMod + 1;
                return iM6056V;
            case 4:
                iFloorMod = (int) Math.floorMod(mo6019P() + 3, 7L);
                iM6056V = iFloorMod + 1;
                return iM6056V;
            case 5:
                iFloorMod = (this.f7869d - 1) % 7;
                iM6056V = iFloorMod + 1;
                return iM6056V;
            case 6:
                iFloorMod = (m6056V() - 1) % 7;
                iM6056V = iFloorMod + 1;
                return iM6056V;
            case 7:
                return mo6019P();
            case 8:
                iFloorMod = (m6056V() - 1) / 7;
                iM6056V = iFloorMod + 1;
                return iM6056V;
            case 9:
                iM6056V = this.f7868c;
                return iM6056V;
            case 10:
                return ((((long) this.f7867b) * 12) + ((long) this.f7868c)) - 1;
            case 11:
                iM6056V = this.f7867b;
                return iM6056V;
            case 12:
                iM6056V = this.f7867b;
                return iM6056V;
            case 13:
                return this.f7867b <= 1 ? 0 : 1;
            default:
                throw new C2325s(AbstractC2229c.m5997a("Unsupported field: ", interfaceC2323q));
        }
    }

    @Override // p008j$.time.chrono.AbstractC2236d, p008j$.time.temporal.InterfaceC2318l
    /* JADX INFO: renamed from: k */
    public final InterfaceC2318l mo5994m(C2294h c2294h) {
        return (C2256q) super.mo5994m(c2294h);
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
        int i = AbstractC2255p.f7865a[enumC2307a.ordinal()];
        if (i == 1) {
            return C2326t.m6178f(1L, this.f7866a.m6054g0(this.f7867b, this.f7868c));
        }
        if (i != 2) {
            return i != 3 ? this.f7866a.mo6008D(enumC2307a) : C2326t.m6178f(1L, 5L);
        }
        return C2326t.m6178f(1L, this.f7866a.m6055i0(this.f7867b, 12));
    }

    @Override // p008j$.time.chrono.AbstractC2236d, p008j$.time.chrono.InterfaceC2232b
    /* JADX INFO: renamed from: m */
    public final InterfaceC2232b mo5994m(InterfaceC2320n interfaceC2320n) {
        return (C2256q) super.mo5994m(interfaceC2320n);
    }

    @Override // p008j$.time.chrono.AbstractC2236d, p008j$.time.chrono.InterfaceC2232b, p008j$.time.temporal.InterfaceC2318l
    /* JADX INFO: renamed from: a */
    public final InterfaceC2318l mo5946a(long j, TemporalUnit temporalUnit) {
        return (C2256q) super.mo5946a(j, temporalUnit);
    }

    @Override // p008j$.time.chrono.AbstractC2236d, p008j$.time.temporal.InterfaceC2318l
    /* JADX INFO: renamed from: d */
    public final InterfaceC2318l mo5949d(long j, TemporalUnit temporalUnit) {
        return (C2256q) super.mo5949d(j, temporalUnit);
    }

    public C2256q(C2254o c2254o, int i, int i2, int i3) {
        c2254o.m6053f0(i, i2, i3);
        this.f7866a = c2254o;
        this.f7867b = i;
        this.f7868c = i2;
        this.f7869d = i3;
    }
}
