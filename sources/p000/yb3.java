package p000;

import android.content.Context;
import io.flutter.plugins.videoplayer.VideoAsset;
import io.flutter.plugins.videoplayer.VideoPlayerOptions;
import io.flutter.plugins.videoplayer.platformview.PlatformViewVideoPlayer;
import io.flutter.plugins.videoplayer.texture.TextureVideoPlayer;
import okhttp3.Address;
import okhttp3.CertificatePinner;
import okhttp3.Handshake;
import okhttp3.internal.tls.CertificateChainCleaner;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class yb3 implements l91 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f19565a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f19566b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f19567c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f19568d;

    public /* synthetic */ yb3(Object obj, Object obj2, Object obj3, int i) {
        this.f19565a = i;
        this.f19566b = obj;
        this.f19567c = obj2;
        this.f19568d = obj3;
    }

    @Override // p000.l91
    public final Object invoke() {
        int i = this.f19565a;
        Object obj = this.f19568d;
        Object obj2 = this.f19567c;
        Object obj3 = this.f19566b;
        switch (i) {
            case 0:
                return PlatformViewVideoPlayer.Companion.create$lambda$0((Context) obj3, (VideoPlayerOptions) obj2, (VideoAsset) obj);
            case 1:
                return TextureVideoPlayer.Companion.create$lambda$0((Context) obj3, (VideoPlayerOptions) obj2, (VideoAsset) obj);
            default:
                CertificateChainCleaner certificateChainCleaner = ((CertificatePinner) obj3).f11957b;
                certificateChainCleaner.getClass();
                return certificateChainCleaner.mo8505a(((Address) obj).f11911i.f12027d, ((Handshake) obj2).m8201a());
        }
    }
}
