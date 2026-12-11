package androidx.media3.exoplayer.audio;

import android.media.AudioDeviceInfo;
import android.media.AudioRouting;

/* JADX INFO: renamed from: androidx.media3.exoplayer.audio.b */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0185b implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f705a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AudioTrackAudioOutput.OnRoutingChangedListenerApi24 f706b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f707c;

    public /* synthetic */ RunnableC0185b(AudioTrackAudioOutput.OnRoutingChangedListenerApi24 onRoutingChangedListenerApi24, Object obj, int i) {
        this.f705a = i;
        this.f706b = onRoutingChangedListenerApi24;
        this.f707c = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f705a;
        Object obj = this.f707c;
        AudioTrackAudioOutput.OnRoutingChangedListenerApi24 onRoutingChangedListenerApi24 = this.f706b;
        switch (i) {
            case 0:
                onRoutingChangedListenerApi24.lambda$onRoutingChanged$0((AudioDeviceInfo) obj);
                break;
            default:
                onRoutingChangedListenerApi24.lambda$onRoutingChanged$1((AudioRouting) obj);
                break;
        }
    }
}
