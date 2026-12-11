package p000;

import android.util.Log;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.channels.FileChannel;
import java.util.HashMap;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class ig3 {
    public static final hg3 Companion = new hg3();

    /* JADX INFO: renamed from: e */
    public static final HashMap f7193e = new HashMap();

    /* JADX INFO: renamed from: a */
    public final boolean f7194a;

    /* JADX INFO: renamed from: b */
    public final File f7195b;

    /* JADX INFO: renamed from: c */
    public final Lock f7196c;

    /* JADX INFO: renamed from: d */
    public FileChannel f7197d;

    public ig3(String str, File file, boolean z) {
        Lock lock;
        this.f7194a = z;
        File file2 = new File(file, str.concat(".lck"));
        this.f7195b = file2;
        hg3 hg3Var = Companion;
        String absolutePath = file2.getAbsolutePath();
        absolutePath.getClass();
        hg3Var.getClass();
        HashMap map = f7193e;
        synchronized (map) {
            try {
                Object reentrantLock = map.get(absolutePath);
                if (reentrantLock == null) {
                    reentrantLock = new ReentrantLock();
                    map.put(absolutePath, reentrantLock);
                }
                lock = (Lock) reentrantLock;
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f7196c = lock;
    }

    /* JADX INFO: renamed from: a */
    public final void m4933a(boolean z) {
        File file = this.f7195b;
        this.f7196c.lock();
        if (z) {
            try {
                File parentFile = file.getParentFile();
                if (parentFile != null) {
                    parentFile.mkdirs();
                }
                FileChannel channel = new FileOutputStream(file).getChannel();
                channel.lock();
                this.f7197d = channel;
            } catch (IOException e) {
                this.f7197d = null;
                Log.w("SupportSQLiteLock", "Unable to grab file lock.", e);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m4934b() {
        try {
            FileChannel fileChannel = this.f7197d;
            if (fileChannel != null) {
                fileChannel.close();
            }
        } catch (IOException unused) {
        }
        this.f7196c.unlock();
    }
}
