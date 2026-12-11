package androidx.media3.exoplayer;

import android.util.Pair;
import androidx.media3.exoplayer.drm.KeyRequestInfo;
import androidx.media3.exoplayer.source.MediaSource;
import p000.er1;

/* JADX INFO: renamed from: androidx.media3.exoplayer.w */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0377w implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f914a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f915b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f916c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f917d;

    public /* synthetic */ RunnableC0377w(Object obj, Object obj2, Object obj3, int i) {
        this.f914a = i;
        this.f915b = obj;
        this.f916c = obj2;
        this.f917d = obj3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f914a;
        Object obj = this.f917d;
        Object obj2 = this.f916c;
        Object obj3 = this.f915b;
        switch (i) {
            case 0:
                ((MediaPeriodQueue) obj3).lambda$notifyQueueUpdate$0((er1) obj2, (MediaSource.MediaPeriodId) obj);
                break;
            case 1:
                ((MediaSourceList.ForwardingEventListener) obj3).lambda$onDrmKeysLoaded$7((Pair) obj2, (KeyRequestInfo) obj);
                break;
            default:
                ((MediaSourceList.ForwardingEventListener) obj3).lambda$onDrmSessionManagerError$8((Pair) obj2, (Exception) obj);
                break;
        }
    }
}
