package p000;

/* JADX INFO: renamed from: i9 */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1561i9 implements InterfaceC2513m9 {

    /* JADX INFO: renamed from: a */
    public final long f7053a;

    /* JADX INFO: renamed from: b */
    public final long f7054b;

    /* JADX INFO: renamed from: c */
    public final boolean f7055c;

    public C1561i9(long j, long j2, boolean z) {
        this.f7053a = j;
        this.f7054b = j2;
        this.f7055c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1561i9)) {
            return false;
        }
        C1561i9 c1561i9 = (C1561i9) obj;
        return this.f7053a == c1561i9.f7053a && this.f7054b == c1561i9.f7054b && this.f7055c == c1561i9.f7055c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f7055c) + ((Long.hashCode(this.f7054b) + (Long.hashCode(this.f7053a) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Deduped(durationMs=");
        sb.append(this.f7053a);
        sb.append(", sinceLastReportMs=");
        sb.append(this.f7054b);
        sb.append(", inForeground=");
        return n32.m7637m(sb, this.f7055c, ')');
    }
}
