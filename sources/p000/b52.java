package p000;

import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class b52 {

    /* JADX INFO: renamed from: a */
    public final ScheduledExecutorService f1322a;

    /* JADX INFO: renamed from: b */
    public final p64 f1323b;

    /* JADX INFO: renamed from: c */
    public final kd1 f1324c;

    /* JADX INFO: renamed from: d */
    public int f1325d;

    /* JADX INFO: renamed from: e */
    public ScheduledFuture f1326e;

    /* JADX INFO: renamed from: f */
    public ScheduledFuture f1327f;

    /* JADX INFO: renamed from: g */
    public final yb2 f1328g;

    /* JADX INFO: renamed from: h */
    public final yb2 f1329h;

    /* JADX INFO: renamed from: i */
    public final long f1330i;

    /* JADX INFO: renamed from: j */
    public final long f1331j;

    public b52(kd1 kd1Var, ScheduledExecutorService scheduledExecutorService, long j, long j2) {
        p64 p64Var = new p64();
        this.f1325d = 1;
        this.f1328g = new yb2(new z42(this, 0));
        this.f1329h = new yb2(new z42(this, 1));
        this.f1324c = kd1Var;
        jd1.m6448t(scheduledExecutorService, "scheduler");
        this.f1322a = scheduledExecutorService;
        this.f1323b = p64Var;
        this.f1330i = j;
        this.f1331j = j2;
        p64Var.f13188b = false;
        p64Var.m8757b();
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m1330a() {
        try {
            p64 p64Var = this.f1323b;
            p64Var.f13188b = false;
            p64Var.m8757b();
            int i = this.f1325d;
            if (i == 2) {
                this.f1325d = 3;
            } else if (i == 4 || i == 5) {
                ScheduledFuture scheduledFuture = this.f1326e;
                if (scheduledFuture != null) {
                    scheduledFuture.cancel(false);
                }
                if (this.f1325d == 5) {
                    this.f1325d = 1;
                } else {
                    this.f1325d = 2;
                    jd1.m6401A(this.f1327f == null, "There should be no outstanding pingFuture");
                    this.f1327f = this.f1322a.schedule(this.f1329h, this.f1330i, TimeUnit.NANOSECONDS);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: b */
    public final synchronized void m1331b() {
        try {
            int i = this.f1325d;
            if (i == 1) {
                this.f1325d = 2;
                if (this.f1327f == null) {
                    ScheduledExecutorService scheduledExecutorService = this.f1322a;
                    yb2 yb2Var = this.f1329h;
                    long j = this.f1330i;
                    p64 p64Var = this.f1323b;
                    this.f1327f = scheduledExecutorService.schedule(yb2Var, j - p64Var.m8756a(), TimeUnit.NANOSECONDS);
                }
            } else if (i == 5) {
                this.f1325d = 4;
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
