package p000;

import java.util.Random;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class uu0 {

    /* JADX INFO: renamed from: a */
    public Random f17205a;

    /* JADX INFO: renamed from: b */
    public long f17206b;

    /* JADX INFO: renamed from: c */
    public double f17207c;

    /* JADX INFO: renamed from: d */
    public double f17208d;

    /* JADX INFO: renamed from: e */
    public long f17209e;

    /* JADX INFO: renamed from: a */
    public final long m10439a() {
        long j = this.f17209e;
        double d = j;
        this.f17209e = Math.min((long) (this.f17207c * d), this.f17206b);
        double d2 = this.f17208d;
        double d3 = (-d2) * d;
        double d4 = d2 * d;
        jd1.m6441n(d4 >= d3);
        return j + ((long) ((this.f17205a.nextDouble() * (d4 - d3)) + d3));
    }
}
