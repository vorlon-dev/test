package p008j$.time;

import androidx.media3.common.C0104C;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Objects;
import p008j$.time.temporal.AbstractC2324r;
import p008j$.time.temporal.C2326t;
import p008j$.time.temporal.ChronoUnit;
import p008j$.time.temporal.EnumC2307a;
import p008j$.time.temporal.InterfaceC2318l;
import p008j$.time.temporal.InterfaceC2320n;
import p008j$.time.temporal.InterfaceC2323q;
import p008j$.time.temporal.TemporalUnit;

/* JADX INFO: renamed from: j$.time.q */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes2.dex */
public final class C2303q implements InterfaceC2318l, InterfaceC2320n, Comparable, Serializable {

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ int f7989c = 0;
    private static final long serialVersionUID = 7264499704384272492L;

    /* JADX INFO: renamed from: a */
    public final C2297k f7990a;

    /* JADX INFO: renamed from: b */
    public final ZoneOffset f7991b;

    static {
        C2297k c2297k = C2297k.f7973e;
        ZoneOffset zoneOffset = ZoneOffset.f7819g;
        c2297k.getClass();
        new C2303q(c2297k, zoneOffset);
        C2297k c2297k2 = C2297k.f7974f;
        ZoneOffset zoneOffset2 = ZoneOffset.f7818f;
        c2297k2.getClass();
        new C2303q(c2297k2, zoneOffset2);
    }

    public C2303q(C2297k c2297k, ZoneOffset zoneOffset) {
        Objects.requireNonNull(c2297k, "time");
        this.f7990a = c2297k;
        Objects.requireNonNull(zoneOffset, "offset");
        this.f7991b = zoneOffset;
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    private Object writeReplace() {
        return new C2305s((byte) 9, this);
    }

    /* JADX INFO: renamed from: F */
    public final C2303q m6161F(C2297k c2297k, ZoneOffset zoneOffset) {
        return (this.f7990a == c2297k && this.f7991b.equals(zoneOffset)) ? this : new C2303q(c2297k, zoneOffset);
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
        if (c2331y == AbstractC2324r.f8023d || c2331y == AbstractC2324r.f8024e) {
            return this.f7991b;
        }
        if (((c2331y == AbstractC2324r.f8020a) || (c2331y == AbstractC2324r.f8021b)) || c2331y == AbstractC2324r.f8025f) {
            return null;
        }
        if (c2331y == AbstractC2324r.f8026g) {
            return this.f7990a;
        }
        return c2331y == AbstractC2324r.f8022c ? ChronoUnit.NANOS : c2331y.m6196k(this);
    }

    @Override // p008j$.time.temporal.InterfaceC2318l
    /* JADX INFO: renamed from: c */
    public final InterfaceC2318l mo5948c(long j, InterfaceC2323q interfaceC2323q) {
        if (!(interfaceC2323q instanceof EnumC2307a)) {
            return (C2303q) interfaceC2323q.mo6169b0(this, j);
        }
        EnumC2307a enumC2307a = EnumC2307a.OFFSET_SECONDS;
        C2297k c2297k = this.f7990a;
        if (interfaceC2323q != enumC2307a) {
            return m6161F(c2297k.mo5948c(j, interfaceC2323q), this.f7991b);
        }
        EnumC2307a enumC2307a2 = (EnumC2307a) interfaceC2323q;
        return m6161F(c2297k, ZoneOffset.m5981f0(enumC2307a2.f8004b.m6180a(j, enumC2307a2)));
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        C2303q c2303q = (C2303q) obj;
        boolean zEquals = this.f7991b.equals(c2303q.f7991b);
        C2297k c2297k = this.f7990a;
        if (zEquals) {
            return c2297k.compareTo(c2303q.f7990a);
        }
        int iCompare = Long.compare(c2297k.m6151j0() - (((long) this.f7991b.f7820b) * C0104C.NANOS_PER_SECOND), c2303q.f7990a.m6151j0() - (((long) c2303q.f7991b.f7820b) * C0104C.NANOS_PER_SECOND));
        return iCompare == 0 ? this.f7990a.compareTo(c2303q.f7990a) : iCompare;
    }

    @Override // p008j$.time.temporal.InterfaceC2320n
    /* JADX INFO: renamed from: e */
    public final InterfaceC2318l mo5950e(InterfaceC2318l interfaceC2318l) {
        return interfaceC2318l.mo5948c(this.f7990a.m6151j0(), EnumC2307a.NANO_OF_DAY).mo5948c(this.f7991b.f7820b, EnumC2307a.OFFSET_SECONDS);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2303q) {
            C2303q c2303q = (C2303q) obj;
            if (this.f7990a.equals(c2303q.f7990a) && this.f7991b.equals(c2303q.f7991b)) {
                return true;
            }
        }
        return false;
    }

    @Override // p008j$.time.temporal.InterfaceC2319m
    /* JADX INFO: renamed from: h */
    public final boolean mo5952h(InterfaceC2323q interfaceC2323q) {
        if (interfaceC2323q instanceof EnumC2307a) {
            return ((EnumC2307a) interfaceC2323q).m6171e0() || interfaceC2323q == EnumC2307a.OFFSET_SECONDS;
        }
        return interfaceC2323q != null && interfaceC2323q.mo6172s(this);
    }

    public final int hashCode() {
        return this.f7991b.f7820b ^ this.f7990a.hashCode();
    }

    @Override // p008j$.time.temporal.InterfaceC2319m
    /* JADX INFO: renamed from: i */
    public final long mo5953i(InterfaceC2323q interfaceC2323q) {
        if (interfaceC2323q instanceof EnumC2307a) {
            return interfaceC2323q == EnumC2307a.OFFSET_SECONDS ? this.f7991b.f7820b : this.f7990a.mo5953i(interfaceC2323q);
        }
        return interfaceC2323q.mo6168V(this);
    }

    @Override // p008j$.time.temporal.InterfaceC2318l
    /* JADX INFO: renamed from: k */
    public final InterfaceC2318l mo5994m(C2294h c2294h) {
        return (C2303q) c2294h.mo5950e(this);
    }

    @Override // p008j$.time.temporal.InterfaceC2319m
    /* JADX INFO: renamed from: l */
    public final C2326t mo5967l(InterfaceC2323q interfaceC2323q) {
        if (interfaceC2323q instanceof EnumC2307a) {
            return interfaceC2323q == EnumC2307a.OFFSET_SECONDS ? ((EnumC2307a) interfaceC2323q).f8004b : this.f7990a.mo5967l(interfaceC2323q);
        }
        return interfaceC2323q.mo6166F(this);
    }

    @Override // p008j$.time.temporal.InterfaceC2318l
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public final C2303q mo5949d(long j, TemporalUnit temporalUnit) {
        return temporalUnit instanceof ChronoUnit ? m6161F(this.f7990a.mo5949d(j, temporalUnit), this.f7991b) : (C2303q) temporalUnit.mo6165s(this, j);
    }

    public final String toString() {
        return this.f7990a.toString() + this.f7991b.f7821c;
    }
}
