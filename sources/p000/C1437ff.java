package p000;

import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: ff */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1437ff {
    /* JADX INFO: renamed from: a */
    public static final void m3606a(C1437ff c1437ff, C2412kf c2412kf, long j, boolean z) {
        C2412kf c2412kf2;
        c1437ff.getClass();
        if (C2412kf.f9153l == null) {
            C2412kf.f9153l = new C2412kf();
            C1479gf c1479gf = new C1479gf("Okio Watchdog");
            c1479gf.setDaemon(true);
            c1479gf.start();
        }
        long jNanoTime = System.nanoTime();
        if (j != 0 && z) {
            c2412kf.f9156g = Math.min(j, c2412kf.mo6316c() - jNanoTime) + jNanoTime;
        } else if (j != 0) {
            c2412kf.f9156g = j + jNanoTime;
        } else {
            if (!z) {
                a73.m199j();
                return;
            }
            c2412kf.f9156g = c2412kf.mo6316c();
        }
        long j2 = c2412kf.f9156g - jNanoTime;
        C2412kf c2412kf3 = C2412kf.f9153l;
        c2412kf3.getClass();
        while (true) {
            c2412kf2 = c2412kf3.f9155f;
            if (c2412kf2 == null || j2 < c2412kf2.f9156g - jNanoTime) {
                break;
            } else {
                c2412kf3 = c2412kf2;
            }
        }
        c2412kf.f9155f = c2412kf2;
        c2412kf3.f9155f = c2412kf;
        if (c2412kf3 == C2412kf.f9153l) {
            C2412kf.f9150i.signal();
        }
    }

    /* JADX INFO: renamed from: b */
    public static C2412kf m3607b() throws InterruptedException {
        C2412kf c2412kf = C2412kf.f9153l;
        c2412kf.getClass();
        C2412kf c2412kf2 = c2412kf.f9155f;
        if (c2412kf2 == null) {
            long jNanoTime = System.nanoTime();
            C2412kf.f9150i.await(C2412kf.f9151j, TimeUnit.MILLISECONDS);
            C2412kf c2412kf3 = C2412kf.f9153l;
            c2412kf3.getClass();
            if (c2412kf3.f9155f != null || System.nanoTime() - jNanoTime < C2412kf.f9152k) {
                return null;
            }
            return C2412kf.f9153l;
        }
        long jNanoTime2 = c2412kf2.f9156g - System.nanoTime();
        if (jNanoTime2 > 0) {
            C2412kf.f9150i.await(jNanoTime2, TimeUnit.NANOSECONDS);
            return null;
        }
        C2412kf c2412kf4 = C2412kf.f9153l;
        c2412kf4.getClass();
        c2412kf4.f9155f = c2412kf2.f9155f;
        c2412kf2.f9155f = null;
        c2412kf2.f9154e = 2;
        return c2412kf2;
    }
}
