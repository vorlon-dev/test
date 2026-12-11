package p000;

/* JADX INFO: renamed from: rl */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C2750rl {

    /* JADX INFO: renamed from: a */
    public final long f14858a;

    /* JADX INFO: renamed from: b */
    public final C1393em f14859b;

    /* JADX INFO: renamed from: c */
    public final C0527cl f14860c;

    public C2750rl(long j, C1393em c1393em, C0527cl c0527cl) {
        this.f14858a = j;
        this.f14859b = c1393em;
        this.f14860c = c0527cl;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C2750rl)) {
            return false;
        }
        C2750rl c2750rl = (C2750rl) obj;
        return this.f14858a == c2750rl.f14858a && this.f14859b.equals(c2750rl.f14859b) && this.f14860c.equals(c2750rl.f14860c);
    }

    public final int hashCode() {
        long j = this.f14858a;
        return this.f14860c.hashCode() ^ ((((((int) ((j >>> 32) ^ j)) ^ 1000003) * 1000003) ^ this.f14859b.hashCode()) * 1000003);
    }

    public final String toString() {
        return "PersistedEvent{id=" + this.f14858a + ", transportContext=" + this.f14859b + ", event=" + this.f14860c + "}";
    }
}
