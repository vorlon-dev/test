package p000;

import io.flutter.plugins.firebase.auth.GenerateInterfaces;
import io.flutter.plugins.firebase.auth.MultiFactoResolverHostApi;
import io.flutter.plugins.firebase.auth.MultiFactorTotpHostApi;
import io.ktor.client.HttpClientConfig;
import io.ktor.client.plugins.cache.HttpCacheEntryKt;
import io.ktor.client.plugins.cache.storage.HttpCacheStorage;
import io.ktor.client.request.HttpRequestBuilder;
import io.ktor.client.utils.HeadersUtilsKt;
import io.ktor.http.HttpHeaderValueParserKt;
import io.ktor.http.MimesKt;
import io.ktor.util.debug.IntellijIdeaDebugDetector;
import java.lang.annotation.Annotation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class cb1 implements l91 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f2153a;

    public /* synthetic */ cb1(int i) {
        this.f2153a = i;
    }

    @Override // p000.l91
    public final Object invoke() {
        switch (this.f2153a) {
            case 0:
                return GenerateInterfaces.Companion.codec_delegate$lambda$0();
            case 1:
                return new C0020ae(e74.f4140a, 0);
            case 2:
                return new C0020ae(ub1.INSTANCE, 0);
            case 3:
                return new C0020ae(bc1.INSTANCE, 0);
            case 4:
                return new C0020ae(lc1.INSTANCE, 0);
            case 5:
                return new C0020ae(rc1.INSTANCE, 0);
            case 6:
                return new C0020ae(tc1.INSTANCE, 0);
            case 7:
                return new C0020ae(cf1.INSTANCE, 0);
            case 8:
                return new C0020ae(v80.INSTANCE, 0);
            case 9:
                return HeadersUtilsKt.dropCompressionHeaders$lambda$0();
            case 10:
                return HttpCacheEntryKt.cacheExpires$lambda$0();
            case 11:
                return HttpCacheStorage.Unlimited$lambda$0();
            case 12:
                return HttpClientConfig.install$lambda$5$lambda$4();
            case 13:
                return HttpHeaderValueParserKt.parseHeaderValue$lambda$4();
            case 14:
                return HttpHeaderValueParserKt.parseHeaderValueItem$lambda$6();
            case 15:
                return HttpRequestBuilder.setCapability$lambda$0();
            case 16:
                return Boolean.valueOf(IntellijIdeaDebugDetector.isDebuggerConnected_delegate$lambda$0());
            case 17:
                return new C0020ae(k02.INSTANCE, 0);
            case 18:
                return k32.f8928b;
            case 19:
                return f32.f4757b;
            case 20:
                return d32.f3419b;
            case 21:
                return h32.f6316b;
            case 22:
                return h22.f6300b;
            case 23:
                return q72.Companion.serializer();
            case 24:
                return new iu3("com.music.innertube.models.body.LikeBody.Target", fm3.m3701a(q72.class), new d42[]{fm3.m3701a(n72.class), fm3.m3701a(p72.class)}, new r42[]{m72.INSTANCE, o72.INSTANCE}, new Annotation[0]);
            case 25:
                return new C0020ae(ti2.INSTANCE, 0);
            case 26:
                return new C0020ae(bj2.INSTANCE, 0);
            case 27:
                return MimesKt.loadMimes();
            case 28:
                return MultiFactoResolverHostApi.Companion.codec_delegate$lambda$0();
            default:
                return MultiFactorTotpHostApi.Companion.codec_delegate$lambda$0();
        }
    }
}
