package p000;

/* JADX INFO: renamed from: xk */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C3006xk extends uc0 {

    /* JADX INFO: renamed from: a */
    public final int f19031a;

    /* JADX INFO: renamed from: b */
    public final String f19032b;

    /* JADX INFO: renamed from: c */
    public final String f19033c;

    /* JADX INFO: renamed from: d */
    public final boolean f19034d;

    public C3006xk(boolean z, String str, int i, String str2) {
        this.f19031a = i;
        this.f19032b = str;
        this.f19033c = str2;
        this.f19034d = z;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof uc0) {
            C3006xk c3006xk = (C3006xk) ((uc0) obj);
            if (this.f19031a == c3006xk.f19031a && this.f19032b.equals(c3006xk.f19032b) && this.f19033c.equals(c3006xk.f19033c) && this.f19034d == c3006xk.f19034d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (this.f19034d ? 1231 : 1237) ^ ((((((this.f19031a ^ 1000003) * 1000003) ^ this.f19032b.hashCode()) * 1000003) ^ this.f19033c.hashCode()) * 1000003);
    }

    public final String toString() {
        return "OperatingSystem{platform=" + this.f19031a + ", version=" + this.f19032b + ", buildVersion=" + this.f19033c + ", jailbroken=" + this.f19034d + "}";
    }
}
