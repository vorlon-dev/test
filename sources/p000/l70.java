package p000;

import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class l70 {
    public static final j70 Companion = new j70();

    /* JADX INFO: renamed from: i */
    public static final l70 f9704i = new l70(1, false, false, false, false, -1, -1, pr0.f13592a);

    /* JADX INFO: renamed from: a */
    public final int f9705a;

    /* JADX INFO: renamed from: b */
    public final boolean f9706b;

    /* JADX INFO: renamed from: c */
    public final boolean f9707c;

    /* JADX INFO: renamed from: d */
    public final boolean f9708d;

    /* JADX INFO: renamed from: e */
    public final boolean f9709e;

    /* JADX INFO: renamed from: f */
    public final long f9710f;

    /* JADX INFO: renamed from: g */
    public final long f9711g;

    /* JADX INFO: renamed from: h */
    public final Set f9712h;

    public l70(int i, boolean z, boolean z2, boolean z3, boolean z4, long j, long j2, Set set) {
        if (i == 0) {
            throw null;
        }
        set.getClass();
        this.f9705a = i;
        this.f9706b = z;
        this.f9707c = z2;
        this.f9708d = z3;
        this.f9709e = z4;
        this.f9710f = j;
        this.f9711g = j2;
        this.f9712h = set;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !l70.class.equals(obj.getClass())) {
            return false;
        }
        l70 l70Var = (l70) obj;
        if (this.f9706b == l70Var.f9706b && this.f9707c == l70Var.f9707c && this.f9708d == l70Var.f9708d && this.f9709e == l70Var.f9709e && this.f9710f == l70Var.f9710f && this.f9711g == l70Var.f9711g && this.f9705a == l70Var.f9705a) {
            return nz1.m7903b(this.f9712h, l70Var.f9712h);
        }
        return false;
    }

    public final int hashCode() {
        int iM1357C = ((((((((ba0.m1357C(this.f9705a) * 31) + (this.f9706b ? 1 : 0)) * 31) + (this.f9707c ? 1 : 0)) * 31) + (this.f9708d ? 1 : 0)) * 31) + (this.f9709e ? 1 : 0)) * 31;
        long j = this.f9710f;
        int i = (iM1357C + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.f9711g;
        return this.f9712h.hashCode() + ((i + ((int) (j2 ^ (j2 >>> 32)))) * 31);
    }
}
