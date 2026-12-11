package p000;

import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public class ze4 {
    public static final ye4 Companion = new ye4();

    /* JADX INFO: renamed from: d */
    public static final xe4 f20463d = new xe4();

    /* JADX INFO: renamed from: a */
    public boolean f20464a;

    /* JADX INFO: renamed from: b */
    public long f20465b;

    /* JADX INFO: renamed from: c */
    public long f20466c;

    /* JADX INFO: renamed from: a */
    public ze4 mo6314a() {
        this.f20464a = false;
        return this;
    }

    /* JADX INFO: renamed from: b */
    public ze4 mo6315b() {
        this.f20466c = 0L;
        return this;
    }

    /* JADX INFO: renamed from: c */
    public long mo6316c() {
        if (this.f20464a) {
            return this.f20465b;
        }
        C0522cg.m1953m("No deadline");
        return 0L;
    }

    /* JADX INFO: renamed from: d */
    public ze4 mo6317d(long j) {
        this.f20464a = true;
        this.f20465b = j;
        return this;
    }

    /* JADX INFO: renamed from: e */
    public boolean mo6318e() {
        return this.f20464a;
    }

    /* JADX INFO: renamed from: f */
    public void mo6319f() throws InterruptedIOException {
        if (Thread.currentThread().isInterrupted()) {
            throw new InterruptedIOException("interrupted");
        }
        if (this.f20464a && this.f20465b - System.nanoTime() <= 0) {
            throw new InterruptedIOException("deadline reached");
        }
    }

    /* JADX INFO: renamed from: g */
    public ze4 mo6320g(long j, TimeUnit timeUnit) {
        timeUnit.getClass();
        if (j >= 0) {
            this.f20466c = timeUnit.toNanos(j);
            return this;
        }
        C0522cg.m1951k(ba0.m1372k(j, "timeout < 0: "));
        return null;
    }

    /* JADX INFO: renamed from: h */
    public long mo6321h() {
        return this.f20466c;
    }
}
