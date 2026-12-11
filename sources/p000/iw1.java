package p000;

import java.io.EOFException;
import java.io.IOException;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class iw1 implements h44 {

    /* JADX INFO: renamed from: a */
    public final ll3 f7567a;

    /* JADX INFO: renamed from: b */
    public final Inflater f7568b;

    /* JADX INFO: renamed from: c */
    public int f7569c;

    /* JADX INFO: renamed from: d */
    public boolean f7570d;

    public iw1(ll3 ll3Var, Inflater inflater) {
        this.f7567a = ll3Var;
        this.f7568b = inflater;
    }

    /* JADX INFO: renamed from: b */
    public final long m5790b(long j, C2714qs c2714qs) throws IOException {
        Inflater inflater = this.f7568b;
        c2714qs.getClass();
        if (j < 0) {
            C0522cg.m1951k(ba0.m1372k(j, "byteCount < 0: "));
            return 0L;
        }
        if (this.f7570d) {
            C0522cg.m1953m("closed");
            return 0L;
        }
        if (j != 0) {
            try {
                yv3 yv3VarM9335a0 = c2714qs.m9335a0(1);
                int iMin = (int) Math.min(j, 8192 - yv3VarM9335a0.f20043c);
                boolean zNeedsInput = inflater.needsInput();
                ll3 ll3Var = this.f7567a;
                if (zNeedsInput && !ll3Var.mo1224e()) {
                    yv3 yv3Var = ll3Var.f10045b.f14364a;
                    yv3Var.getClass();
                    int i = yv3Var.f20043c;
                    int i2 = yv3Var.f20042b;
                    int i3 = i - i2;
                    this.f7569c = i3;
                    inflater.setInput(yv3Var.f20041a, i2, i3);
                }
                int iInflate = inflater.inflate(yv3VarM9335a0.f20041a, yv3VarM9335a0.f20043c, iMin);
                int i4 = this.f7569c;
                if (i4 != 0) {
                    int remaining = i4 - inflater.getRemaining();
                    this.f7569c -= remaining;
                    ll3Var.skip(remaining);
                }
                if (iInflate > 0) {
                    yv3VarM9335a0.f20043c += iInflate;
                    long j2 = iInflate;
                    c2714qs.f14365b += j2;
                    return j2;
                }
                if (yv3VarM9335a0.f20042b == yv3VarM9335a0.f20043c) {
                    c2714qs.f14364a = yv3VarM9335a0.m11762a();
                    bw3.m1665a(yv3VarM9335a0);
                }
            } catch (DataFormatException e) {
                throw new IOException(e);
            }
        }
        return 0L;
    }

    @Override // p000.h44
    /* JADX INFO: renamed from: c */
    public final ze4 mo4418c() {
        return this.f7567a.f10044a.mo4418c();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        if (this.f7570d) {
            return;
        }
        this.f7568b.end();
        this.f7570d = true;
        this.f7567a.close();
    }

    @Override // p000.h44
    /* JADX INFO: renamed from: u */
    public final long mo4419u(long j, C2714qs c2714qs) throws IOException {
        c2714qs.getClass();
        do {
            long jM5790b = m5790b(j, c2714qs);
            if (jM5790b > 0) {
                return jM5790b;
            }
            Inflater inflater = this.f7568b;
            if (inflater.finished() || inflater.needsDictionary()) {
                return -1L;
            }
        } while (!this.f7567a.mo1224e());
        throw new EOFException("source exhausted prematurely");
    }
}
