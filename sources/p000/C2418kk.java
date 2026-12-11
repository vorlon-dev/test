package p000;

import java.util.List;

/* JADX INFO: renamed from: kk */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C2418kk extends kc0 {

    /* JADX INFO: renamed from: a */
    public final String f9300a;

    /* JADX INFO: renamed from: b */
    public final int f9301b;

    /* JADX INFO: renamed from: c */
    public final List f9302c;

    public C2418kk(String str, int i, List list) {
        this.f9300a = str;
        this.f9301b = i;
        this.f9302c = list;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof kc0) {
            C2418kk c2418kk = (C2418kk) ((kc0) obj);
            if (this.f9300a.equals(c2418kk.f9300a) && this.f9301b == c2418kk.f9301b && this.f9302c.equals(c2418kk.f9302c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f9302c.hashCode() ^ ((((this.f9300a.hashCode() ^ 1000003) * 1000003) ^ this.f9301b) * 1000003);
    }

    public final String toString() {
        return "Thread{name=" + this.f9300a + ", importance=" + this.f9301b + ", frames=" + this.f9302c + "}";
    }
}
