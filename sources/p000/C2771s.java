package p000;

import android.util.Log;
import com.google.firebase.firestore.model.MutableDocument;
import com.google.firebase.firestore.pipeline.Expression;
import io.flutter.plugins.firebase.auth.FlutterFirebaseAuthUser;
import io.ktor.client.HttpClient;
import io.ktor.client.HttpClientConfig;
import io.ktor.client.HttpClientKt;
import io.ktor.client.engine.HttpClientEngine;
import io.ktor.client.engine.okhttp.OkHttpEngine;
import io.ktor.client.engine.okhttp.OkHttpSSESession;
import io.ktor.client.plugins.DefaultResponseValidationKt;
import io.ktor.client.plugins.HttpCallValidatorConfig;
import io.ktor.client.plugins.HttpClientPlugin;
import io.ktor.client.plugins.HttpRequestLifecycleKt;
import io.ktor.client.plugins.HttpRequestRetryKt;
import io.ktor.client.plugins.HttpTimeoutKt;
import io.ktor.client.plugins.observer.ResponseObserverConfig;
import io.ktor.client.plugins.observer.ResponseObserverKt;
import io.ktor.client.plugins.sse.DefaultClientSSESession;
import io.ktor.client.request.HttpRequestBuilder;
import io.ktor.http.CodecsKt;
import io.ktor.http.ContentType;
import io.ktor.http.MimesKt;
import io.ktor.http.cio.CIOHeaders;
import io.ktor.http.cio.MultipartEvent;
import io.ktor.websocket.PingPongKt;
import java.io.File;
import java.io.IOException;
import java.util.TimeZone;
import kotlin.Unit;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import okhttp3.ResponseBody;
import okhttp3.internal._UtilJvmKt;
import okhttp3.internal.cache.DiskLruCache;

