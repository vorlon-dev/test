package p000;

import java.util.Set;

/* JADX INFO: renamed from: xl */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C3007xl {

    /* JADX INFO: renamed from: a */
    public final long f19043a;

    /* JADX INFO: renamed from: b */
    public final long f19044b;

    /* JADX INFO: renamed from: c */
    public final Set f19045c;

    public C3007xl(long j, long j2, Set set) {
        this.f19043a = j;
        this.f19044b = j2;
        this.f19045c = set;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C3007xl) {
            C3007xl c3007xl = (C3007xl) obj;
            if (this.f19043a == c3007xl.f19043a && this.f19044b == c3007xl.f19044b && this.f19045c.equals(c3007xl.f19045c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        long j = this.f19043a;
        int i = (((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003;
        long j2 = this.f19044b;
        return this.f19045c.hashCode() ^ ((i ^ ((int) ((j2 >>> 32) ^ j2))) * 1000003);
    }

    public final String toString() {
        return "ConfigValue{delta=" + this.f19043a + ", maxAllowedDelay=" + this.f19044b + ", flags=" + this.f19045c + "}";
    }
}
