package p000;

import android.content.Context;
import androidx.media3.common.audio.AudioManagerCompat;
import androidx.media3.exoplayer.ExoPlayer;
import androidx.media3.exoplayer.source.preload.DefaultPreloadManager;
import androidx.media3.exoplayer.upstream.DefaultBandwidthMeter;

/* JADX INFO: renamed from: bg */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0478bg implements x94 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f1501a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Context f1502b;

    public /* synthetic */ C0478bg(Context context, int i) {
        this.f1501a = i;
        this.f1502b = context;
    }

    @Override // p000.x94
    public final Object get() {
        int i = this.f1501a;
        Context context = this.f1502b;
        switch (i) {
            case 0:
                return AudioManagerCompat.getAudioManager(context);
            case 1:
                return DefaultBandwidthMeter.getSingletonInstance(context);
            case 2:
                return DefaultPreloadManager.Builder.lambda$new$1(context);
            case 3:
                return ExoPlayer.Builder.lambda$new$0(context);
            case 4:
                return ExoPlayer.Builder.lambda$new$1(context);
            case 5:
                return ExoPlayer.Builder.lambda$new$3(context);
            case 6:
                return ExoPlayer.Builder.lambda$new$14(context);
            case 7:
                return DefaultBandwidthMeter.getSingletonInstance(context);
            default:
                return ExoPlayer.Builder.lambda$new$4(context);
        }
    }
}
