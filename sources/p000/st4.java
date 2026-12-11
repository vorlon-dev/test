package p000;

import androidx.media3.common.util.WakeLockManager;
import androidx.media3.common.util.WifiLockManager;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class st4 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f15693a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AtomicBoolean f15694b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ boolean f15695c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ boolean f15696d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Object f15697e;

    public /* synthetic */ st4(Object obj, AtomicBoolean atomicBoolean, boolean z, boolean z2, int i) {
        this.f15693a = i;
        this.f15697e = obj;
        this.f15694b = atomicBoolean;
        this.f15695c = z;
        this.f15696d = z2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f15693a;
        boolean z = this.f15696d;
        boolean z2 = this.f15695c;
        AtomicBoolean atomicBoolean = this.f15694b;
        Object obj = this.f15697e;
        switch (i) {
            case 0:
                ((WakeLockManager) obj).lambda$postUpdateWakeLock$2(atomicBoolean, z2, z);
                break;
            default:
                ((WifiLockManager) obj).lambda$postUpdateWifiLock$2(atomicBoolean, z2, z);
                break;
        }
    }
}
