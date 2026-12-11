package androidx.media3.common.util;

import android.content.Context;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: androidx.media3.common.util.b */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0135b implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f689a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f690b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f691c;

    public /* synthetic */ RunnableC0135b(int i, Object obj, Object obj2) {
        this.f689a = i;
        this.f690b = obj;
        this.f691c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f689a;
        Object obj = this.f691c;
        Object obj2 = this.f690b;
        switch (i) {
            case 0:
                ((NetworkTypeObserver.Receiver) obj2).lambda$onReceive$0((Context) obj);
                break;
            case 1:
                ((WakeLockManager.WakeLockManagerInternal) obj2).lambda$forceReleaseWakeLock$0((AtomicBoolean) obj);
                break;
            default:
                ((WifiLockManager.WifiLockManagerInternal) obj2).lambda$forceReleaseWifiLock$0((AtomicBoolean) obj);
                break;
        }
    }
}
