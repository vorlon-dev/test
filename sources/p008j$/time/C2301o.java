package p008j$.time;

import androidx.media3.exoplayer.rtsp.SessionDescription;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Locale;
import p008j$.nio.file.C2207k;
import p008j$.time.chrono.C2258s;
import p008j$.time.chrono.InterfaceC2251l;
import p008j$.time.format.C2283o;
import p008j$.time.format.EnumC2290v;
import p008j$.time.temporal.AbstractC2324r;
import p008j$.time.temporal.C2325s;
import p008j$.time.temporal.C2326t;
import p008j$.time.temporal.EnumC2307a;
import p008j$.time.temporal.InterfaceC2318l;
import p008j$.time.temporal.InterfaceC2319m;
import p008j$.time.temporal.InterfaceC2320n;
import p008j$.time.temporal.InterfaceC2323q;

/* JADX INFO: renamed from: j$.time.o */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes2.dex */
public final class C2301o implements InterfaceC2319m, InterfaceC2320n, Comparable, Serializable {

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ int f7985c = 0;
    private static final long serialVersionUID = -939150713474957432L;

    /* JADX INFO: renamed from: a */
    public final int f7986a;

    /* JADX INFO: renamed from: b */
    public final int f7987b;

    static {
        C2283o c2283o = new C2283o();
        c2283o.m6093d("--");
        c2283o.m6096g(EnumC2307a.MONTH_OF_YEAR, 2);
        c2283o.m6092c('-');
        c2283o.m6096g(EnumC2307a.DAY_OF_MONTH, 2);
        c2283o.m6101l(Locale.getDefault(), EnumC2290v.SMART, null);
    }

    public C2301o(int i, int i2) {
        this.f7986a = i;
        this.f7987b = i2;
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    private Object writeReplace() {
        return new C2305s((byte) 13, this);
    }

    @Override // p008j$.time.temporal.InterfaceC2319m
    /* JADX INFO: renamed from: b */
    public final Object mo5947b(C2331y c2331y) {
        return c2331y == AbstractC2324r.f8021b ? C2258s.f7872c : super.mo5947b(c2331y);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        C2301o c2301o = (C2301o) obj;
        int i = this.f7986a - c2301o.f7986a;
        return i == 0 ? this.f7987b - c2301o.f7987b : i;
    }

    @Override // p008j$.time.temporal.InterfaceC2320n
    /* JADX INFO: renamed from: e */
    public final InterfaceC2318l mo5950e(InterfaceC2318l interfaceC2318l) {
        if (!InterfaceC2251l.m6048r(interfaceC2318l).equals(C2258s.f7872c)) {
            C2207k.m5933g("Adjustment only supported on ISO date-time");
            return null;
        }
        InterfaceC2318l interfaceC2318lMo5948c = interfaceC2318l.mo5948c(this.f7986a, EnumC2307a.MONTH_OF_YEAR);
        EnumC2307a enumC2307a = EnumC2307a.DAY_OF_MONTH;
        return interfaceC2318lMo5948c.mo5948c(Math.min(interfaceC2318lMo5948c.mo5967l(enumC2307a).f8030d, this.f7987b), enumC2307a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2301o) {
            C2301o c2301o = (C2301o) obj;
            if (this.f7986a == c2301o.f7986a && this.f7987b == c2301o.f7987b) {
                return true;
            }
        }
        return false;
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
            return interfaceC2323q == EnumC2307a.MONTH_OF_YEAR || interfaceC2323q == EnumC2307a.DAY_OF_MONTH;
        }
        return interfaceC2323q != null && interfaceC2323q.mo6172s(this);
    }

    public final int hashCode() {
        return (this.f7986a << 6) + this.f7987b;
    }

    @Override // p008j$.time.temporal.InterfaceC2319m
    /* JADX INFO: renamed from: i */
    public final long mo5953i(InterfaceC2323q interfaceC2323q) {
        int i;
        if (!(interfaceC2323q instanceof EnumC2307a)) {
            return interfaceC2323q.mo6168V(this);
        }
        int i2 = AbstractC2300n.f7984a[((EnumC2307a) interfaceC2323q).ordinal()];
        if (i2 == 1) {
            i = this.f7987b;
        } else {
            if (i2 != 2) {
                throw new C2325s(AbstractC2229c.m5997a("Unsupported field: ", interfaceC2323q));
            }
            i = this.f7986a;
        }
        return i;
    }

    @Override // p008j$.time.temporal.InterfaceC2319m
    /* JADX INFO: renamed from: l */
    public final C2326t mo5967l(InterfaceC2323q interfaceC2323q) {
        int i;
        if (interfaceC2323q == EnumC2307a.MONTH_OF_YEAR) {
            return interfaceC2323q.mo6167N();
        }
        if (interfaceC2323q != EnumC2307a.DAY_OF_MONTH) {
            return super.mo5967l(interfaceC2323q);
        }
        EnumC2299m enumC2299mM6157N = EnumC2299m.m6157N(this.f7986a);
        enumC2299mM6157N.getClass();
        int i2 = AbstractC2298l.f7981a[enumC2299mM6157N.ordinal()];
        if (i2 != 1) {
            i = (i2 == 2 || i2 == 3 || i2 == 4 || i2 == 5) ? 30 : 31;
        } else {
            i = 28;
        }
        return C2326t.m6179g(i, EnumC2299m.m6157N(this.f7986a).m6159K());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(10);
        sb.append("--");
        sb.append(this.f7986a < 10 ? SessionDescription.SUPPORTED_SDP_VERSION : "");
        sb.append(this.f7986a);
        sb.append(this.f7987b < 10 ? "-0" : "-");
        sb.append(this.f7987b);
        return sb.toString();
    }
}
