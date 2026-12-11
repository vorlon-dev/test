package p000;

import com.google.firebase.firestore.pipeline.evaluation.ArrayKt;
import com.google.firestore.p005v1.Value;
import io.ktor.client.plugins.HttpRequestRetryConfig;
import io.ktor.client.plugins.HttpRetryModifyRequestContext;
import io.ktor.client.plugins.websocket.BuildersKt;
import io.ktor.client.request.HttpRequestBuilder;
import io.ktor.http.HttpMethod;
import io.ktor.http.URLBuilder;
import io.ktor.http.cio.ConnectionOptions;
import io.ktor.http.cio.HttpParserKt;
import io.ktor.http.cio.internals.AsciiCharTree;
import io.ktor.http.cio.internals.CharsKt;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlinx.serialization.SerializersKt;
import kotlinx.serialization.builtins.BuiltinSerializersKt;

/* JADX INFO: renamed from: xd */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2996xd implements ba1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18906a;

    public /* synthetic */ C2996xd(int i) {
        this.f18906a = i;
    }

    @Override // p000.ba1
    public final Object invoke(Object obj, Object obj2) {
        o10 o10Var;
        Object obj3;
        switch (this.f18906a) {
            case 0:
                return Integer.valueOf(ArrayKt.evaluateArrayMinimumN$lambda$22$lambda$21$lambda$19((Value) obj, (Value) obj2));
            case 1:
                return Integer.valueOf(ArrayKt.evaluateArrayMaximumN$lambda$26$lambda$25$lambda$23((Value) obj, (Value) obj2));
            case 2:
                return Character.valueOf(AsciiCharTree.Companion.build$lambda$1((CharSequence) obj, ((Integer) obj2).intValue()));
            case 3:
                return BuildersKt.webSocket$lambda$8$lambda$7((URLBuilder) obj, (URLBuilder) obj2);
            case 4:
                return BuildersKt.webSocketSession$lambda$2$lambda$1((URLBuilder) obj, (URLBuilder) obj2);
            case 5:
                return Character.valueOf(CharsKt.DefaultHttpMethods$lambda$1((HttpMethod) obj, ((Integer) obj2).intValue()));
            case 6:
                String str = (String) obj;
                da0 da0Var = (da0) obj2;
                str.getClass();
                da0Var.getClass();
                if (str.length() == 0) {
                    return da0Var.toString();
                }
                return str + ", " + da0Var;
            case 7:
                return Character.valueOf(ConnectionOptions.knownTypes$lambda$2((c93) obj, ((Integer) obj2).intValue()));
            case 8:
                return Boolean.valueOf(ConnectionOptions.Companion.parseSlow$lambda$1(((Character) obj).charValue(), ((Integer) obj2).intValue()));
            case 9:
                return Boolean.valueOf(ConnectionOptions.Companion.parse$lambda$0(((Character) obj).charValue(), ((Integer) obj2).intValue()));
            case 10:
                fa0 fa0Var = (fa0) obj;
                da0 da0Var2 = (da0) obj2;
                fa0Var.getClass();
                da0Var2.getClass();
                fa0 fa0VarMinusKey = fa0Var.minusKey(da0Var2.getKey());
                jr0 jr0Var = jr0.f8629a;
                if (fa0VarMinusKey == jr0Var) {
                    return da0Var2;
                }
                jg1 jg1Var = jg1.f8423b;
                ha0 ha0Var = (ha0) fa0VarMinusKey.get(jg1Var);
                if (ha0Var == null) {
                    o10Var = new o10(da0Var2, fa0VarMinusKey);
                } else {
                    fa0 fa0VarMinusKey2 = fa0VarMinusKey.minusKey(jg1Var);
                    if (fa0VarMinusKey2 == jr0Var) {
                        return new o10(ha0Var, da0Var2);
                    }
                    o10Var = new o10(ha0Var, new o10(da0Var2, fa0VarMinusKey2));
                }
                return o10Var;
            case 11:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                obj3 = bool;
                break;
            case 12:
                return ((fa0) obj).plus((da0) obj2);
            case 13:
                return ((fa0) obj).plus((da0) obj2);
            case 14:
                jk2 jk2Var = (jk2) obj;
                Throwable cancellationException = (Throwable) obj2;
                jk2Var.getClass();
                e40 e40Var = jk2Var.f8512b;
                if (cancellationException == null) {
                    cancellationException = new CancellationException("DataStore scope was cancelled before updateData could complete");
                }
                e40Var.m3297O(cancellationException);
                return Unit.INSTANCE;
            case 15:
                return Boolean.valueOf(HttpParserKt.parseHttpMethod$lambda$1(((Character) obj).charValue(), ((Integer) obj2).intValue()));
            case 16:
                return Boolean.valueOf(HttpParserKt.parseVersion$lambda$3(((Character) obj).charValue(), ((Integer) obj2).intValue()));
            case 17:
                return HttpRequestRetryConfig.modifyRequest$lambda$0((HttpRetryModifyRequestContext) obj, (HttpRequestBuilder) obj2);
            case 18:
                return Integer.valueOf(((Integer) obj).intValue() + 1);
            case 19:
                d42 d42Var = (d42) obj;
                List list = (List) obj2;
                d42Var.getClass();
                list.getClass();
                ArrayList arrayListM6894d = SerializersKt.m6894d(rl5.f14869b, list, true);
                arrayListM6894d.getClass();
                return SerializersKt.m6891a(d42Var, arrayListM6894d, new sf1(1, list));
            case 20:
                d42 d42Var2 = (d42) obj;
                List list2 = (List) obj2;
                d42Var2.getClass();
                list2.getClass();
                ArrayList arrayListM6894d2 = SerializersKt.m6894d(rl5.f14869b, list2, true);
                arrayListM6894d2.getClass();
                r42 r42VarM6891a = SerializersKt.m6891a(d42Var2, arrayListM6894d2, new sf1(2, list2));
                if (r42VarM6891a != null) {
                    return BuiltinSerializersKt.m6900b(r42VarM6891a);
                }
                return null;
            case 21:
                return obj;
            case 22:
                if (obj == null) {
                } else {
                    xh2.m11303i();
                }
                return null;
            default:
                obj3 = (ed4) obj;
                break;
        }
        return obj3;
    }
}
