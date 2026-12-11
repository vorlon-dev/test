package p000;

import java.io.Closeable;
import java.io.IOException;
import java.util.Locale;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: renamed from: bf */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class C0477bf implements Closeable {

    /* JADX INFO: renamed from: a */
    public final ni1 f1494a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C1313df f1495b;

    public C0477bf(C1313df c1313df, ni1 ni1Var) {
        this.f1495b = c1313df;
        this.f1494a = ni1Var;
    }

    /* JADX INFO: renamed from: L */
    public final void m1436L(C2581nx c2581nx) {
        int i;
        ni1 ni1Var = this.f1494a;
        synchronized (ni1Var) {
            try {
                if (ni1Var.f11174e) {
                    throw new IOException("closed");
                }
                int i2 = 0;
                ni1Var.m7735b(0, Integer.bitCount(c2581nx.f11433b) * 6, (byte) 4, (byte) 0);
                while (i2 < 10) {
                    if (c2581nx.m7883g(i2)) {
                        if (i2 == 4) {
                            i = 3;
                        } else {
                            i = i2 == 7 ? 4 : i2;
                        }
                        ni1Var.f11170a.writeShort(i);
                        ni1Var.f11170a.writeInt(c2581nx.f11434c[i2]);
                    }
                    i2++;
                }
                ni1Var.f11170a.flush();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: Q */
    public final void m1437Q(int i, long j) {
        ni1 ni1Var = this.f1494a;
        synchronized (ni1Var) {
            if (ni1Var.f11174e) {
                throw new IOException("closed");
            }
            if (j == 0 || j > 2147483647L) {
                Locale locale = Locale.US;
                throw new IllegalArgumentException("windowSizeIncrement == 0 || windowSizeIncrement > 0x7fffffffL: " + j);
            }
            ni1Var.m7735b(i, 4, (byte) 8, (byte) 0);
            ni1Var.f11170a.writeInt((int) j);
            ni1Var.f11170a.flush();
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m1438b(C2581nx c2581nx) {
        this.f1495b.f3616A++;
        ni1 ni1Var = this.f1494a;
        synchronized (ni1Var) {
            if (ni1Var.f11174e) {
                throw new IOException("closed");
            }
            int i = ni1Var.f11173d;
            if ((c2581nx.f11433b & 32) != 0) {
                i = c2581nx.f11434c[5];
            }
            ni1Var.f11173d = i;
            ni1Var.m7735b(0, 0, (byte) 4, (byte) 1);
            ni1Var.f11170a.flush();
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f1494a.close();
    }

    public final void flush() {
        ni1 ni1Var = this.f1494a;
        synchronized (ni1Var) {
            if (ni1Var.f11174e) {
                throw new IOException("closed");
            }
            ni1Var.f11170a.flush();
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m1439i() {
        ni1 ni1Var = this.f1494a;
        synchronized (ni1Var) {
            try {
                if (ni1Var.f11174e) {
                    throw new IOException("closed");
                }
                Logger logger = oi1.f11844a;
                if (logger.isLoggable(Level.FINE)) {
                    logger.fine(">> CONNECTION " + oi1.f11845b.mo3214e());
                }
                ni1Var.f11170a.write(oi1.f11845b.mo3224r());
                ni1Var.f11170a.flush();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: o */
    public final void m1440o(ms0 ms0Var, byte[] bArr) {
        ni1 ni1Var = this.f1494a;
        synchronized (ni1Var) {
            try {
                if (ni1Var.f11174e) {
                    throw new IOException("closed");
                }
                if (ms0Var.f10776a == -1) {
                    Locale locale = Locale.US;
                    throw new IllegalArgumentException("errorCode.httpCode == -1");
                }
                ni1Var.m7735b(0, bArr.length + 8, (byte) 7, (byte) 0);
                ni1Var.f11170a.writeInt(0);
                ni1Var.f11170a.writeInt(ms0Var.f10776a);
                if (bArr.length > 0) {
                    ni1Var.f11170a.write(bArr);
                }
                ni1Var.f11170a.flush();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: p */
    public final void m1441p(int i, int i2, boolean z) {
        if (z) {
            this.f1495b.f3616A++;
        }
        ni1 ni1Var = this.f1494a;
        synchronized (ni1Var) {
            if (ni1Var.f11174e) {
                throw new IOException("closed");
            }
            ni1Var.m7735b(0, 8, (byte) 6, z ? (byte) 1 : (byte) 0);
            ni1Var.f11170a.writeInt(i);
            ni1Var.f11170a.writeInt(i2);
            ni1Var.f11170a.flush();
        }
    }

    /* JADX INFO: renamed from: z */
    public final void m1442z(int i, ms0 ms0Var) {
        this.f1495b.f3616A++;
        ni1 ni1Var = this.f1494a;
        synchronized (ni1Var) {
            if (ni1Var.f11174e) {
                throw new IOException("closed");
            }
            if (ms0Var.f10776a == -1) {
                throw new IllegalArgumentException();
            }
            ni1Var.m7735b(i, 4, (byte) 3, (byte) 0);
            ni1Var.f11170a.writeInt(ms0Var.f10776a);
            ni1Var.f11170a.flush();
        }
    }
}
