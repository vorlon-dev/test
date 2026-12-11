package p000;

import androidx.media3.exoplayer.audio.AudioRendererEventListener;
import androidx.media3.exoplayer.offline.DownloadHelper;
import androidx.media3.exoplayer.source.preload.PreCacheHelper;
import com.google.firebase.firestore.core.FirestoreClient;
import io.flutter.plugin.common.EventChannel;

/* JADX INFO: renamed from: lg */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC2468lg implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f9883a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ boolean f9884b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f9885c;

    public /* synthetic */ RunnableC2468lg(int i, Object obj, boolean z) {
        this.f9883a = i;
        this.f9885c = obj;
        this.f9884b = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f9883a;
        boolean z = this.f9884b;
        Object obj = this.f9885c;
        switch (i) {
            case 0:
                ((AudioRendererEventListener.EventDispatcher) obj).lambda$skipSilenceEnabledChanged$7(z);
                break;
            case 1:
                ((DownloadHelper) obj).lambda$onMediaPrepared$2(z);
                break;
            case 2:
                EventChannel.EventSink eventSink = ((uy0) obj).f17354v;
                if (eventSink != null) {
                    eventSink.success(Boolean.valueOf(z));
                }
                break;
            case 3:
                ((FirestoreClient) obj).lambda$setIndexAutoCreationEnabled$23(z);
                break;
            default:
                ((PreCacheHelper) obj).lambda$release$2(z);
                break;
        }
    }
}
