package p000;

/* JADX INFO: renamed from: yi */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C3048yi {

    /* JADX INFO: renamed from: a */
    public int f19689a;

    /* JADX INFO: renamed from: b */
    public int f19690b;

    /* JADX INFO: renamed from: c */
    public float f19691c;

    /* JADX INFO: renamed from: d */
    public float f19692d;

    /* JADX INFO: renamed from: e */
    public long f19693e;

    /* JADX INFO: renamed from: f */
    public long f19694f;

    /* JADX INFO: renamed from: g */
    public long f19695g;

    /* JADX INFO: renamed from: h */
    public float f19696h;

    /* JADX INFO: renamed from: i */
    public int f19697i;

    /* JADX INFO: renamed from: a */
    public final float m11628a(long j) {
        long j2 = this.f19693e;
        if (j < j2) {
            return 0.0f;
        }
        long j3 = this.f19695g;
        if (j3 < 0 || j < j3) {
            return q82.m9161b((j - j2) / this.f19689a, 0.0f, 1.0f) * 0.5f;
        }
        float f = this.f19696h;
        return (q82.m9161b((j - j3) / this.f19697i, 0.0f, 1.0f) * f) + (1.0f - f);
    }
}
