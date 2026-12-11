package p000;

import androidx.media3.exoplayer.ExoPlayer;
import androidx.media3.exoplayer.source.preload.DefaultPreloadManager;
import androidx.media3.exoplayer.upstream.BandwidthMeter;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class jj0 implements x94 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f8494a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ BandwidthMeter f8495b;

    public /* synthetic */ jj0(BandwidthMeter bandwidthMeter, int i) {
        this.f8494a = i;
        this.f8495b = bandwidthMeter;
    }

    @Override // p000.x94
    public final Object get() {
        int i = this.f8494a;
        BandwidthMeter bandwidthMeter = this.f8495b;
        switch (i) {
            case 0:
                return DefaultPreloadManager.Builder.lambda$setBandwidthMeter$4(bandwidthMeter);
            case 1:
                return ExoPlayer.Builder.lambda$setBandwidthMeter$20(bandwidthMeter);
            default:
                return ExoPlayer.Builder.lambda$new$12(bandwidthMeter);
        }
    }
}
