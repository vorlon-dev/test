package p000;

import java.io.File;

/* JADX INFO: renamed from: nj */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C2566nj {

    /* JADX INFO: renamed from: a */
    public final C2525mj f11181a;

    /* JADX INFO: renamed from: b */
    public final String f11182b;

    /* JADX INFO: renamed from: c */
    public final File f11183c;

    public C2566nj(C2525mj c2525mj, String str, File file) {
        this.f11181a = c2525mj;
        if (str == null) {
            C0522cg.m1954n("Null sessionId");
            throw null;
        }
        this.f11182b = str;
        this.f11183c = file;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C2566nj)) {
            return false;
        }
        C2566nj c2566nj = (C2566nj) obj;
        return this.f11181a.equals(c2566nj.f11181a) && this.f11182b.equals(c2566nj.f11182b) && this.f11183c.equals(c2566nj.f11183c);
    }

    public final int hashCode() {
        return this.f11183c.hashCode() ^ ((((this.f11181a.hashCode() ^ 1000003) * 1000003) ^ this.f11182b.hashCode()) * 1000003);
    }

    public final String toString() {
        return "CrashlyticsReportWithSessionId{report=" + this.f11181a + ", sessionId=" + this.f11182b + ", reportFile=" + this.f11183c + "}";
    }
}
