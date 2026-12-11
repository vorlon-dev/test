package p000;

import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class b13 implements ThreadFactory {

    /* JADX INFO: renamed from: b */
    public final AtomicInteger f1251b = new AtomicInteger();

    /* JADX INFO: renamed from: c */
    public final ThreadFactory f1252c = Executors.defaultThreadFactory();

    /* JADX INFO: renamed from: a */
    public final String f1250a = "GAC_Executor";

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        Thread threadNewThread = this.f1252c.newThread(new ss3(3, runnable));
        int andIncrement = this.f1251b.getAndIncrement();
        int length = String.valueOf(andIncrement).length();
        String str = this.f1250a;
        StringBuilder sb = new StringBuilder(str.length() + 1 + length + 1);
        sb.append(str);
        sb.append("[");
        sb.append(andIncrement);
        sb.append("]");
        threadNewThread.setName(sb.toString());
        return threadNewThread;
    }
}
