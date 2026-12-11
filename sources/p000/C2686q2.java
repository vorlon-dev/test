package p000;

import ai.onnxruntime.OrtEnvironment;
import io.flutter.plugins.videoplayer.AndroidVideoPlayerApi;
import io.ktor.client.plugins.cache.storage.CacheStorage;
import io.ktor.client.request.ClientUpgradeContent;
import io.ktor.http.content.BlockingBridgeKt;
import io.ktor.util.date.DateJvmKt;
import java.lang.annotation.Annotation;
import kotlin.Unit;
import kotlinx.serialization.builtins.BuiltinSerializersKt;

/* JADX INFO: renamed from: q2 */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C2686q2 implements l91 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f13815a;

    public /* synthetic */ C2686q2(int i) {
        this.f13815a = i;
    }

    @Override // p000.l91
    public final Object invoke() {
        switch (this.f13815a) {
            case 0:
                return Long.valueOf(DateJvmKt.getTimeMillis());
            case 1:
                return new C0020ae(C2548n3.INSTANCE, 0);
            case 2:
                return new iu3("com.music.innertube.models.body.Action", fm3.m3701a(AbstractC2860u4.class), new d42[]{fm3.m3701a(C0458b4.class), fm3.m3701a(C1299d4.class), fm3.m3701a(C1414f4.class), fm3.m3701a(C2352j4.class), fm3.m3701a(C2447l4.class), fm3.m3701a(C2549n4.class), fm3.m3701a(C2821t4.class)}, new r42[]{C0006a4.INSTANCE, C0505c4.INSTANCE, C1343e4.INSTANCE, C1465g4.INSTANCE, C2400k4.INSTANCE, C2508m4.INSTANCE, C2590o4.INSTANCE}, new Annotation[0]);
            case 3:
                return new C0020ae(C3080z6.INSTANCE, 0);
            case 4:
                return OrtEnvironment.getEnvironment();
            case 5:
                return AndroidVideoPlayerApi.Companion.codec_delegate$lambda$0();
            case 6:
                return BlockingBridgeKt.isParkingAllowedFunction_delegate$lambda$0();
            case 7:
                return new C0020ae(C1452fs.INSTANCE, 0);
            case 8:
                return new C0020ae(cf1.INSTANCE, 0);
            case 9:
                return new C0020ae(v80.INSTANCE, 0);
            case 10:
                return new C0020ae(qq2.INSTANCE, 0);
            case 11:
                return new C0020ae(v80.INSTANCE, 0);
            case 12:
                return new C0020ae(jv3.INSTANCE, 0);
            case 13:
                return new C0020ae(v80.INSTANCE, 0);
            case 14:
                return new C0020ae(C2432kr.INSTANCE, 0);
            case 15:
                return new C0020ae(C2883ur.INSTANCE, 0);
            case 16:
                return new C0020ae(qq2.INSTANCE, 0);
            case 17:
                return new C0020ae(BuiltinSerializersKt.m6900b(bc4.INSTANCE), 0);
            case 18:
                return CacheStorage.Companion.Unlimited$lambda$0();
            case 19:
                return Unit.INSTANCE;
            case 20:
                return Unit.INSTANCE;
            case 21:
                return ClientUpgradeContent.content_delegate$lambda$0();
            case 22:
                return new C0020ae(v20.INSTANCE, 0);
            case 23:
                return new C0020ae(b20.INSTANCE, 0);
            case 24:
                return new C0020ae(y20.INSTANCE, 0);
            case 25:
                return new C0020ae(y20.INSTANCE, 0);
            case 26:
                return new C0020ae(n30.INSTANCE, 0);
            case 27:
                return new em3(fm3.m3701a(String.class), e74.f4140a);
            case 28:
                return new C0020ae(q90.INSTANCE, 0);
            default:
                return new C0020ae(qq2.INSTANCE, 0);
        }
    }
}
