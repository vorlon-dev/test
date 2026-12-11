package p000;

import java.io.IOException;
import java.util.zip.CRC32;
import java.util.zip.Deflater;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class mf1 implements x34 {

    /* JADX INFO: renamed from: a */
    public final kl3 f10539a;

    /* JADX INFO: renamed from: b */
    public final Deflater f10540b;

    /* JADX INFO: renamed from: c */
    public final qk0 f10541c;

    /* JADX INFO: renamed from: d */
    public boolean f10542d;

    /* JADX INFO: renamed from: e */
    public final CRC32 f10543e;

    public mf1(kl3 kl3Var) {
        kl3 kl3Var2 = new kl3(kl3Var);
        this.f10539a = kl3Var2;
        Deflater deflater = new Deflater(-1, true);
        this.f10540b = deflater;
        this.f10541c = new qk0(kl3Var2, deflater);
        this.f10543e = new CRC32();
        C2714qs c2714qs = kl3Var2.f9333b;
        c2714qs.m9340f0(8075);
        c2714qs.m9337c0(8);
        c2714qs.m9337c0(0);
        c2714qs.m12284writeInt(0);
        c2714qs.m9337c0(0);
        c2714qs.m9337c0(0);
    }

    @Override // p000.x34
    /* JADX INFO: renamed from: c */
    public final ze4 mo3070c() {
        return this.f10539a.f9332a.mo3070c();
    }

    @Override // p000.x34, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws Throwable {
        Deflater deflater = this.f10540b;
        kl3 kl3Var = this.f10539a;
        if (this.f10542d) {
            return;
        }
        try {
            qk0 qk0Var = this.f10541c;
            qk0Var.f14221b.finish();
            qk0Var.m9287b(false);
            int value = (int) this.f10543e.getValue();
            boolean z = kl3Var.f9334c;
            C2714qs c2714qs = kl3Var.f9333b;
            if (z) {
                throw new IllegalStateException("closed");
            }
            c2714qs.m12284writeInt(AbstractC2606oe.m8068W(value));
            kl3Var.m6859b();
            int bytesRead = (int) deflater.getBytesRead();
            if (kl3Var.f9334c) {
                throw new IllegalStateException("closed");
            }
            c2714qs.m12284writeInt(AbstractC2606oe.m8068W(bytesRead));
            kl3Var.m6859b();
            th = null;
            try {
                deflater.end();
            } catch (Throwable th) {
                if (th == null) {
                    th = th;
                }
            }
            try {
                kl3Var.close();
            } catch (Throwable th2) {
                if (th == null) {
                    th = th2;
                }
            }
            this.f10542d = true;
            if (th != null) {
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    @Override // p000.x34, java.io.Flushable
    public final void flush() throws IOException {
        this.f10541c.flush();
    }

    @Override // p000.x34
    /* JADX INFO: renamed from: v */
    public final void mo3071v(long j, C2714qs c2714qs) throws IOException {
        if (j < 0) {
            C0522cg.m1951k(ba0.m1372k(j, "byteCount < 0: "));
            return;
        }
        if (j == 0) {
            return;
        }
        yv3 yv3Var = c2714qs.f14364a;
        yv3Var.getClass();
        long j2 = j;
        while (j2 > 0) {
            int iMin = (int) Math.min(j2, yv3Var.f20043c - yv3Var.f20042b);
            this.f10543e.update(yv3Var.f20041a, yv3Var.f20042b, iMin);
            j2 -= (long) iMin;
            yv3Var = yv3Var.f20046f;
            yv3Var.getClass();
        }
        this.f10541c.mo3071v(j, c2714qs);
    }
}
