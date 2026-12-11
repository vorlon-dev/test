package p008j$.time;

import androidx.media3.common.C0104C;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Locale;
import p008j$.nio.file.C2207k;
import p008j$.time.chrono.C2258s;
import p008j$.time.chrono.InterfaceC2251l;
import p008j$.time.format.C2283o;
import p008j$.time.format.EnumC2290v;
import p008j$.time.format.EnumC2291w;
import p008j$.time.temporal.AbstractC2324r;
import p008j$.time.temporal.C2325s;
import p008j$.time.temporal.C2326t;
import p008j$.time.temporal.ChronoUnit;
import p008j$.time.temporal.EnumC2307a;
import p008j$.time.temporal.InterfaceC2318l;
import p008j$.time.temporal.InterfaceC2320n;
import p008j$.time.temporal.InterfaceC2323q;
import p008j$.time.temporal.TemporalUnit;

/* JADX INFO: renamed from: j$.time.u */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes2.dex */
public final class C2327u implements InterfaceC2318l, InterfaceC2320n, Comparable, Serializable {

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ int f8031b = 0;
    private static final long serialVersionUID = -23038383694477807L;

    /* JADX INFO: renamed from: a */
    public final int f8032a;

    static {
        C2283o c2283o = new C2283o();
        c2283o.m6097h(EnumC2307a.YEAR, 4, 10, EnumC2291w.EXCEEDS_PAD);
        c2283o.m6101l(Locale.getDefault(), EnumC2290v.SMART, null);
    }

    public C2327u(int i) {
        this.f8032a = i;
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    /* JADX INFO: renamed from: s */
    public static C2327u m6185s(int i) {
        EnumC2307a.YEAR.m6170d0(i);
        return new C2327u(i);
    }

    private Object writeReplace() {
        return new C2305s((byte) 11, this);
    }

    @Override // p008j$.time.temporal.InterfaceC2318l
    /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
    public final C2327u mo5949d(long j, TemporalUnit temporalUnit) {
        if (!(temporalUnit instanceof ChronoUnit)) {
            return (C2327u) temporalUnit.mo6165s(this, j);
        }
        int i = AbstractC2306t.f7999b[((ChronoUnit) temporalUnit).ordinal()];
        if (i == 1) {
            return m6187K(j);
        }
        if (i == 2) {
            return m6187K(Math.multiplyExact(j, 10L));
        }
        if (i == 3) {
            return m6187K(Math.multiplyExact(j, 100L));
        }
        if (i == 4) {
            return m6187K(Math.multiplyExact(j, 1000L));
        }
        if (i == 5) {
            EnumC2307a enumC2307a = EnumC2307a.ERA;
            return mo5948c(Math.addExact(mo5953i(enumC2307a), j), enumC2307a);
        }
        C2207k.m5930d("Unsupported unit: ", temporalUnit);
        return null;
    }

    /* JADX INFO: renamed from: K */
    public final C2327u m6187K(long j) {
        if (j == 0) {
            return this;
        }
        EnumC2307a enumC2307a = EnumC2307a.YEAR;
        return m6185s(enumC2307a.f8004b.m6180a(((long) this.f8032a) + j, enumC2307a));
    }

    @Override // p008j$.time.temporal.InterfaceC2318l
    /* JADX INFO: renamed from: N, reason: merged with bridge method [inline-methods] */
    public final C2327u mo5948c(long j, InterfaceC2323q interfaceC2323q) {
        if (!(interfaceC2323q instanceof EnumC2307a)) {
            return (C2327u) interfaceC2323q.mo6169b0(this, j);
        }
        EnumC2307a enumC2307a = (EnumC2307a) interfaceC2323q;
        enumC2307a.m6170d0(j);
        int i = AbstractC2306t.f7998a[enumC2307a.ordinal()];
        if (i == 1) {
            if (this.f8032a < 1) {
                j = 1 - j;
            }
            return m6185s((int) j);
        }
        if (i == 2) {
            return m6185s((int) j);
        }
        if (i == 3) {
            return mo5953i(EnumC2307a.ERA) == j ? this : m6185s(1 - this.f8032a);
        }
        throw new C2325s(AbstractC2229c.m5997a("Unsupported field: ", interfaceC2323q));
    }

    @Override // p008j$.time.temporal.InterfaceC2318l
    /* JADX INFO: renamed from: a */
    public final InterfaceC2318l mo5946a(long j, TemporalUnit temporalUnit) {
        long j2;
        if (j == Long.MIN_VALUE) {
            this = mo5949d(Long.MAX_VALUE, temporalUnit);
            j2 = 1;
        } else {
            j2 = -j;
        }
        return this.mo5949d(j2, temporalUnit);
    }

    @Override // p008j$.time.temporal.InterfaceC2319m
    /* JADX INFO: renamed from: b */
    public final Object mo5947b(C2331y c2331y) {
        if (c2331y == AbstractC2324r.f8021b) {
            return C2258s.f7872c;
        }
        return c2331y == AbstractC2324r.f8022c ? ChronoUnit.YEARS : super.mo5947b(c2331y);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return this.f8032a - ((C2327u) obj).f8032a;
    }

    @Override // p008j$.time.temporal.InterfaceC2320n
    /* JADX INFO: renamed from: e */
    public final InterfaceC2318l mo5950e(InterfaceC2318l interfaceC2318l) {
        if (InterfaceC2251l.m6048r(interfaceC2318l).equals(C2258s.f7872c)) {
            return interfaceC2318l.mo5948c(this.f8032a, EnumC2307a.YEAR);
        }
        C2207k.m5933g("Adjustment only supported on ISO date-time");
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2327u) && this.f8032a == ((C2327u) obj).f8032a;
    }

