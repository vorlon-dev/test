package p000;

import java.net.InetSocketAddress;
import java.net.SocketAddress;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import javax.net.ssl.SSLSocketFactory;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class d23 implements p00 {

    /* JADX INFO: renamed from: A */
    public final int f3393A;

    /* JADX INFO: renamed from: B */
    public final int f3394B;

    /* JADX INFO: renamed from: C */
    public boolean f3395C;

    /* JADX INFO: renamed from: a */
    public final kd1 f3396a;

    /* JADX INFO: renamed from: b */
    public final Executor f3397b;

    /* JADX INFO: renamed from: c */
    public final kd1 f3398c;

    /* JADX INFO: renamed from: d */
    public final ScheduledExecutorService f3399d;

    /* JADX INFO: renamed from: e */
    public final dl4 f3400e;

    /* JADX INFO: renamed from: f */
    public final SSLSocketFactory f3401f;

    /* JADX INFO: renamed from: v */
    public final p60 f3402v;

    /* JADX INFO: renamed from: w */
    public final int f3403w;

    /* JADX INFO: renamed from: x */
    public final boolean f3404x;

    /* JADX INFO: renamed from: y */
    public final C2607of f3405y;

    /* JADX INFO: renamed from: z */
    public final long f3406z;

    public d23(kd1 kd1Var, kd1 kd1Var2, SSLSocketFactory sSLSocketFactory, p60 p60Var, int i, boolean z, long j, long j2, int i2, int i3, dl4 dl4Var) {
        this.f3396a = kd1Var;
        this.f3397b = (Executor) r14.m9439a((q14) kd1Var.f9110b);
        this.f3398c = kd1Var2;
        this.f3399d = (ScheduledExecutorService) r14.m9439a((q14) kd1Var2.f9110b);
        this.f3401f = sSLSocketFactory;
        this.f3402v = p60Var;
        this.f3403w = i;
        this.f3404x = z;
        this.f3405y = new C2607of(j);
        this.f3406z = j2;
        this.f3393A = i2;
        this.f3394B = i3;
        jd1.m6448t(dl4Var, "transportTracerFactory");
        this.f3400e = dl4Var;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.f3395C) {
            return;
        }
        this.f3395C = true;
        r14.m9440b((q14) this.f3396a.f9110b, this.f3397b);
        r14.m9440b((q14) this.f3398c.f9110b, this.f3399d);
    }

    @Override // p000.p00
    /* JADX INFO: renamed from: x */
    public final l60 mo2862x(SocketAddress socketAddress, o00 o00Var, hz1 hz1Var) {
        if (this.f3395C) {
            C0522cg.m1953m("The transport factory is closed.");
            return null;
        }
        C2607of c2607of = this.f3405y;
        long j = c2607of.f11784b.get();
        k23 k23Var = new k23(this, (InetSocketAddress) socketAddress, o00Var.f11499a, o00Var.f11500b, o00Var.f11501c, new RunnableC0022af(new C2562nf(c2607of, j), 15));
        if (this.f3404x) {
            k23Var.f8881G = true;
            k23Var.f8882H = j;
            k23Var.f8883I = this.f3406z;
        }
        return k23Var;
    }
}
