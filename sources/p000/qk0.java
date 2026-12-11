package p000;

import java.io.IOException;
import java.util.zip.Deflater;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class qk0 implements x34 {

    /* JADX INFO: renamed from: a */
    public final kl3 f14220a;

    /* JADX INFO: renamed from: b */
    public final Deflater f14221b;

    /* JADX INFO: renamed from: c */
    public boolean f14222c;

    public qk0(kl3 kl3Var, Deflater deflater) {
        this.f14220a = kl3Var;
        this.f14221b = deflater;
    }

    /* JADX INFO: renamed from: b */
    public final void m9287b(boolean z) throws IOException {
        yv3 yv3VarM9335a0;
        int iDeflate;
        kl3 kl3Var = this.f14220a;
        C2714qs c2714qs = kl3Var.f9333b;
        while (true) {
            yv3VarM9335a0 = c2714qs.m9335a0(1);
            byte[] bArr = yv3VarM9335a0.f20041a;
            int i = yv3VarM9335a0.f20043c;
            Deflater deflater = this.f14221b;
            if (z) {
                try {
                    iDeflate = deflater.deflate(bArr, i, 8192 - i, 2);
                } catch (NullPointerException e) {
                    throw new IOException("Deflater already closed", e);
                }
            } else {
                iDeflate = deflater.deflate(bArr, i, 8192 - i);
            }
            if (iDeflate > 0) {
                yv3VarM9335a0.f20043c += iDeflate;
                c2714qs.f14365b += (long) iDeflate;
                kl3Var.m6859b();
            } else if (deflater.needsInput()) {
                break;
            }
        }
        if (yv3VarM9335a0.f20042b == yv3VarM9335a0.f20043c) {
            c2714qs.f14364a = yv3VarM9335a0.m11762a();
            bw3.m1665a(yv3VarM9335a0);
        }
    }

    @Override // p000.x34
    /* JADX INFO: renamed from: c */
    public final ze4 mo3070c() {
        return this.f14220a.f9332a.mo3070c();
    }

    @Override // p000.x34, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws Throwable {
        Deflater deflater = this.f14221b;
        if (this.f14222c) {
            return;
        }
        deflater.finish();
        m9287b(false);
        th = null;
        try {
            deflater.end();
        } catch (Throwable th) {
            if (th == null) {
                th = th;
            }
        }
        try {
            this.f14220a.close();
        } catch (Throwable th2) {
            if (th == null) {
                th = th2;
            }
        }
        this.f14222c = true;
        if (th != null) {
            throw th;
        }
    }

    @Override // p000.x34, java.io.Flushable
    public final void flush() throws IOException {
        m9287b(true);
        this.f14220a.flush();
    }

    public final String toString() {
        return "DeflaterSink(" + this.f14220a + ')';
    }

    @Override // p000.x34
    /* JADX INFO: renamed from: v */
    public final void mo3071v(long j, C2714qs c2714qs) throws IOException {
        c2714qs.getClass();
        AbstractC2606oe.m8082f(c2714qs.f14365b, 0L, j);
        while (true) {
            Deflater deflater = this.f14221b;
            if (j <= 0) {
                deflater.setInput(t93.f15961c, 0, 0);
                return;
            }
            yv3 yv3Var = c2714qs.f14364a;
            yv3Var.getClass();
            int iMin = (int) Math.min(j, yv3Var.f20043c - yv3Var.f20042b);
            deflater.setInput(yv3Var.f20041a, yv3Var.f20042b, iMin);
            m9287b(false);
            long j2 = iMin;
            c2714qs.f14365b -= j2;
            int i = yv3Var.f20042b + iMin;
            yv3Var.f20042b = i;
            if (i == yv3Var.f20043c) {
                c2714qs.f14364a = yv3Var.m11762a();
                bw3.m1665a(yv3Var);
            }
            j -= j2;
        }
    }
}
