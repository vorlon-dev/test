package p000;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class r21 extends h61 {

    /* JADX INFO: renamed from: b */
    public final long f14528b;

    /* JADX INFO: renamed from: c */
    public final boolean f14529c;

    /* JADX INFO: renamed from: d */
    public long f14530d;

    public r21(h44 h44Var, long j, boolean z) {
        super(h44Var);
        this.f14528b = j;
        this.f14529c = z;
    }

    @Override // p000.h61, p000.h44
    /* JADX INFO: renamed from: u */
    public final long mo4419u(long j, C2714qs c2714qs) throws IOException {
        c2714qs.getClass();
        long j2 = this.f14530d;
        long j3 = this.f14528b;
        if (j2 > j3) {
            j = 0;
        } else if (this.f14529c) {
            long j4 = j3 - j2;
            if (j4 == 0) {
                return -1L;
            }
            j = Math.min(j, j4);
        }
        long jMo4419u = this.f6387a.mo4419u(j, c2714qs);
        if (jMo4419u != -1) {
            this.f14530d += jMo4419u;
        }
        long j5 = this.f14530d;
        if ((j5 >= j3 || jMo4419u != -1) && j5 <= j3) {
            return jMo4419u;
        }
        if (jMo4419u > 0 && j5 > j3) {
            long j6 = c2714qs.f14365b - (j5 - j3);
            C2714qs c2714qs2 = new C2714qs();
            c2714qs2.mo6861h(c2714qs);
            c2714qs.mo3071v(j6, c2714qs2);
            c2714qs2.m9343i();
        }
        StringBuilder sbM7640p = n32.m7640p(j3, "expected ", " bytes but got ");
        sbM7640p.append(this.f14530d);
        throw new IOException(sbM7640p.toString());
    }
}
