package p000;

import androidx.media3.exoplayer.video.PlaybackVideoGraphWrapper;
import androidx.webkit.WebStorageCompat;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: od */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ExecutorC2605od implements Executor {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f11741a;

    public /* synthetic */ ExecutorC2605od(int i) {
        this.f11741a = i;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        switch (this.f11741a) {
            case 0:
                C2652pd.m8829F().f13340o.f5111p.execute(runnable);
                break;
            case 1:
                runnable.run();
                break;
            case 2:
                PlaybackVideoGraphWrapper.lambda$static$0(runnable);
                break;
            case 3:
                WebStorageCompat.lambda$deleteBrowsingDataForSite$1(runnable);
                break;
            default:
                WebStorageCompat.lambda$deleteBrowsingData$0(runnable);
                break;
        }
    }
}
