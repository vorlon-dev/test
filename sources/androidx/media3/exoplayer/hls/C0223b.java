package androidx.media3.exoplayer.hls;

import androidx.media3.common.util.Consumer;
import androidx.media3.exoplayer.PlayerMessage;

/* JADX INFO: renamed from: androidx.media3.exoplayer.hls.b */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0223b implements Consumer, PlayerMessage.Target {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f759a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f760b;

    public /* synthetic */ C0223b(Object obj, int i) {
        this.f759a = i;
        this.f760b = obj;
    }

    @Override // androidx.media3.common.util.Consumer
    public void accept(Object obj) {
        int i = this.f759a;
        Object obj2 = this.f760b;
        switch (i) {
            case 0:
                HlsInterstitialsAdsLoader.lambda$startLoadingAssetList$5((HlsInterstitialsAdsLoader.AssetListData) obj2, (HlsInterstitialsAdsLoader.Listener) obj);
                break;
            default:
                ((HlsInterstitialsAdsLoader.LoaderCallback) obj2).lambda$onLoadCompleted$0((HlsInterstitialsAdsLoader.Listener) obj);
                break;
        }
    }

    @Override // androidx.media3.exoplayer.PlayerMessage.Target
    public void handleMessage(int i, Object obj) {
        ((HlsInterstitialsAdsLoader.RunnableAtPosition) this.f760b).run();
    }
}
