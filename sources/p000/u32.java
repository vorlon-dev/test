package p000;

import java.io.Closeable;
import java.io.RandomAccessFile;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class u32 implements Closeable {

    /* JADX INFO: renamed from: a */
    public boolean f16742a;

    /* JADX INFO: renamed from: b */
    public int f16743b;

    /* JADX INFO: renamed from: c */
    public final ReentrantLock f16744c = new ReentrantLock();

    /* JADX INFO: renamed from: d */
    public final RandomAccessFile f16745d;

    public u32(RandomAccessFile randomAccessFile) {
        this.f16745d = randomAccessFile;
    }

    /* JADX INFO: renamed from: b */
    public final iy0 m10314b(long j) {
        ReentrantLock reentrantLock = this.f16744c;
        reentrantLock.lock();
        try {
            if (this.f16742a) {
                throw new IllegalStateException("closed");
            }
            this.f16743b++;
            reentrantLock.unlock();
            return new iy0(this, j);
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        ReentrantLock reentrantLock = this.f16744c;
        reentrantLock.lock();
        try {
            if (this.f16742a) {
                reentrantLock.unlock();
                return;
            }
            this.f16742a = true;
            if (this.f16743b != 0) {
                reentrantLock.unlock();
                return;
            }
            Unit unit = Unit.INSTANCE;
            reentrantLock.unlock();
            synchronized (this) {
                this.f16745d.close();
            }
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public final long size() {
        long length;
        ReentrantLock reentrantLock = this.f16744c;
        reentrantLock.lock();
        try {
            if (this.f16742a) {
                throw new IllegalStateException("closed");
            }
            Unit unit = Unit.INSTANCE;
            reentrantLock.unlock();
            synchronized (this) {
                length = this.f16745d.length();
            }
            return length;
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }
}
