package p000;

import java.util.concurrent.locks.ReentrantLock;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class iy0 implements h44 {

    /* JADX INFO: renamed from: a */
    public final u32 f7609a;

    /* JADX INFO: renamed from: b */
    public long f7610b;

    /* JADX INFO: renamed from: c */
    public boolean f7611c;

    public iy0(u32 u32Var, long j) {
        this.f7609a = u32Var;
        this.f7610b = j;
    }

    @Override // p000.h44
    /* JADX INFO: renamed from: c */
    public final ze4 mo4418c() {
        return ze4.f20463d;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        u32 u32Var = this.f7609a;
        if (this.f7611c) {
            return;
        }
        this.f7611c = true;
        ReentrantLock reentrantLock = u32Var.f16744c;
        reentrantLock.lock();
        try {
            int i = u32Var.f16743b - 1;
            u32Var.f16743b = i;
            if (i == 0 && u32Var.f16742a) {
                Unit unit = Unit.INSTANCE;
                reentrantLock.unlock();
                synchronized (u32Var) {
                    u32Var.f16745d.close();
                }
                return;
            }
            reentrantLock.unlock();
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    @Override // p000.h44
    /* JADX INFO: renamed from: u */
    public final long mo4419u(long j, C2714qs c2714qs) {
        long j2;
        long j3;
        int i;
        c2714qs.getClass();
        if (this.f7611c) {
            C0522cg.m1953m("closed");
            return 0L;
        }
        u32 u32Var = this.f7609a;
        long j4 = this.f7610b;
        if (j < 0) {
            C0522cg.m1951k(ba0.m1372k(j, "byteCount < 0: "));
            return 0L;
        }
        long j5 = j + j4;
        long j6 = j4;
        while (true) {
            if (j6 < j5) {
                yv3 yv3VarM9335a0 = c2714qs.m9335a0(1);
                byte[] bArr = yv3VarM9335a0.f20041a;
                int i2 = yv3VarM9335a0.f20043c;
                j2 = -1;
                int iMin = (int) Math.min(j5 - j6, 8192 - i2);
                synchronized (u32Var) {
                    bArr.getClass();
                    u32Var.f16745d.seek(j6);
                    i = 0;
                    while (true) {
                        if (i < iMin) {
                            int i3 = u32Var.f16745d.read(bArr, i2, iMin - i);
                            if (i3 != -1) {
                                i += i3;
                            } else if (i == 0) {
                                i = -1;
                                break;
                            }
                        }
                        break;
                    }
                }
                if (i == -1) {
                    if (yv3VarM9335a0.f20042b == yv3VarM9335a0.f20043c) {
                        c2714qs.f14364a = yv3VarM9335a0.m11762a();
                        bw3.m1665a(yv3VarM9335a0);
                    }
                    if (j4 == j6) {
                        j3 = -1;
                        break;
                    }
                } else {
                    yv3VarM9335a0.f20043c += i;
                    long j7 = i;
                    j6 += j7;
                    c2714qs.f14365b += j7;
                }
            } else {
                j2 = -1;
            }
            j3 = j6 - j4;
            break;
        }
        if (j3 != j2) {
            this.f7610b += j3;
        }
        return j3;
    }
}
