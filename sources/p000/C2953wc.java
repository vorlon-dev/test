package p000;

/* JADX INFO: renamed from: wc */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2953wc {

    /* JADX INFO: renamed from: a */
    public final String f18220a;

    /* JADX INFO: renamed from: b */
    public final boolean f18221b;

    /* JADX INFO: renamed from: c */
    public final boolean f18222c;

    public C2953wc(String str, boolean z, boolean z2) {
        this.f18220a = str;
        this.f18221b = z;
        this.f18222c = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2953wc)) {
            return false;
        }
        C2953wc c2953wc = (C2953wc) obj;
        return nz1.m7903b(this.f18220a, c2953wc.f18220a) && this.f18221b == c2953wc.f18221b && this.f18222c == c2953wc.f18222c;
    }

    public final int hashCode() {
        String str = this.f18220a;
        return Boolean.hashCode(this.f18222c) + n32.m7626b((str == null ? 0 : str.hashCode()) * 31, 31, this.f18221b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AppIdResolution(appId=");
        sb.append(this.f18220a);
        sb.append(", forceCreateUser=");
        sb.append(this.f18221b);
        sb.append(", failed=");
        return n32.m7637m(sb, this.f18222c, ')');
    }
}
