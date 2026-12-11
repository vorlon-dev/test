package p000;

/* JADX INFO: renamed from: ok */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C2612ok extends mc0 {

    /* JADX INFO: renamed from: a */
    public final String f11880a;

    /* JADX INFO: renamed from: b */
    public final int f11881b;

    /* JADX INFO: renamed from: c */
    public final int f11882c;

    /* JADX INFO: renamed from: d */
    public final boolean f11883d;

    public C2612ok(String str, int i, int i2, boolean z) {
        this.f11880a = str;
        this.f11881b = i;
        this.f11882c = i2;
        this.f11883d = z;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof mc0) {
            C2612ok c2612ok = (C2612ok) ((mc0) obj);
            if (this.f11880a.equals(c2612ok.f11880a) && this.f11881b == c2612ok.f11881b && this.f11882c == c2612ok.f11882c && this.f11883d == c2612ok.f11883d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (this.f11883d ? 1231 : 1237) ^ ((((((this.f11880a.hashCode() ^ 1000003) * 1000003) ^ this.f11881b) * 1000003) ^ this.f11882c) * 1000003);
    }

    public final String toString() {
        return "ProcessDetails{processName=" + this.f11880a + ", pid=" + this.f11881b + ", importance=" + this.f11882c + ", defaultProcess=" + this.f11883d + "}";
    }
}
