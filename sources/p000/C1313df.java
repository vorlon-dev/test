package p000;

import java.io.IOException;
import java.net.Socket;

/* JADX INFO: renamed from: df */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1313df implements x34 {

    /* JADX INFO: renamed from: A */
    public int f3616A;

    /* JADX INFO: renamed from: B */
    public int f3617B;

    /* JADX INFO: renamed from: c */
    public final nx3 f3620c;

    /* JADX INFO: renamed from: d */
    public final k23 f3621d;

    /* JADX INFO: renamed from: e */
    public final int f3622e;

    /* JADX INFO: renamed from: x */
    public C1528hf f3626x;

    /* JADX INFO: renamed from: y */
    public Socket f3627y;

    /* JADX INFO: renamed from: z */
    public boolean f3628z;

    /* JADX INFO: renamed from: a */
    public final Object f3618a = new Object();

    /* JADX INFO: renamed from: b */
    public final C2714qs f3619b = new C2714qs();

    /* JADX INFO: renamed from: f */
    public boolean f3623f = false;

    /* JADX INFO: renamed from: v */
    public boolean f3624v = false;

    /* JADX INFO: renamed from: w */
    public boolean f3625w = false;

    public C1313df(nx3 nx3Var, k23 k23Var) {
        jd1.m6448t(nx3Var, "executor");
        this.f3620c = nx3Var;
        this.f3621d = k23Var;
        this.f3622e = 10000;
    }

    /* JADX INFO: renamed from: b */
    public final void m3069b(C1528hf c1528hf, Socket socket) {
        jd1.m6401A(this.f3626x == null, "AsyncSink's becomeConnected should only be called once.");
        this.f3626x = c1528hf;
        this.f3627y = socket;
    }

    @Override // p000.x34
    /* JADX INFO: renamed from: c */
    public final ze4 mo3070c() {
        return ze4.f20463d;
    }

    @Override // p000.x34, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.f3625w) {
            return;
        }
        this.f3625w = true;
        this.f3620c.execute(new RunnableC0022af(this, 0));
    }

    @Override // p000.x34, java.io.Flushable
    public final void flush() throws IOException {
        if (this.f3625w) {
            gu0.m4318i("closed");
            return;
        }
        ha3.m4460c();
        try {
            synchronized (this.f3618a) {
                if (this.f3624v) {
                    ha3.f6472a.getClass();
                    return;
                }
                this.f3624v = true;
                this.f3620c.execute(new C3088ze(this, 1));
                ha3.f6472a.getClass();
            }
        } catch (Throwable th) {
            try {
                ha3.f6472a.getClass();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @Override // p000.x34
    /* JADX INFO: renamed from: v */
    public final void mo3071v(long j, C2714qs c2714qs) throws IOException {
        if (this.f3625w) {
            gu0.m4318i("closed");
            return;
        }
        ha3.m4460c();
        try {
            synchronized (this.f3618a) {
                try {
                    this.f3619b.mo3071v(j, c2714qs);
                    int i = this.f3617B + this.f3616A;
                    this.f3617B = i;
                    this.f3616A = 0;
                    boolean z = true;
                    if (this.f3628z || i <= this.f3622e) {
                        if (!this.f3623f && !this.f3624v && this.f3619b.m9345o() > 0) {
                            this.f3623f = true;
                            z = false;
                        }
                        ha3.f6472a.getClass();
                        return;
                    }
                    this.f3628z = true;
                    if (!z) {
                        this.f3620c.execute(new C3088ze(this, 0));
                        ha3.f6472a.getClass();
                    } else {
                        try {
                            this.f3627y.close();
                        } catch (IOException e) {
                            this.f3621d.m6669o(e);
                        }
                        ha3.f6472a.getClass();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Throwable th2) {
            try {
                ha3.f6472a.getClass();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }
}
