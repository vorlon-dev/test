package p000;

import android.content.Context;
import android.util.Log;
import android.view.SurfaceView;
import androidx.media3.common.DebugViewProvider;
import androidx.media3.common.Metadata;
import androidx.media3.common.audio.DefaultGainProvider;
import androidx.media3.common.text.CueGroup;
import androidx.media3.common.util.Consumer;
import androidx.media3.exoplayer.DefaultRendererCapabilitiesList;
import androidx.media3.exoplayer.drm.DrmSessionEventListener;
import androidx.media3.exoplayer.drm.DrmSessionManager;
import androidx.media3.exoplayer.hls.HlsDataSourceFactory;
import androidx.media3.exoplayer.hls.playlist.DefaultHlsPlaylistTracker;
import androidx.media3.exoplayer.hls.playlist.HlsPlaylistParserFactory;
import androidx.media3.exoplayer.hls.playlist.HlsPlaylistTracker;
import androidx.media3.exoplayer.metadata.MetadataOutput;
import androidx.media3.exoplayer.offline.DownloadHelper;
import androidx.media3.exoplayer.source.preload.DefaultPreloadManager;
import androidx.media3.exoplayer.text.TextOutput;
import androidx.media3.exoplayer.trackselection.DefaultTrackSelector;
import androidx.media3.exoplayer.trackselection.TrackSelector;
import androidx.media3.exoplayer.upstream.CmcdConfiguration;
import androidx.media3.exoplayer.upstream.LoadErrorHandlingPolicy;
import androidx.media3.extractor.DefaultExtractorsFactory;
import com.google.firebase.concurrent.ExecutorsRegistrar;
import java.lang.reflect.Constructor;
import java.nio.charset.Charset;
import java.util.Set;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ff0 implements hk4, DebugViewProvider, Consumer, DefaultExtractorsFactory.ExtensionLoader.ConstructorSupplier, DefaultGainProvider.FadeProvider, HlsPlaylistTracker.Factory, TrackSelector.InvalidationListener, TrackSelector.Factory, TextOutput, MetadataOutput, h50, DrmSessionManager.DrmSessionReference {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f4974a;

    public /* synthetic */ ff0(et0 et0Var) {
        this.f4974a = 27;
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ void m3608c(int i, String str) {
        throw new IllegalArgumentException((str + i + '.').toString());
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ void m3609d(Object obj, String str) {
        throw new IllegalStateException(str + obj + '\'');
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ void m3610e(String str, Object obj, Object obj2, Object obj3) {
        throw new IllegalArgumentException(str + obj + obj2 + obj3);
    }

    /* JADX INFO: renamed from: f */
    public static /* synthetic */ void m3611f(Object obj, String str) {
        throw new IllegalStateException((str + obj).toString());
    }

    @Override // androidx.media3.common.util.Consumer
    public void accept(Object obj) {
        DrmSessionEventListener.EventDispatcher eventDispatcher = (DrmSessionEventListener.EventDispatcher) obj;
        switch (this.f4974a) {
            case 3:
                eventDispatcher.drmKeysRemoved();
                break;
            default:
                eventDispatcher.drmKeysRestored();
                break;
        }
    }

    @Override // p000.hk4
    public Object apply(Object obj) {
        switch (this.f4974a) {
            case 1:
                ug0.f16999b.getClass();
                return zc0.f20426a.m6875u((xc0) obj).getBytes(Charset.forName("UTF-8"));
            default:
                String strM6875u = ky3.f9540b.m6875u((jy3) obj);
                strM6875u.getClass();
                Log.d("FirebaseSessions", "Session Event Type: SESSION_START");
                byte[] bytes = strM6875u.getBytes(C2542my.f10865b);
                bytes.getClass();
                return bytes;
        }
    }

    @Override // androidx.media3.exoplayer.trackselection.TrackSelector.Factory
    public TrackSelector createTrackSelector(Context context) {
        return new DefaultTrackSelector(context);
    }

    @Override // androidx.media3.exoplayer.hls.playlist.HlsPlaylistTracker.Factory
    public HlsPlaylistTracker createTracker(HlsDataSourceFactory hlsDataSourceFactory, LoadErrorHandlingPolicy loadErrorHandlingPolicy, HlsPlaylistParserFactory hlsPlaylistParserFactory, CmcdConfiguration cmcdConfiguration, x94 x94Var) {
        return new DefaultHlsPlaylistTracker(hlsDataSourceFactory, loadErrorHandlingPolicy, hlsPlaylistParserFactory, cmcdConfiguration, x94Var);
    }

    @Override // androidx.media3.extractor.DefaultExtractorsFactory.ExtensionLoader.ConstructorSupplier
    public Constructor getConstructor() {
        switch (this.f4974a) {
            case 5:
                return DefaultExtractorsFactory.getFlacExtractorConstructor();
            default:
                return DefaultExtractorsFactory.getMidiExtractorConstructor();
        }
    }

    @Override // androidx.media3.common.DebugViewProvider
    public SurfaceView getDebugPreviewSurfaceView(int i, int i2) {
        return DebugViewProvider.lambda$static$0(i, i2);
    }

    @Override // androidx.media3.common.audio.DefaultGainProvider.FadeProvider
    public float getGainFactorAt(long j, long j2) {
        switch (this.f4974a) {
            case 7:
                return DefaultGainProvider.lambda$static$0(j, j2);
            case 8:
                return DefaultGainProvider.lambda$static$1(j, j2);
            case 9:
                return DefaultGainProvider.lambda$static$2(j, j2);
            default:
                return DefaultGainProvider.lambda$static$3(j, j2);
        }
    }

    @Override // androidx.media3.exoplayer.text.TextOutput
    public void onCues(CueGroup cueGroup) {
        DefaultRendererCapabilitiesList.Factory.lambda$createRendererCapabilitiesList$0(cueGroup);
    }

    @Override // androidx.media3.exoplayer.metadata.MetadataOutput
    public void onMetadata(Metadata metadata) {
        DefaultRendererCapabilitiesList.Factory.lambda$createRendererCapabilitiesList$1(metadata);
    }

    @Override // androidx.media3.exoplayer.trackselection.TrackSelector.InvalidationListener
    public void onTrackSelectionsInvalidated() {
        switch (this.f4974a) {
            case 12:
                DefaultPreloadManager.lambda$new$0();
                break;
            default:
                DownloadHelper.lambda$new$0();
                break;
        }
    }

    @Override // p000.h50
    /* JADX INFO: renamed from: p */
    public Object mo146p(mj4 mj4Var) {
        switch (this.f4974a) {
            case 17:
                Set setMo3311d = mj4Var.mo3311d(mj3.m7512a(C2473ll.class));
                kd1 kd1Var = kd1.f9106c;
                if (kd1Var == null) {
                    synchronized (kd1.class) {
                        try {
                            kd1Var = kd1.f9106c;
                            if (kd1Var == null) {
                                kd1Var = new kd1(0);
                                kd1.f9106c = kd1Var;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                        break;
                    }
                }
                return new jk0(setMo3311d, kd1Var);
            case 28:
                return (ScheduledExecutorService) ExecutorsRegistrar.f2692a.get();
            default:
                return (ScheduledExecutorService) ExecutorsRegistrar.f2694c.get();
        }
    }

    @Override // androidx.media3.exoplayer.drm.DrmSessionManager.DrmSessionReference
    public void release() {
        DrmSessionManager.DrmSessionReference.lambda$static$0();
    }

    public /* synthetic */ ff0(int i) {
        this.f4974a = i;
    }
}
