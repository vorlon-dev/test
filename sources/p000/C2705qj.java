package p000;

/* JADX INFO: renamed from: qj */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C2705qj extends wb0 {

    /* JADX INFO: renamed from: a */
    public final String f14185a;

    /* JADX INFO: renamed from: b */
    public final String f14186b;

    /* JADX INFO: renamed from: c */
    public final String f14187c;

    public C2705qj(String str, String str2, String str3) {
        this.f14185a = str;
        this.f14186b = str2;
        this.f14187c = str3;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof wb0) {
            C2705qj c2705qj = (C2705qj) ((wb0) obj);
            if (this.f14185a.equals(c2705qj.f14185a) && this.f14186b.equals(c2705qj.f14186b) && this.f14187c.equals(c2705qj.f14187c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f14187c.hashCode() ^ ((((this.f14185a.hashCode() ^ 1000003) * 1000003) ^ this.f14186b.hashCode()) * 1000003);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BuildIdMappingForArch{arch=");
        sb.append(this.f14185a);
        sb.append(", libraryName=");
        sb.append(this.f14186b);
        sb.append(", buildId=");
        return vc4.m10665r(sb, this.f14187c, "}");
    }
}
