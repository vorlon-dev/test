package p000;

import androidx.media3.common.util.WakeLockManager;
import androidx.media3.common.util.WifiLockManager;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class rt4 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f15008a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ boolean f15009b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ boolean f15010c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f15011d;

    public /* synthetic */ rt4(int i, Object obj, boolean z, boolean z2) {
        this.f15008a = i;
        this.f15011d = obj;
        this.f15009b = z;
        this.f15010c = z2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f15008a;
        boolean z = this.f15010c;
        boolean z2 = this.f15009b;
        Object obj = this.f15011d;
        switch (i) {
            case 0:
                ((WakeLockManager) obj).lambda$postUpdateWakeLock$0(z2, z);
                break;
            default:
                ((WifiLockManager) obj).lambda$postUpdateWifiLock$0(z2, z);
                break;
        }
    }
}
