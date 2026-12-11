package p000;

import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class pr2 implements ThreadFactory {

    /* JADX INFO: renamed from: a */
    public final String f13595a;

    /* JADX INFO: renamed from: b */
    public final ThreadFactory f13596b = Executors.defaultThreadFactory();

    public pr2(String str) {
        this.f13595a = str;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        Thread threadNewThread = this.f13596b.newThread(new ss3(3, runnable));
        threadNewThread.setName(this.f13595a);
        return threadNewThread;
    }
}
