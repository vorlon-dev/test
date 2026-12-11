package p000;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.graphics.Typeface;
import androidx.media3.common.SimpleBasePlayer;
import androidx.media3.common.Timeline;
import androidx.media3.common.VideoSize;
import androidx.media3.common.util.NetworkTypeObserver;
import androidx.media3.common.util.Util;
import androidx.media3.common.util.WakeLockManager;
import androidx.media3.common.util.WifiLockManager;
import androidx.media3.exoplayer.CodecParameters;
import androidx.media3.exoplayer.drm.OfflineLicenseHelper;
import androidx.media3.exoplayer.source.preload.PreloadMediaSource;
import androidx.media3.exoplayer.video.VideoRendererEventListener;
import androidx.media3.exoplayer.video.spherical.SphericalGLSurfaceView;
import androidx.webkit.WebViewCompat;
import androidx.webkit.WebViewStartUpResult;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.firebase.firestore.remote.ConnectivityMonitor;
import com.google.firebase.firestore.remote.RemoteStore;
import com.zen.music.zenmusic.ZenWallPlugin;
import io.flutter.plugin.common.EventChannel;
import io.flutter.plugin.common.MethodChannel;
import java.util.HashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class ul2 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f17067a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f17068b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f17069c;

    public /* synthetic */ ul2(int i, Object obj, Object obj2) {
        this.f17067a = i;
        this.f17068b = obj;
        this.f17069c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f17067a) {
            case 0:
                MethodChannel.Result result = ((wl2) this.f17068b).f18438a;
                try {
                    result.success(this.f17069c);
                    return;
                } catch (OutOfMemoryError unused) {
                    result.error("out_of_memory", "Selected files are too large to load into memory.", null);
                    return;
                }
            case 1:
                ((NetworkTypeObserver) this.f17068b).lambda$new$0((Context) this.f17069c);
                return;
            case 2:
                ((OfflineLicenseHelper) this.f17068b).lambda$releaseManagerOnHandlerThread$4((a04) this.f17069c);
                return;
            case 3:
                ((PreloadMediaSource) this.f17068b).lambda$onChildSourceInfoRefreshed$2((Timeline) this.f17069c);
                return;
            case 4:
                ((lg3) this.f17068b).onExecuted((gx4) this.f17069c, false);
                return;
            case 5:
                ((EventChannel.EventSink) this.f17068b).success(this.f17069c);
                return;
            case 6:
                ((RemoteStore) this.f17068b).lambda$new$0((ConnectivityMonitor.NetworkStatus) this.f17069c);
                return;
            case 7:
                ao3 ao3Var = (ao3) this.f17068b;
                CountDownLatch countDownLatch = (CountDownLatch) this.f17069c;
                try {
                    bl4.m1521a().f1626d.m7524c(((C1393em) ao3Var.f1033h.f18165b).m3423b(wf3.f18292c), 1);
                    break;
                } catch (Exception unused2) {
                }
                countDownLatch.countDown();
                return;
            case 8:
                ((C0472bc) this.f17068b).m1399b((Typeface) this.f17069c);
                return;
            case 9:
                ((SimpleBasePlayer) this.f17068b).lambda$updateStateForPendingOperation$64((ListenableFuture) this.f17069c);
                return;
            case 10:
                ((SphericalGLSurfaceView) this.f17068b).lambda$onSurfaceTextureAvailable$1((SurfaceTexture) this.f17069c);
                return;
            case 11:
                Runnable runnable = (Runnable) this.f17068b;
                zg0 zg0Var = (zg0) this.f17069c;
                HashMap map = g54.f5635c;
                try {
                    runnable.run();
                    synchronized (g54.f5637e) {
                        g54.f5634B--;
                        g54.m4055f(zg0Var);
                        break;
                    }
                    return;
                } catch (Throwable th) {
                    synchronized (g54.f5637e) {
                        g54.f5634B--;
                        g54.m4055f(zg0Var);
                        throw th;
                    }
                }
            case 12:
                Util.lambda$transformFutureAsync$1((a04) this.f17068b, (ListenableFuture) this.f17069c);
                return;
            case 13:
                ((VideoRendererEventListener.EventDispatcher) this.f17068b).lambda$decoderReleased$7((String) this.f17069c);
                return;
            case 14:
                ((VideoRendererEventListener.EventDispatcher) this.f17068b).lambda$videoSizeChanged$5((VideoSize) this.f17069c);
                return;
            case 15:
                ((VideoRendererEventListener.EventDispatcher) this.f17068b).lambda$videoCodecError$9((Exception) this.f17069c);
                return;
            case 16:
                ((VideoRendererEventListener.EventDispatcher) this.f17068b).lambda$videoCodecParametersChanged$10((CodecParameters) this.f17069c);
                return;
            case 17:
                ((WakeLockManager) this.f17068b).lambda$postUpdateWakeLock$1((AtomicBoolean) this.f17069c);
                return;
            case 18:
                ((WebViewCompat.WebViewStartUpCallback) this.f17068b).onSuccess((WebViewStartUpResult) this.f17069c);
                return;
            case 19:
                ((WifiLockManager) this.f17068b).lambda$postUpdateWifiLock$1((AtomicBoolean) this.f17069c);
                return;
            case 20:
                ex4 ex4Var = (ex4) this.f17068b;
                b04 b04Var = (b04) this.f17069c;
                if (ex4Var.f4649a.f17384a instanceof C3068z) {
                    b04Var.cancel(true);
                    return;
                } else {
                    b04Var.m1306k(ex4Var.f4652d.mo1167a());
                    return;
                }
            case 21:
                by4 by4Var = (by4) this.f17068b;
                ListenableFuture listenableFuture = (ListenableFuture) this.f17069c;
                if (by4Var.f1872E.f17384a instanceof C3068z) {
                    listenableFuture.cancel(true);
                    return;
                }
                return;
            default:
                ZenWallPlugin.register$lambda$0$0$answer$0((yl3) this.f17068b, (l91) this.f17069c);
                return;
        }
    }
}
