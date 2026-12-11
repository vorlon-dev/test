package androidx.media3.exoplayer.hls;

import androidx.media3.common.Player;
import androidx.media3.common.util.Consumer;
import androidx.media3.exoplayer.ExoPlayer;

/* JADX INFO: renamed from: androidx.media3.exoplayer.hls.e */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0226e implements Consumer {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f767a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f768b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f769c;

    public /* synthetic */ C0226e(int i, Object obj, Object obj2) {
        this.f767a = i;
        this.f768b = obj;
        this.f769c = obj2;
    }

    @Override // androidx.media3.common.util.Consumer
    public final void accept(Object obj) {
        int i = this.f767a;
        Object obj2 = this.f769c;
        Object obj3 = this.f768b;
        switch (i) {
            case 0:
                HlsInterstitialsAdsLoader.PlayerListener.lambda$onPositionDiscontinuity$1((Player.PositionInfo) obj3, obj2, (HlsInterstitialsAdsLoader.Listener) obj);
                break;
            case 1:
                HlsInterstitialsAdsLoader.PlayerListener.lambda$onPositionDiscontinuity$2((Player.PositionInfo) obj3, obj2, (HlsInterstitialsAdsLoader.Listener) obj);
                break;
            case 2:
                HlsInterstitialsAdsLoader.PlayerListener.lambda$onPositionDiscontinuity$3((Player.PositionInfo) obj3, obj2, (HlsInterstitialsAdsLoader.Listener) obj);
                break;
            default:
                HlsInterstitialsAdsLoader.PlayerListener.lambda$onPlaybackStateChanged$4((ExoPlayer) obj3, obj2, (HlsInterstitialsAdsLoader.Listener) obj);
                break;
        }
    }
}
