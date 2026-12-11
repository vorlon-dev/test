package p000;

import androidx.media3.exoplayer.audio.AudioRendererEventListener;
import com.google.firebase.firestore.local.LocalStore;
import com.zen.music.zenmusic.DiagnosticsLogCapture;

/* JADX INFO: renamed from: gg */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC1480gg implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f5850a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f5851b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f5852c;

    public /* synthetic */ RunnableC1480gg(int i, DiagnosticsLogCapture.C12581 c12581) {
        this.f5850a = 1;
        this.f5851b = i;
        this.f5852c = c12581;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f5850a;
        int i2 = this.f5851b;
        Object obj = this.f5852c;
        switch (i) {
            case 0:
                ((AudioRendererEventListener.EventDispatcher) obj).lambda$audioSessionIdChanged$12(i2);
                break;
            case 1:
                DiagnosticsLogCapture.C12581.onListen$lambda$0(i2, (DiagnosticsLogCapture.C12581) obj);
                break;
            default:
                ((LocalStore) obj).lambda$releaseTarget$17(i2);
                break;
        }
    }

    public /* synthetic */ RunnableC1480gg(Object obj, int i, int i2) {
        this.f5850a = i2;
        this.f5852c = obj;
        this.f5851b = i;
    }
}
