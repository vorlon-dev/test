package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class g40 {

    /* JADX INFO: renamed from: a */
    public final Object f5600a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC2674pv f5601b;

    /* JADX INFO: renamed from: c */
    public final da1 f5602c;

    /* JADX INFO: renamed from: d */
    public final Object f5603d;

    /* JADX INFO: renamed from: e */
    public final Throwable f5604e;

    public /* synthetic */ g40(Object obj, InterfaceC2674pv interfaceC2674pv, da1 da1Var, Throwable th, int i) {
        this(obj, (i & 2) != 0 ? null : interfaceC2674pv, (i & 4) != 0 ? null : da1Var, (Object) null, (i & 16) != 0 ? null : th);
    }

    /* JADX INFO: renamed from: a */
    public static g40 m4044a(g40 g40Var, InterfaceC2674pv interfaceC2674pv, Throwable th, int i) {
        Object obj = g40Var.f5600a;
        if ((i & 2) != 0) {
            interfaceC2674pv = g40Var.f5601b;
        }
        InterfaceC2674pv interfaceC2674pv2 = interfaceC2674pv;
        da1 da1Var = g40Var.f5602c;
        Object obj2 = g40Var.f5603d;
        if ((i & 16) != 0) {
            th = g40Var.f5604e;
        }
        return new g40(obj, interfaceC2674pv2, da1Var, obj2, th);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g40)) {
            return false;
        }
        g40 g40Var = (g40) obj;
        return nz1.m7903b(this.f5600a, g40Var.f5600a) && nz1.m7903b(this.f5601b, g40Var.f5601b) && nz1.m7903b(this.f5602c, g40Var.f5602c) && nz1.m7903b(this.f5603d, g40Var.f5603d) && nz1.m7903b(this.f5604e, g40Var.f5604e);
    }

    public final int hashCode() {
        Object obj = this.f5600a;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        InterfaceC2674pv interfaceC2674pv = this.f5601b;
        int iHashCode2 = (iHashCode + (interfaceC2674pv == null ? 0 : interfaceC2674pv.hashCode())) * 31;
        da1 da1Var = this.f5602c;
        int iHashCode3 = (iHashCode2 + (da1Var == null ? 0 : da1Var.hashCode())) * 31;
        Object obj2 = this.f5603d;
        int iHashCode4 = (iHashCode3 + (obj2 == null ? 0 : obj2.hashCode())) * 31;
        Throwable th = this.f5604e;
        return iHashCode4 + (th != null ? th.hashCode() : 0);
    }

    public final String toString() {
        return "CompletedContinuation(result=" + this.f5600a + ", cancelHandler=" + this.f5601b + ", onCancellation=" + this.f5602c + ", idempotentResume=" + this.f5603d + ", cancelCause=" + this.f5604e + ')';
    }

    public g40(Object obj, InterfaceC2674pv interfaceC2674pv, da1 da1Var, Object obj2, Throwable th) {
        this.f5600a = obj;
        this.f5601b = interfaceC2674pv;
        this.f5602c = da1Var;
        this.f5603d = obj2;
        this.f5604e = th;
    }
}
