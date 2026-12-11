package p000;

import android.os.StrictMode;
import java.util.Locale;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class ve0 implements ThreadFactory {

    /* JADX INFO: renamed from: e */
    public static final ThreadFactory f17612e = Executors.defaultThreadFactory();

    /* JADX INFO: renamed from: a */
    public final AtomicLong f17613a = new AtomicLong();

    /* JADX INFO: renamed from: b */
    public final String f17614b;

    /* JADX INFO: renamed from: c */
    public final int f17615c;

    /* JADX INFO: renamed from: d */
    public final StrictMode.ThreadPolicy f17616d;

    public ve0(String str, int i, StrictMode.ThreadPolicy threadPolicy) {
        this.f17614b = str;
        this.f17615c = i;
        this.f17616d = threadPolicy;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        Thread threadNewThread = f17612e.newThread(new RunnableC2780s6(19, this, runnable));
        Locale locale = Locale.ROOT;
        threadNewThread.setName(this.f17614b + " Thread #" + this.f17613a.getAndIncrement());
        return threadNewThread;
    }
}