/* JADX INFO: renamed from: s */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C2771s implements n91 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f15097a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f15098b;

    public /* synthetic */ C2771s(fr2 fr2Var, er2 er2Var) {
        this.f15097a = 22;
        this.f15098b = fr2Var;
    }

    @Override // p000.n91
    public final Object invoke(Object obj) {
        int i = this.f15097a;
        Object obj2 = this.f15098b;
        switch (i) {
            case 0:
                return obj == ((AbstractC2815t) obj2) ? "(this Collection)" : String.valueOf(obj);
            case 1:
                return CIOHeaders.entries$lambda$4((CIOHeaders) obj2, ((Integer) obj).intValue());
            case 2:
                return CodecsKt.encodeURLPath$lambda$6$lambda$5((StringBuilder) obj2, ((Byte) obj).byteValue());
            case 3:
                tg0 tg0Var = (tg0) obj2;
                bb4 bb4Var = tg0Var.f16087j;
                Throwable th = (Throwable) obj;
                if (th != null) {
                    tg0Var.f16085h.m9462o(new uz0(th));
                }
                if (bb4Var.isInitialized()) {
                    ((hz0) bb4Var.getValue()).close();
                }
                return Unit.INSTANCE;
            case 4:
                return DefaultClientSSESession._init_$lambda$0((DefaultClientSSESession) obj2, (Throwable) obj);
            case 5:
                return DefaultResponseValidationKt.addDefaultResponseValidation$lambda$0((HttpClientConfig) obj2, (HttpCallValidatorConfig) obj);
            case 6:
                DiskLruCache.Companion companion = DiskLruCache.Companion;
                ((IOException) obj).getClass();
                TimeZone timeZone = _UtilJvmKt.f12194a;
                ((DiskLruCache) obj2).f12237z = true;
                return Unit.INSTANCE;
            case 7:
                return Expression.Constant.evaluateFunction$lambda$0((Expression.Constant) obj2, (MutableDocument) obj);
            case 8:
                va0 va0Var = (va0) obj;
                va0Var.getClass();
                Log.w("FirebaseSessions", "CorruptionException in session data DataStore", va0Var);
                return new fy3(((gy3) obj2).f6241a.m9709a(null), null, null);
            case 9:
                return FlutterFirebaseAuthUser.updateProfile$lambda$1((up4) obj2, (m21) obj);
            case 10:
                return FlutterFirebaseAuthUser.updatePhoneNumber$lambda$0((wa3) obj2, (m21) obj);
            case 11:
                return HttpClient._init_$lambda$0((HttpClient) obj2, (Throwable) obj);
            case 12:
                return HttpClientConfig.install$lambda$5((HttpClientPlugin) obj2, (HttpClient) obj);
            case 13:
                return HttpClientKt.HttpClient$lambda$1((HttpClientEngine) obj2, (Throwable) obj);
            case 14:
                return HttpRequestLifecycleKt.attachToClientEngineJob$lambda$1((f40) obj2, (Throwable) obj);
            case 15:
                return HttpRequestLifecycleKt.attachToClientEngineJob$lambda$2((on0) obj2, (Throwable) obj);
            case 16:
                return HttpRequestRetryKt.HttpRequestRetry$lambda$1$prepareRequest$lambda$0((HttpRequestBuilder) obj2, (Throwable) obj);
            case 17:
                return HttpTimeoutKt.applyRequestTimeout$lambda$2((n54) obj2, (Throwable) obj);
            case 18:
                return ((oh2) obj2).m8135b(((Integer) obj).intValue());
            case 19:
                return MimesKt.loadMimes$lambda$1$lambda$0((ContentType) obj2, (String) obj);
            case 20:
                File file = (File) obj;
                file.getClass();
                return new on2(file, ((s80) obj2).f15240a);
            case 21:
                return MultipartEvent.MultipartPart.release$lambda$0((MultipartEvent.MultipartPart) obj2, (Throwable) obj);
            case 22:
                ((fr2) obj2).m3857f(null);
                return Unit.INSTANCE;
            case 23:
                return OkHttpEngine.executeHttpRequest$lambda$2((ResponseBody) obj2, (Throwable) obj);
            case 24:
                return OkHttpSSESession._init_$lambda$0((OkHttpSSESession) obj2, (Throwable) obj);
            case 25:
                return PingPongKt.pinger$lambda$0((h12) obj2, (Throwable) obj);
            case 26:
                ww3 ww3Var = (ww3) obj2;
                int iIntValue = ((Integer) obj).intValue();
                return ww3Var.mo353e(iIntValue) + ": " + ww3Var.mo355g(iIntValue).mo356h();
            case 27:
                C1408ez c1408ez = (C1408ez) obj;
                c1408ez.getClass();
                C1408ez.m3484a(c1408ez, "type", BuiltinSerializersKt.serializer(a74.f140a).getDescriptor());
                C1408ez.m3484a(c1408ez, "value", t93.m9970e("kotlinx.serialization.Polymorphic<" + ((C1337dz) ((be3) obj2).f1486a).m3239f() + '>', ax3.f1185o, new ww3[0]));
                c1408ez.f4682b = mr0.f10746a;
                return Unit.INSTANCE;
            case 28:
                return ResponseObserverKt.ResponseObserver$lambda$1((ba1) obj2, (ResponseObserverConfig) obj);
            default:
                ol4 ol4Var = (ol4) obj2;
                C1408ez c1408ez2 = (C1408ez) obj;
                c1408ez2.getClass();
                C1408ez.m3484a(c1408ez2, "first", ol4Var.f12769a.getDescriptor());
                C1408ez.m3484a(c1408ez2, "second", ol4Var.f12770b.getDescriptor());
                C1408ez.m3484a(c1408ez2, "third", ol4Var.f12771c.getDescriptor());
                return Unit.INSTANCE;
        }
    }

    public /* synthetic */ C2771s(Object obj, int i) {
        this.f15097a = i;
        this.f15098b = obj;
    }
}
