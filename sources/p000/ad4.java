package p000;

import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class ad4 implements ThreadFactory {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ ThreadFactory f215a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f216b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ AtomicLong f217c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Boolean f218d;

    public ad4(ThreadFactory threadFactory, String str, AtomicLong atomicLong, Boolean bool) {
        this.f215a = threadFactory;
        this.f216b = str;
        this.f217c = atomicLong;
        this.f218d = bool;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        Thread threadNewThread = this.f215a.newThread(runnable);
        Objects.requireNonNull(threadNewThread);
        AtomicLong atomicLong = this.f217c;
        Objects.requireNonNull(atomicLong);
        threadNewThread.setName(String.format(Locale.ROOT, this.f216b, Long.valueOf(atomicLong.getAndIncrement())));
        Boolean bool = this.f218d;
        if (bool != null) {
            threadNewThread.setDaemon(bool.booleanValue());
        }
        return threadNewThread;
    }
}
