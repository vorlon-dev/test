package p000;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class e73 {

    /* JADX INFO: renamed from: b */
    public final int f4134b;

    /* JADX INFO: renamed from: c */
    public int f4135c;

    /* JADX INFO: renamed from: d */
    public int f4136d;

    /* JADX INFO: renamed from: e */
    public final g23 f4137e;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ u96 f4139g;

    /* JADX INFO: renamed from: a */
    public final C2714qs f4133a = new C2714qs();

    /* JADX INFO: renamed from: f */
    public boolean f4138f = false;

    public e73(u96 u96Var, int i, int i2, g23 g23Var) {
        this.f4139g = u96Var;
        this.f4134b = i;
        this.f4135c = i2;
        this.f4137e = g23Var;
    }

    /* JADX INFO: renamed from: a */
    public final int m3325a(int i) {
        if (i > 0 && Integer.MAX_VALUE - i < this.f4135c) {
            gu0.m4313d(this.f4134b, "Window size overflow for stream: ");
            return 0;
        }
        int i2 = this.f4135c + i;
        this.f4135c = i2;
        return i2;
    }

    /* JADX INFO: renamed from: b */
    public final void m3326b(int i, C2714qs c2714qs, boolean z) {
        boolean zM4002i;
        do {
            int iMin = Math.min(i, ((tt0) this.f4139g.f16850d).f16488b.f1494a.f11173d);
            int i2 = -iMin;
            ((e73) this.f4139g.f16851e).m3325a(i2);
            m3325a(i2);
            try {
                boolean z2 = false;
                ((tt0) this.f4139g.f16850d).m10125b(c2714qs.f14365b == ((long) iMin) && z, this.f4134b, c2714qs, iMin);
                g23 g23Var = this.f4137e;
                synchronized (g23Var.f5537b) {
                    jd1.m6401A(g23Var.f5541f, "onStreamAllocated was not called, but it seems the stream is active");
                    int i3 = g23Var.f5540e;
                    boolean z3 = i3 < 32768;
                    int i4 = i3 - iMin;
                    g23Var.f5540e = i4;
                    boolean z4 = i4 < 32768;
                    if (!z3 && z4) {
                        z2 = true;
                    }
                }
                if (z2) {
                    synchronized (g23Var.f5537b) {
                        zM4002i = g23Var.m4002i();
                    }
                    if (zM4002i) {
                        g23Var.f5545j.mo1552g();
                    }
                }
                i -= iMin;
            } catch (IOException e) {
                qg1.m9205m(e);
                return;
            }
        } while (i > 0);
    }

    /* JADX INFO: renamed from: c */
    public final void m3327c(int i, xc2 xc2Var) {
        int i2 = this.f4135c;
        u96 u96Var = this.f4139g;
        int iMin = Math.min(i, Math.min(i2, ((e73) u96Var.f16851e).f4135c));
        int i3 = 0;
        while (true) {
            C2714qs c2714qs = this.f4133a;
            long j = c2714qs.f14365b;
            if (j <= 0 || iMin <= 0) {
                return;
            }
            if (iMin >= j) {
                int i4 = (int) j;
                i3 += i4;
                m3326b(i4, c2714qs, this.f4138f);
            } else {
                i3 += iMin;
                m3326b(iMin, c2714qs, false);
            }
            xc2Var.f18893b++;
            iMin = Math.min(i - i3, Math.min(this.f4135c, ((e73) u96Var.f16851e).f4135c));
        }
    }
}
