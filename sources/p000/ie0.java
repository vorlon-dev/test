package p000;

import android.app.Notification;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import androidx.work.impl.foreground.SystemForegroundService;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class ie0 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f7151a = 1;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f7152b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f7153c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Parcelable f7154d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Object f7155e;

    public ie0(SystemForegroundService systemForegroundService, int i, Notification notification, int i2) {
        this.f7155e = systemForegroundService;
        this.f7152b = i;
        this.f7154d = notification;
        this.f7153c = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f7151a;
        int i2 = this.f7152b;
        Parcelable parcelable = this.f7154d;
        Object obj = this.f7155e;
        int i3 = this.f7153c;
        switch (i) {
            case 0:
                ((ke0) obj).f9135b.onActivityResized(i2, i3, (Bundle) parcelable);
                break;
            default:
                SystemForegroundService systemForegroundService = (SystemForegroundService) obj;
                Notification notification = (Notification) parcelable;
                int i4 = Build.VERSION.SDK_INT;
                if (i4 >= 31) {
                    ib4.m4897a(systemForegroundService, i2, notification, i3);
                } else if (i4 < 29) {
                    systemForegroundService.startForeground(i2, notification);
                } else {
                    hb4.m4469a(systemForegroundService, i2, notification, i3);
                }
                break;
        }
    }

    public ie0(ke0 ke0Var, int i, int i2, Bundle bundle) {
        this.f7155e = ke0Var;
        this.f7152b = i;
        this.f7153c = i2;
        this.f7154d = bundle;
    }
}
