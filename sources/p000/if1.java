package p000;

import android.app.ActivityManager;
import android.util.Log;
import java.net.ProxySelector;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class if1 implements x94 {

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ if1 f7170b = new if1(2);

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ if1 f7171c = new if1(3);

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f7172a;

    public /* synthetic */ if1(int i) {
        this.f7172a = i;
    }

    @Override // p000.x94
    public final Object get() {
        switch (this.f7172a) {
            case 0:
                return new p64();
            case 1:
                return ProxySelector.getDefault();
            case 2:
                Object obj = ay5.f1212j;
                ScheduledExecutorService scheduledExecutorServiceNewSingleThreadScheduledExecutor = Executors.newSingleThreadScheduledExecutor(do3.f3825b);
                return scheduledExecutorServiceNewSingleThreadScheduledExecutor instanceof um2 ? (um2) scheduledExecutorServiceNewSingleThreadScheduledExecutor : new um2(scheduledExecutorServiceNewSingleThreadScheduledExecutor);
            default:
                ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
                boolean z = false;
                try {
                    ActivityManager.getMyMemoryState(runningAppProcessInfo);
                    int i = runningAppProcessInfo.importance;
                    StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 17);
                    sb.append("Memory state is: ");
                    sb.append(i);
                    Log.i("PhenotypeProcessReaper", sb.toString());
                    if (runningAppProcessInfo.importance >= 400) {
                        z = true;
                    }
                } catch (RuntimeException e) {
                    Log.w("PhenotypeProcessReaper", "Failed to retrieve memory state, not killing process.", e);
                }
                return new Boolean(z);
        }
    }
}
