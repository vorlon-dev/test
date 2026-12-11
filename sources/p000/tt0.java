package p000;

import io.flutter.embedding.android.KeyboardMap;
import java.io.Closeable;
import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class tt0 implements Closeable {

    /* JADX INFO: renamed from: d */
    public static final Logger f16486d = Logger.getLogger(k23.class.getName());

    /* JADX INFO: renamed from: a */
    public final k23 f16487a;

    /* JADX INFO: renamed from: b */
    public final C0477bf f16488b;

    /* JADX INFO: renamed from: c */
    public final kx4 f16489c;

    public tt0(k23 k23Var, C0477bf c0477bf) {
        Level level = Level.FINE;
        this.f16489c = new kx4();
        this.f16487a = k23Var;
        this.f16488b = c0477bf;
    }

    /* JADX INFO: renamed from: b */
    public final void m10125b(boolean z, int i, C2714qs c2714qs, int i2) {
        kx4 kx4Var = this.f16489c;
        c2714qs.getClass();
        kx4Var.m6993n(2, i, c2714qs, i2, z);
        try {
            ni1 ni1Var = this.f16488b.f1494a;
            synchronized (ni1Var) {
                if (ni1Var.f11174e) {
                    throw new IOException("closed");
                }
                ni1Var.m7735b(i, i2, (byte) 0, z ? (byte) 1 : (byte) 0);
                if (i2 > 0) {
                    ni1Var.f11170a.mo3071v(i2, c2714qs);
                }
            }
        } catch (IOException e) {
            this.f16487a.m6669o(e);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        try {
            this.f16488b.close();
        } catch (IOException e) {
            f16486d.log(e.getClass().equals(IOException.class) ? Level.FINE : Level.INFO, "Failed closing connection", (Throwable) e);
        }
    }

    public final void flush() {
        try {
            this.f16488b.flush();
        } catch (IOException e) {
            this.f16487a.m6669o(e);
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m10126i(ms0 ms0Var, byte[] bArr) {
        C0477bf c0477bf = this.f16488b;
        C1545hu.Companion.getClass();
        this.f16489c.m6994o(2, 0, ms0Var, C1331du.m3193d(bArr));
        try {
            c0477bf.m1440o(ms0Var, bArr);
            c0477bf.flush();
        } catch (IOException e) {
            this.f16487a.m6669o(e);
        }
    }

    /* JADX INFO: renamed from: o */
    public final void m10127o(int i, int i2, boolean z) {
        kx4 kx4Var = this.f16489c;
        if (z) {
            long j = (KeyboardMap.kValueMask & ((long) i2)) | (((long) i) << 32);
            if (kx4Var.m6992l()) {
                ((Logger) kx4Var.f9527a).log((Level) kx4Var.f9528b, "OUTBOUND PING: ack=true bytes=" + j);
            }
        } else {
            kx4Var.m6995p(2, (KeyboardMap.kValueMask & ((long) i2)) | (((long) i) << 32));
        }
        try {
            this.f16488b.m1441p(i, i2, z);
        } catch (IOException e) {
            this.f16487a.m6669o(e);
        }
    }

    /* JADX INFO: renamed from: p */
    public final void m10128p(int i, ms0 ms0Var) {
        this.f16489c.m6996q(2, i, ms0Var);
        try {
            this.f16488b.m1442z(i, ms0Var);
        } catch (IOException e) {
            this.f16487a.m6669o(e);
        }
    }

    /* JADX INFO: renamed from: z */
    public final void m10129z(int i, long j) {
        this.f16489c.m6998s(2, i, j);
        try {
            this.f16488b.m1437Q(i, j);
        } catch (IOException e) {
            this.f16487a.m6669o(e);
        }
    }
}
