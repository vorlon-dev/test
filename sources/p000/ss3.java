package p000;

import android.os.Process;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class ss3 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f15678a;

    /* JADX INFO: renamed from: b */
    public final Runnable f15679b;

    public /* synthetic */ ss3(int i, Runnable runnable) {
        this.f15678a = i;
        this.f15679b = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f15678a;
        Runnable runnable = this.f15679b;
        switch (i) {
            case 0:
                try {
                    runnable.run();
                } catch (Exception e) {
                    u30.m10306w(e, "Executor", "Background execution failure.");
                    return;
                }
                break;
            case 1:
                runnable.run();
                break;
            case 2:
                runnable.run();
                break;
            default:
                Process.setThreadPriority(0);
                runnable.run();
                break;
        }
    }

    public String toString() {
        int i = this.f15678a;
        Runnable runnable = this.f15679b;
        switch (i) {
            case 1:
                return runnable.toString();
            case 2:
                return runnable.toString();
            default:
                return super.toString();
        }
    }
}
