package androidx.work.impl.foreground;

/* JADX INFO: renamed from: androidx.work.impl.foreground.b */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC0437b implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f1015a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ SystemForegroundService f1016b;

    public RunnableC0437b(SystemForegroundService systemForegroundService, int i) {
        this.f1016b = systemForegroundService;
        this.f1015a = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f1016b.mNotificationManager.cancel(this.f1015a);
    }
}
