package androidx.work.impl.foreground;

import android.app.Notification;

/* JADX INFO: renamed from: androidx.work.impl.foreground.a */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC0436a implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f1012a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Notification f1013b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ SystemForegroundService f1014c;

    public RunnableC0436a(SystemForegroundService systemForegroundService, int i, Notification notification) {
        this.f1014c = systemForegroundService;
        this.f1012a = i;
        this.f1013b = notification;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f1014c.mNotificationManager.notify(this.f1012a, this.f1013b);
    }
}
