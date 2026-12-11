package p000;

import com.zen.music.zenmusic.dsp.core.models.FilterType;
import io.flutter.plugins.firebase.analytics.FirebaseAnalyticsHostApi;
import io.flutter.plugins.firebase.auth.FirebaseAuthHostApi;
import io.flutter.plugins.firebase.auth.FirebaseAuthUserHostApi;
import io.flutter.plugins.firebase.core.FirebaseAppHostApi;
import io.flutter.plugins.firebase.core.FirebaseCoreHostApi;
import io.flutter.plugins.firebase.crashlytics.generated.FirebaseCrashlyticsHostApi;
import io.ktor.http.Cookie;
import io.ktor.http.CookieDateParser;
import io.ktor.http.FileContentTypeKt;
import io.ktor.util.date.GMTDate;
import java.lang.annotation.Annotation;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class v90 implements l91 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f17540a;

    public /* synthetic */ v90(int i) {
        this.f17540a = i;
    }

    @Override // p000.l91
    public final Object invoke() {
        switch (this.f17540a) {
            case 0:
                return Cookie._childSerializers$_anonymous_();
            case 1:
                return Cookie._childSerializers$_anonymous_$0();
            case 2:
                return CookieDateParser.parse$lambda$5();
            case 3:
                return CookieDateParser.parse$lambda$6();
            case 4:
                return CookieDateParser.parse$lambda$7();
            case 5:
                return CookieDateParser.parse$lambda$8();
            case 6:
                return CookieDateParser.parse$lambda$9();
            case 7:
                return new C0020ae(e74.f4140a, 0);
            case 8:
                return Unit.INSTANCE;
            case 9:
                return new C0020ae(e74.f4140a, 0);
            case 10:
                return new C0020ae(AbstractC2860u4.Companion.serializer(), 0);
            case 11:
                return new iu3("com.music.innertube.models.Endpoint", fm3.m3701a(yr0.class), new d42[]{fm3.m3701a(C3012xq.class), fm3.m3701a(pj0.class), fm3.m3701a(oj0.class), fm3.m3701a(ux0.class), fm3.m3701a(sj3.class), fm3.m3701a(mu3.class), fm3.m3701a(z04.class), fm3.m3701a(qf4.class), fm3.m3701a(fu4.class)}, new r42[]{C2803sq.INSTANCE, mj0.INSTANCE, nj0.INSTANCE, tx0.INSTANCE, pj3.INSTANCE, lu3.INSTANCE, y04.INSTANCE, pf4.INSTANCE, au4.INSTANCE}, new Annotation[0]);
            case 12:
                return new C0020ae(e74.f4140a, 0);
            case 13:
                return new C0020ae(wx0.INSTANCE, 0);
            case 14:
                return FileContentTypeKt.contentTypesByExtensions_delegate$lambda$1();
            case 15:
                return FileContentTypeKt.extensionsByContentType_delegate$lambda$3();
            case 16:
                return FilterType._init_$_anonymous_();
            case 17:
                return FirebaseAnalyticsHostApi.Companion.codec_delegate$lambda$0();
            case 18:
                return FirebaseAppHostApi.Companion.codec_delegate$lambda$0();
            case 19:
                return FirebaseAuthHostApi.Companion.codec_delegate$lambda$0();
            case 20:
                return FirebaseAuthUserHostApi.Companion.codec_delegate$lambda$0();
            case 21:
                return FirebaseCoreHostApi.Companion.codec_delegate$lambda$0();
            case 22:
                return FirebaseCrashlyticsHostApi.Companion.codec_delegate$lambda$0();
            case 23:
                return Unit.INSTANCE;
            case 24:
                return Unit.INSTANCE;
            case 25:
                return Unit.INSTANCE;
            case 26:
                return Unit.INSTANCE;
            case 27:
                return Unit.INSTANCE;
            case 28:
                return GMTDate._childSerializers$_anonymous_();
            default:
                return GMTDate._childSerializers$_anonymous_$0();
        }
    }
}
