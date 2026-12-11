package p000;

/* JADX INFO: renamed from: bk */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C0482bk extends fc0 {

    /* JADX INFO: renamed from: a */
    public final int f1584a;

    /* JADX INFO: renamed from: b */
    public final String f1585b;

    /* JADX INFO: renamed from: c */
    public final int f1586c;

    /* JADX INFO: renamed from: d */
    public final long f1587d;

    /* JADX INFO: renamed from: e */
    public final long f1588e;

    /* JADX INFO: renamed from: f */
    public final boolean f1589f;

    /* JADX INFO: renamed from: g */
    public final int f1590g;

    /* JADX INFO: renamed from: h */
    public final String f1591h;

    /* JADX INFO: renamed from: i */
    public final String f1592i;

    public C0482bk(int i, String str, int i2, long j, long j2, boolean z, int i3, String str2, String str3) {
        this.f1584a = i;
        this.f1585b = str;
        this.f1586c = i2;
        this.f1587d = j;
        this.f1588e = j2;
        this.f1589f = z;
        this.f1590g = i3;
        this.f1591h = str2;
        this.f1592i = str3;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof fc0) {
            C0482bk c0482bk = (C0482bk) ((fc0) obj);
            if (this.f1584a == c0482bk.f1584a && this.f1585b.equals(c0482bk.f1585b) && this.f1586c == c0482bk.f1586c && this.f1587d == c0482bk.f1587d && this.f1588e == c0482bk.f1588e && this.f1589f == c0482bk.f1589f && this.f1590g == c0482bk.f1590g && this.f1591h.equals(c0482bk.f1591h) && this.f1592i.equals(c0482bk.f1592i)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (((((this.f1584a ^ 1000003) * 1000003) ^ this.f1585b.hashCode()) * 1000003) ^ this.f1586c) * 1000003;
        long j = this.f1587d;
        int i = (iHashCode ^ ((int) (j ^ (j >>> 32)))) * 1000003;
        long j2 = this.f1588e;
        return this.f1592i.hashCode() ^ ((((((((i ^ ((int) (j2 ^ (j2 >>> 32)))) * 1000003) ^ (this.f1589f ? 1231 : 1237)) * 1000003) ^ this.f1590g) * 1000003) ^ this.f1591h.hashCode()) * 1000003);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Device{arch=");
        sb.append(this.f1584a);
        sb.append(", model=");
        sb.append(this.f1585b);
        sb.append(", cores=");
        sb.append(this.f1586c);
        sb.append(", ram=");
        sb.append(this.f1587d);
        sb.append(", diskSpace=");
        sb.append(this.f1588e);
        sb.append(", simulator=");
        sb.append(this.f1589f);
        sb.append(", state=");
        sb.append(this.f1590g);
        sb.append(", manufacturer=");
        sb.append(this.f1591h);
        sb.append(", modelClass=");
        return vc4.m10665r(sb, this.f1592i, "}");
    }
}
