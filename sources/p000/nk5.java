package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class nk5 {

    /* JADX INFO: renamed from: a */
    public final String f11234a;

    /* JADX INFO: renamed from: b */
    public final String f11235b;

    /* JADX INFO: renamed from: c */
    public final long f11236c;

    /* JADX INFO: renamed from: d */
    public final long f11237d;

    /* JADX INFO: renamed from: e */
    public final long f11238e;

    /* JADX INFO: renamed from: f */
    public final long f11239f;

    /* JADX INFO: renamed from: g */
    public final long f11240g;

    /* JADX INFO: renamed from: h */
    public final Long f11241h;

    /* JADX INFO: renamed from: i */
    public final Long f11242i;

    /* JADX INFO: renamed from: j */
    public final Long f11243j;

    /* JADX INFO: renamed from: k */
    public final Boolean f11244k;

    public nk5(String str, String str2, long j, long j2, long j3, long j4, long j5, Long l, Long l2, Long l3, Boolean bool) {
        lh0.m7225h(str);
        lh0.m7225h(str2);
        lh0.m7223f(j >= 0);
        lh0.m7223f(j2 >= 0);
        lh0.m7223f(j3 >= 0);
        lh0.m7223f(j5 >= 0);
        this.f11234a = str;
        this.f11235b = str2;
        this.f11236c = j;
        this.f11237d = j2;
        this.f11238e = j3;
        this.f11239f = j4;
        this.f11240g = j5;
        this.f11241h = l;
        this.f11242i = l2;
        this.f11243j = l3;
        this.f11244k = bool;
    }

    /* JADX INFO: renamed from: a */
    public final nk5 m7790a(long j) {
        return new nk5(this.f11234a, this.f11235b, this.f11236c, this.f11237d, this.f11238e, j, this.f11240g, this.f11241h, this.f11242i, this.f11243j, this.f11244k);
    }

    /* JADX INFO: renamed from: b */
    public final nk5 m7791b(Long l, Long l2, Boolean bool) {
        return new nk5(this.f11234a, this.f11235b, this.f11236c, this.f11237d, this.f11238e, this.f11239f, this.f11240g, this.f11241h, l, l2, bool);
    }
}
