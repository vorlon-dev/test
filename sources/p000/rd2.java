package p000;

import android.content.Context;
import androidx.webkit.ProxyConfig;
import com.google.firebase.firestore.RealtimePipeline;
import com.google.firebase.firestore.pipeline.Ordering;
import com.google.firebase.firestore.pipeline.SortStage;
import com.google.firebase.firestore.pipeline.Stage;
import com.google.firebase.firestore.pipeline.evaluation.LogicalKt;
import com.google.firebase.firestore.pipeline.evaluation.MapsKt;
import io.ktor.client.engine.okhttp.OkHttpConfig;
import io.ktor.client.engine.okhttp.OkHttpEngine;
import io.ktor.client.plugins.UserAgentConfig;
import io.ktor.client.plugins.UserAgentKt;
import io.ktor.client.plugins.api.ClientPluginBuilder;
import io.ktor.client.plugins.observer.ResponseObserverKt;
import io.ktor.client.plugins.sse.SSEKt;
import io.ktor.http.RangesSpecifier;
import io.ktor.http.URLBuilder;
import io.ktor.http.URLBuilderKt;
import io.ktor.http.URLUtilsKt;
import io.ktor.network.sockets.SocketOptions;
import io.ktor.network.sockets.TcpSocketBuilder;
import io.ktor.network.sockets.UDPSocketBuilder;
import io.ktor.utils.p007io.LookAheadSuspendSession;
import java.util.List;
import java.util.Map;
import kotlinx.serialization.SerializersKt;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import okhttp3.OkHttpClient;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class rd2 implements n91 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f14699a;

    public /* synthetic */ rd2(mm4 mm4Var) {
        this.f14699a = 22;
    }

    @Override // p000.n91
    public final Object invoke(Object obj) {
        switch (this.f14699a) {
            case 0:
                return LogicalKt.evaluateAnd$lambda$1((List) obj);
            case 1:
                return LogicalKt.evaluateOr$lambda$3((List) obj);
            case 2:
                return LogicalKt.evaluateIsNull$lambda$13((List) obj);
            case 3:
                return LogicalKt.evaluateIsNotNull$lambda$15((List) obj);
            case 4:
                return LookAheadSuspendSession.request$lambda$0((i44) obj);
            case 5:
                return MapsKt.evaluateMap$lambda$2((List) obj);
            case 6:
                Map.Entry entry = (Map.Entry) obj;
                entry.getClass();
                Object value = entry.getValue();
                return n32.m7636l(new StringBuilder("  "), ((xe3) entry.getKey()).f18921a, " = ", value instanceof byte[] ? AbstractC2606oe.m8057L((byte[]) value, ", ", null, 56) : String.valueOf(entry.getValue()));
            case 7:
                return OkHttpConfig.config$lambda$0((OkHttpClient.Builder) obj);
            case 8:
                return OkHttpEngine.clientCache$lambda$0((OkHttpClient) obj);
            case 9:
                ((Context) obj).getClass();
                return mr0.f10746a;
            case 10:
                return Boolean.valueOf(RangesSpecifier.isValid$lambda$1((String) obj));
            case 11:
                return RealtimePipeline.canonicalId$lambda$6((Stage) obj);
            case 12:
                return ResponseObserverKt.ResponseObserver$lambda$0((ClientPluginBuilder) obj);
            case 13:
                return SSEKt.SSE$lambda$0((ClientPluginBuilder) obj);
            case 14:
                obj.getClass();
                mk3 mk3Var = nk3.f11211a;
                return Integer.valueOf(nk3.f11212b.mo7875h().nextInt(2147418112) + 65536);
            case 15:
                d42 d42Var = (d42) obj;
                d42Var.getClass();
                r42 r42VarM6892b = SerializersKt.m6892b(d42Var);
                if (r42VarM6892b != null) {
                    return r42VarM6892b;
                }
                if (lh0.m7202A(d42Var).isInterface()) {
                    return new be3(d42Var);
                }
                return null;
            case 16:
                d42 d42Var2 = (d42) obj;
                d42Var2.getClass();
                r42 r42VarM6892b2 = SerializersKt.m6892b(d42Var2);
                if (r42VarM6892b2 == null) {
                    r42VarM6892b2 = lh0.m7202A(d42Var2).isInterface() ? new be3(d42Var2) : null;
                }
                if (r42VarM6892b2 != null) {
                    return BuiltinSerializersKt.m6900b(r42VarM6892b2);
                }
                return null;
            case 17:
                return SortStage.canonicalId$lambda$0((Ordering) obj);
            case 18:
                return TcpSocketBuilder.connect$lambda$0((SocketOptions.TCPClientSocketOptions) obj);
            case 19:
                return TcpSocketBuilder.bind$lambda$3((SocketOptions.AcceptorOptions) obj);
            case 20:
                return TcpSocketBuilder.connect$lambda$2((SocketOptions.TCPClientSocketOptions) obj);
            case 21:
                return TcpSocketBuilder.bind$lambda$1((SocketOptions.AcceptorOptions) obj);
            case 22:
                v42 v42Var = (v42) obj;
                v42Var.getClass();
                x42 x42Var = v42Var.f17456a;
                if (x42Var == null) {
                    return ProxyConfig.MATCH_ALL_SCHEMES;
                }
                s42 s42Var = v42Var.f17457b;
                mm4 mm4Var = s42Var instanceof mm4 ? (mm4) s42Var : null;
                String strM7535c = mm4Var != null ? mm4Var.m7535c(true) : String.valueOf(s42Var);
                int iOrdinal = x42Var.ordinal();
                if (iOrdinal == 0) {
                    return strM7535c;
                }
                if (iOrdinal == 1) {
                    return "in ".concat(strM7535c);
                }
                if (iOrdinal == 2) {
                    return "out ".concat(strM7535c);
                }
                C0522cg.m1945e();
                return null;
            case 23:
                return UDPSocketBuilder.bind$lambda$1((SocketOptions.UDPSocketOptions) obj);
            case 24:
                return UDPSocketBuilder.bind$lambda$0((SocketOptions.UDPSocketOptions) obj);
            case 25:
                return UDPSocketBuilder.connect$lambda$2((SocketOptions.UDPSocketOptions) obj);
            case 26:
                return URLBuilderKt.set$lambda$5((URLBuilder) obj);
            case 27:
                return URLUtilsKt.appendUrlFullPath$lambda$6((c93) obj);
            case 28:
                return UserAgentKt.CurlUserAgent$lambda$3((UserAgentConfig) obj);
            default:
                return UserAgentKt.UserAgent$lambda$1((ClientPluginBuilder) obj);
        }
    }

    public /* synthetic */ rd2(int i) {
        this.f14699a = i;
    }
}
