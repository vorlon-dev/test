package p000;

import android.os.Handler;
import android.os.Message;
import androidx.media3.common.util.ListenerSet;
import androidx.media3.common.util.StuckPlayerDetector;
import androidx.media3.exoplayer.offline.DownloadManager;
import androidx.media3.exoplayer.source.ConcatenatingMediaSource;
import androidx.media3.exoplayer.source.ConcatenatingMediaSource2;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class y50 implements Handler.Callback {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f19405a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f19406b;

    public /* synthetic */ y50(Object obj, int i) {
        this.f19405a = i;
        this.f19406b = obj;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        int i = this.f19405a;
        Object obj = this.f19406b;
        switch (i) {
            case 0:
                return ((ConcatenatingMediaSource) obj).handleMessage(message);
            case 1:
                return ((ConcatenatingMediaSource2) obj).handleMessage(message);
            case 2:
                return ((DownloadManager) obj).handleMainMessage(message);
            case 3:
                return ((ListenerSet) obj).handleMessage(message);
            default:
                return ((StuckPlayerDetector) obj).handleMessage(message);
        }
    }
}
