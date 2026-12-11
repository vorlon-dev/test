package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ya0 {

    /* JADX INFO: renamed from: a */
    public final String f19547a;

    /* JADX INFO: renamed from: b */
    public final Long f19548b;

    /* JADX INFO: renamed from: c */
    public final long f19549c;

    public ya0(String str, Long l, long j) {
        str.getClass();
        this.f19547a = str;
        this.f19548b = l;
        this.f19549c = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ya0)) {
            return false;
        }
        ya0 ya0Var = (ya0) obj;
        return this.f19547a.equals(ya0Var.f19547a) && nz1.m7903b(this.f19548b, ya0Var.f19548b) && this.f19549c == ya0Var.f19549c;
    }

    public final int hashCode() {
        int iHashCode = this.f19547a.hashCode() * 31;
        Long l = this.f19548b;
        return Long.hashCode(this.f19549c) + ((iHashCode + (l == null ? 0 : l.hashCode())) * 31);
    }

    public final String toString() {
        return "CrashDirEntry(name=" + this.f19547a + ", lastModifiedMs=" + this.f19548b + ", lengthBytes=" + this.f19549c + ')';
    }
}
