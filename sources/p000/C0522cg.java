package p000;

import android.media.AudioFocusRequest;
import androidx.media3.common.Format;
import androidx.media3.common.MediaItem;
import androidx.media3.common.util.ListenerSet;
import androidx.media3.datasource.DataSpec;
import androidx.media3.datasource.cache.CacheKeyFactory;
import androidx.media3.exoplayer.audio.AudioOutput;
import androidx.media3.exoplayer.audio.AudioOutputProvider;
import androidx.media3.exoplayer.source.chunk.BundledChunkExtractor;
import androidx.media3.exoplayer.upstream.CmcdConfiguration;

/* JADX INFO: renamed from: cg */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0522cg implements ListenerSet.Event, BundledChunkExtractor.ManifestFormatMerger, CacheKeyFactory, CmcdConfiguration.Factory {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f2234a;

    public /* synthetic */ C0522cg(int i) {
        this.f2234a = i;
    }

    /* JADX INFO: renamed from: d */
    public static /* bridge */ /* synthetic */ AudioFocusRequest m1944d(Object obj) {
        return (AudioFocusRequest) obj;
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ void m1945e() {
        throw new j40(5);
    }

    /* JADX INFO: renamed from: f */
    public static void m1946f(int i) {
        throw new x22(n32.m7629e(i, "An unknown field for index "));
    }

    /* JADX INFO: renamed from: g */
    public static /* synthetic */ void m1947g(int i, StringBuilder sb) {
        sb.append(i);
        throw new IllegalArgumentException(sb.toString().toString());
    }

    /* JADX INFO: renamed from: h */
    public static /* synthetic */ void m1948h(Object obj) {
        throw new AssertionError(obj);
    }

    /* JADX INFO: renamed from: i */
    public static /* synthetic */ void m1949i(String str) {
        throw new IndexOutOfBoundsException(str);
    }

    /* JADX INFO: renamed from: j */
    public static /* synthetic */ void m1950j(String str, Object obj, Object obj2, Object obj3, Object obj4) {
        throw new IllegalArgumentException(str + obj + obj2 + obj3 + obj4);
    }

    /* JADX INFO: renamed from: k */
    public static /* synthetic */ void m1951k(Object obj) {
        throw new IllegalArgumentException(obj.toString());
    }

    /* JADX INFO: renamed from: l */
    public static /* synthetic */ void m1952l(String str) {
        throw new IllegalArgumentException(str);
    }

    /* JADX INFO: renamed from: m */
    public static /* synthetic */ void m1953m(String str) {
        throw new IllegalStateException(str);
    }

    /* JADX INFO: renamed from: n */
    public static /* synthetic */ void m1954n(String str) {
        throw new NullPointerException(str);
    }

    @Override // androidx.media3.datasource.cache.CacheKeyFactory
    public String buildCacheKey(DataSpec dataSpec) {
        return CacheKeyFactory.lambda$static$0(dataSpec);
    }

    @Override // androidx.media3.exoplayer.upstream.CmcdConfiguration.Factory
    public CmcdConfiguration createCmcdConfiguration(MediaItem mediaItem) {
        return CmcdConfiguration.Factory.lambda$static$0(mediaItem);
    }

    @Override // androidx.media3.common.util.ListenerSet.Event
    public void invoke(Object obj) {
        switch (this.f2234a) {
            case 1:
                ((AudioOutput.Listener) obj).onUnderrun();
                break;
            case 2:
                ((AudioOutput.Listener) obj).onReleased();
                break;
            case 3:
                ((AudioOutput.Listener) obj).onOffloadDataRequest();
                break;
            case 4:
                ((AudioOutput.Listener) obj).onOffloadPresentationEnded();
                break;
            default:
                ((AudioOutputProvider.Listener) obj).onFormatSupportChanged();
                break;
        }
    }

    @Override // androidx.media3.exoplayer.source.chunk.BundledChunkExtractor.ManifestFormatMerger
    public Format merge(Format format, Format format2) {
        return BundledChunkExtractor.ManifestFormatMerger.lambda$static$0(format, format2);
    }
}