    @Override // p008j$.time.temporal.InterfaceC2319m
    /* JADX INFO: renamed from: g */
    public final int mo5951g(InterfaceC2323q interfaceC2323q) {
        return mo5967l(interfaceC2323q).m6180a(mo5953i(interfaceC2323q), interfaceC2323q);
    }

    @Override // p008j$.time.temporal.InterfaceC2319m
    /* JADX INFO: renamed from: h */
    public final boolean mo5952h(InterfaceC2323q interfaceC2323q) {
        if (interfaceC2323q instanceof EnumC2307a) {
            return interfaceC2323q == EnumC2307a.YEAR || interfaceC2323q == EnumC2307a.YEAR_OF_ERA || interfaceC2323q == EnumC2307a.ERA;
        }
        return interfaceC2323q != null && interfaceC2323q.mo6172s(this);
    }

    public final int hashCode() {
        return this.f8032a;
    }

    @Override // p008j$.time.temporal.InterfaceC2319m
    /* JADX INFO: renamed from: i */
    public final long mo5953i(InterfaceC2323q interfaceC2323q) {
        if (!(interfaceC2323q instanceof EnumC2307a)) {
            return interfaceC2323q.mo6168V(this);
        }
        int i = AbstractC2306t.f7998a[((EnumC2307a) interfaceC2323q).ordinal()];
        if (i == 1) {
            int i2 = this.f8032a;
            if (i2 < 1) {
                i2 = 1 - i2;
            }
            return i2;
        }
        if (i == 2) {
            return this.f8032a;
        }
        if (i == 3) {
            return this.f8032a < 1 ? 0 : 1;
        }
        throw new C2325s(AbstractC2229c.m5997a("Unsupported field: ", interfaceC2323q));
    }

    @Override // p008j$.time.temporal.InterfaceC2318l
    /* JADX INFO: renamed from: k */
    public final InterfaceC2318l mo5994m(C2294h c2294h) {
        return (C2327u) c2294h.mo5950e(this);
    }

    @Override // p008j$.time.temporal.InterfaceC2319m
    /* JADX INFO: renamed from: l */
    public final C2326t mo5967l(InterfaceC2323q interfaceC2323q) {
        if (interfaceC2323q == EnumC2307a.YEAR_OF_ERA) {
            return C2326t.m6178f(1L, this.f8032a <= 0 ? C0104C.NANOS_PER_SECOND : 999999999L);
        }
        return super.mo5967l(interfaceC2323q);
    }

    public final String toString() {
        return Integer.toString(this.f8032a);
    }
}
