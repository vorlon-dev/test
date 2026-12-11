package p008j$.time.format;

import p008j$.time.C2331y;
import p008j$.time.ZoneId;
import p008j$.time.chrono.InterfaceC2232b;
import p008j$.time.chrono.InterfaceC2251l;
import p008j$.time.temporal.AbstractC2324r;
import p008j$.time.temporal.C2326t;
import p008j$.time.temporal.InterfaceC2319m;
import p008j$.time.temporal.InterfaceC2323q;

/* JADX INFO: renamed from: j$.time.format.q */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes2.dex */
public final class C2285q implements InterfaceC2319m {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC2232b f7944a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC2319m f7945b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC2251l f7946c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ ZoneId f7947d;

    public C2285q(InterfaceC2232b interfaceC2232b, InterfaceC2319m interfaceC2319m, InterfaceC2251l interfaceC2251l, ZoneId zoneId) {
        this.f7944a = interfaceC2232b;
        this.f7945b = interfaceC2319m;
        this.f7946c = interfaceC2251l;
        this.f7947d = zoneId;
    }

    @Override // p008j$.time.temporal.InterfaceC2319m
    /* JADX INFO: renamed from: b */
    public final Object mo5947b(C2331y c2331y) {
        if (c2331y == AbstractC2324r.f8021b) {
            return this.f7946c;
        }
        if (c2331y == AbstractC2324r.f8020a) {
            return this.f7947d;
        }
        return c2331y == AbstractC2324r.f8022c ? this.f7945b.mo5947b(c2331y) : c2331y.m6196k(this);
    }

    @Override // p008j$.time.temporal.InterfaceC2319m
    /* JADX INFO: renamed from: h */
    public final boolean mo5952h(InterfaceC2323q interfaceC2323q) {
        InterfaceC2232b interfaceC2232b = this.f7944a;
        return (interfaceC2232b == null || !interfaceC2323q.isDateBased()) ? this.f7945b.mo5952h(interfaceC2323q) : interfaceC2232b.mo5952h(interfaceC2323q);
    }

    @Override // p008j$.time.temporal.InterfaceC2319m
    /* JADX INFO: renamed from: i */
    public final long mo5953i(InterfaceC2323q interfaceC2323q) {
        InterfaceC2232b interfaceC2232b = this.f7944a;
        return (interfaceC2232b == null || !interfaceC2323q.isDateBased()) ? this.f7945b.mo5953i(interfaceC2323q) : interfaceC2232b.mo5953i(interfaceC2323q);
    }

    @Override // p008j$.time.temporal.InterfaceC2319m
    /* JADX INFO: renamed from: l */
    public final C2326t mo5967l(InterfaceC2323q interfaceC2323q) {
        InterfaceC2232b interfaceC2232b = this.f7944a;
        return (interfaceC2232b == null || !interfaceC2323q.isDateBased()) ? this.f7945b.mo5967l(interfaceC2323q) : interfaceC2232b.mo5967l(interfaceC2323q);
    }

    public final String toString() {
        String str;
        String str2 = "";
        InterfaceC2251l interfaceC2251l = this.f7946c;
        if (interfaceC2251l != null) {
            str = " with chronology " + interfaceC2251l;
        } else {
            str = "";
        }
        ZoneId zoneId = this.f7947d;
        if (zoneId != null) {
            str2 = " with zone " + zoneId;
        }
        return this.f7945b + str + str2;
    }
}
