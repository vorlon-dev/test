package p000;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class j60 implements ThreadFactory {

    /* JADX INFO: renamed from: a */
    public final AtomicInteger f8211a = new AtomicInteger(0);

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ boolean f8212b;

    public j60(boolean z) {
        this.f8212b = z;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        StringBuilder sbM1381t = ba0.m1381t(this.f8212b ? "WM.task-" : "androidx.work-");
        sbM1381t.append(this.f8211a.incrementAndGet());
        return new Thread(runnable, sbM1381t.toString());
    }
}
