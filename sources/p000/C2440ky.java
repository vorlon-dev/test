package p000;

import android.util.Log;
import com.google.firebase.firestore.model.MutableDocument;
import com.google.firebase.firestore.pipeline.AliasedExpression;
import com.google.firebase.firestore.pipeline.DefineStage;
import com.google.firebase.firestore.pipeline.evaluation.DebugKt;
import com.google.firebase.firestore.pipeline.evaluation.GenericsKt;
import io.ktor.client.plugins.DefaultRequest;
import io.ktor.client.plugins.DoubleReceivePluginKt;
import io.ktor.client.plugins.api.ClientPluginBuilder;
import io.ktor.client.plugins.compression.ContentEncodingConfig;
import io.ktor.client.plugins.compression.ContentEncodingKt;
import io.ktor.client.plugins.contentnegotiation.ContentNegotiationConfig;
import io.ktor.client.plugins.contentnegotiation.ContentNegotiationKt;
import io.ktor.client.request.HttpRequestBuilder;
import io.ktor.client.request.forms.FormBuildersKt;
import io.ktor.client.utils.HeadersKt;
import io.ktor.events.EventDefinition;
import io.ktor.events.Events;
import io.ktor.http.CookieKt;
import io.ktor.http.CookieUtilsKt;
import io.ktor.http.FileContentTypeKt;
import io.ktor.http.HeadersBuilder;
import io.ktor.http.HttpMethod;
import io.ktor.http.URLBuilder;
import io.ktor.http.cio.ConnectionOptions;
import io.ktor.http.cio.internals.CharsKt;
import io.ktor.network.sockets.DatagramSendChannelKt;
import io.ktor.serialization.Configuration;
import io.ktor.serialization.ContentConverter;
import java.io.File;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: renamed from: ky */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C2440ky implements n91 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f9532a;

    @Override // p000.n91
    public final Object invoke(Object obj) {
        switch (this.f9532a) {
            case 0:
                return Integer.valueOf(CharsKt.DefaultHttpMethods$lambda$0((HttpMethod) obj));
            case 1:
                return Configuration.DefaultImpls.register$lambda$0((ContentConverter) obj);
            case 2:
                return Integer.valueOf(ConnectionOptions.knownTypes$lambda$1((c93) obj));
            case 3:
                return ContentEncodingKt.ContentEncoding$lambda$8((ClientPluginBuilder) obj);
            case 4:
                return ContentEncodingKt.ContentEncoding$lambda$9((ContentEncodingConfig) obj);
            case 5:
                return ContentNegotiationKt.ContentNegotiation$lambda$16$convertRequest$lambda$11((ContentNegotiationConfig.ConverterRegistration) obj);
            case 6:
                return ContentNegotiationKt.ContentNegotiation$lambda$16((ClientPluginBuilder) obj);
            case 7:
                return Boolean.valueOf(CookieUtilsKt.isDelimiter(((Character) obj).charValue()));
            case 8:
                return Boolean.valueOf(CookieUtilsKt.isNonDelimiter(((Character) obj).charValue()));
            case 9:
                return Boolean.valueOf(CookieUtilsKt.isNonDelimiter(((Character) obj).charValue()));
            case 10:
                return Boolean.valueOf(CookieUtilsKt.isDelimiter(((Character) obj).charValue()));
            case 11:
                return CookieKt.parseClientCookiesHeader$lambda$4((lh2) obj);
            case 12:
                return CookieKt.parseClientCookiesHeader$lambda$6((c93) obj);
            case 13:
                da0 da0Var = (da0) obj;
                if (da0Var instanceof ha0) {
                    return (ha0) da0Var;
                }
                return null;
            case 14:
                return DatagramSendChannelKt.CLOSED$lambda$0((Throwable) obj);
            case 15:
                return DatagramSendChannelKt.CLOSED_INVOKED$lambda$1((Throwable) obj);
            case 16:
                return DebugKt.evaluateError$lambda$2$lambda$1((MutableDocument) obj);
            case 17:
                return DebugKt.evaluateError$lambda$2((List) obj);
            case 18:
                return DefaultRequest.DefaultRequestBuilder.url$lambda$0((URLBuilder) obj);
            case 19:
                return DefineStage.canonicalId$lambda$0((AliasedExpression) obj);
            case 20:
                return DoubleReceivePluginKt.SaveBodyPlugin$lambda$0((ClientPluginBuilder) obj);
            case 21:
                return Events.subscribe$lambda$0((EventDefinition) obj);
            case 22:
                return FileContentTypeKt.extensionsByContentType_delegate$lambda$3$lambda$2((c93) obj);
            case 23:
                File file = (File) obj;
                file.getClass();
                String absolutePath = file.getCanonicalFile().getAbsolutePath();
                absolutePath.getClass();
                return new r34(absolutePath);
            case 24:
                va0 va0Var = (va0) obj;
                va0Var.getClass();
                Log.w("FirebaseSessions", "CorruptionException in session configs DataStore", va0Var);
                return jc4.f8336f;
            case 25:
                return FormBuildersKt.prepareForm$lambda$6((HttpRequestBuilder) obj);
            case 26:
                return FormBuildersKt.submitForm$lambda$1((HttpRequestBuilder) obj);
            case 27:
                return GenericsKt.evaluateConcat$lambda$6((List) obj);
            case 28:
                return HeadersKt.buildHeaders$lambda$0((HeadersBuilder) obj);
            default:
                xq2 xq2Var = (xq2) obj;
                xe3 xe3Var = og1.f11806c;
                long j = 0;
                for (Map.Entry entry : xq2Var.m11367a().entrySet()) {
                    if (entry.getValue() instanceof Set) {
                        xe3 xe3Var2 = (xe3) entry.getKey();
                        Set set = (Set) entry.getValue();
                        String strM8124b = og1.m8124b(System.currentTimeMillis());
                        if (set.contains(strM8124b)) {
                            Object[] objArr = {strM8124b};
                            HashSet hashSet = new HashSet(1);
                            Object obj2 = objArr[0];
                            Objects.requireNonNull(obj2);
                            if (!hashSet.add(obj2)) {
                                a73.m208s(obj2, "duplicate element: ");
                                return null;
                            }
                            xq2Var.m11371e(xe3Var2, Collections.unmodifiableSet(hashSet));
                            j++;
                        } else {
                            xq2Var.m11370d(xe3Var2);
                        }
                    }
                }
                if (j == 0) {
                    xq2Var.m11370d(xe3Var);
                } else {
                    xq2Var.m11371e(xe3Var, Long.valueOf(j));
                }
                return null;
        }
    }

    public /* synthetic */ C2440ky(int i) {
        this.f9532a = i;
    }
}
