package p000;

/* JADX INFO: renamed from: zl */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C3096zl {

    /* JADX INFO: renamed from: a */
    public final C0039am f20604a;

    /* JADX INFO: renamed from: b */
    public final C0528cm f20605b;

    /* JADX INFO: renamed from: c */
    public final C0484bm f20606c;

    public C3096zl(C0039am c0039am, C0528cm c0528cm, C0484bm c0484bm) {
        this.f20604a = c0039am;
        this.f20605b = c0528cm;
        this.f20606c = c0484bm;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C3096zl)) {
            return false;
        }
        C3096zl c3096zl = (C3096zl) obj;
        return this.f20604a.equals(c3096zl.f20604a) && this.f20605b.equals(c3096zl.f20605b) && this.f20606c.equals(c3096zl.f20606c);
    }

    public final int hashCode() {
        return this.f20606c.hashCode() ^ ((((this.f20604a.hashCode() ^ 1000003) * 1000003) ^ this.f20605b.hashCode()) * 1000003);
    }

    public final String toString() {
        return "StaticSessionData{appData=" + this.f20604a + ", osData=" + this.f20605b + ", deviceData=" + this.f20606c + "}";
    }
}
