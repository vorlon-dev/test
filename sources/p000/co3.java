package p000;

import android.os.Process;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class co3 extends Thread {

    /* JADX INFO: renamed from: a */
    public final int f2373a;

    public co3(Runnable runnable) {
        super(runnable, "fonts-androidx");
        this.f2373a = 10;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        Process.setThreadPriority(this.f2373a);
        super.run();
    }
}
