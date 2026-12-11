package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class dg1 {

    /* JADX INFO: renamed from: d */
    public static final C1545hu f3653d;

    /* JADX INFO: renamed from: e */
    public static final C1545hu f3654e;

    /* JADX INFO: renamed from: f */
    public static final C1545hu f3655f;

    /* JADX INFO: renamed from: g */
    public static final C1545hu f3656g;

    /* JADX INFO: renamed from: h */
    public static final C1545hu f3657h;

    /* JADX INFO: renamed from: a */
    public final C1545hu f3658a;

    /* JADX INFO: renamed from: b */
    public final C1545hu f3659b;

    /* JADX INFO: renamed from: c */
    public final int f3660c;

    static {
        C1545hu.Companion.getClass();
        f3653d = C1331du.m3192c(":status");
        f3654e = C1331du.m3192c(":method");
        f3655f = C1331du.m3192c(":path");
        f3656g = C1331du.m3192c(":scheme");
        f3657h = C1331du.m3192c(":authority");
        C1331du.m3192c(":host");
        C1331du.m3192c(":version");
    }

    public dg1(C1545hu c1545hu, C1545hu c1545hu2) {
        this.f3658a = c1545hu;
        this.f3659b = c1545hu2;
        this.f3660c = c1545hu2.mo3213d() + c1545hu.mo3213d() + 32;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof dg1) {
            dg1 dg1Var = (dg1) obj;
            if (this.f3658a.equals(dg1Var.f3658a) && this.f3659b.equals(dg1Var.f3659b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f3659b.hashCode() + ((this.f3658a.hashCode() + 527) * 31);
    }

    public final String toString() {
        return ba0.m1375n(this.f3658a.m4565s(), ": ", this.f3659b.m4565s());
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public dg1(String str, String str2) {
        this(C1331du.m3192c(str), C1331du.m3192c(str2));
        C1545hu.Companion.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public dg1(C1545hu c1545hu, String str) {
        this(c1545hu, C1331du.m3192c(str));
        C1545hu.Companion.getClass();
    }
}
