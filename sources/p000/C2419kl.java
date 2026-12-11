package p000;

/* JADX INFO: renamed from: kl */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C2419kl {

    /* JADX INFO: renamed from: a */
    public final String f9322a;

    /* JADX INFO: renamed from: b */
    public final long f9323b;

    /* JADX INFO: renamed from: c */
    public final long f9324c;

    public C2419kl(String str, long j, long j2) {
        this.f9322a = str;
        this.f9323b = j;
        this.f9324c = j2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C2419kl) {
            C2419kl c2419kl = (C2419kl) obj;
            if (this.f9322a.equals(c2419kl.f9322a) && this.f9323b == c2419kl.f9323b && this.f9324c == c2419kl.f9324c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (this.f9322a.hashCode() ^ 1000003) * 1000003;
        long j = this.f9323b;
        long j2 = this.f9324c;
        return ((int) (j2 ^ (j2 >>> 32))) ^ ((iHashCode ^ ((int) (j ^ (j >>> 32)))) * 1000003);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("InstallationTokenResult{token=");
        sb.append(this.f9322a);
        sb.append(", tokenExpirationTimestamp=");
        sb.append(this.f9323b);
        sb.append(", tokenCreationTimestamp=");
        return n32.m7635k(sb, this.f9324c, "}");
    }
}
