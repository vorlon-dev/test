package io.ktor.client.plugins;

import io.ktor.client.HttpClient;
import io.ktor.client.request.HttpRequestPipeline;
import io.ktor.http.HeadersBuilder;
import io.ktor.http.HttpMessageBuilder;
import io.ktor.http.ParametersBuilder;
import io.ktor.http.ParametersKt;
import io.ktor.http.URLBuilder;
import io.ktor.http.URLBuilderKt;
import io.ktor.http.URLParserKt;
import io.ktor.http.URLUtilsKt;
import io.ktor.http.Url;
import io.ktor.util.AttributeKey;
import io.ktor.util.Attributes;
import io.ktor.util.AttributesJvmKt;
import io.ktor.util.StringValuesKt;
import io.ktor.util.reflect.TypeInfo;
import io.ktor.utils.p007io.KtorDsl;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import p000.C1337dz;
import p000.C2440ky;
import p000.a82;
import p000.fm3;
import p000.h10;
import p000.jd1;
import p000.mm4;
import p000.n91;
import p000.si0;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class DefaultRequest {
    public static final Plugin Plugin = new Plugin(0 == true ? 1 : 0);
    private static final AttributeKey<DefaultRequest> key;
    private final n91 block;

    /* JADX WARN: Multi-variable type inference failed */
    static {
        mm4 mm4VarM3702b = null;
        C1337dz c1337dzM3701a = fm3.m3701a(DefaultRequest.class);
        try {
            mm4VarM3702b = fm3.m3702b(DefaultRequest.class);
        } catch (Throwable unused) {
        }
        key = new AttributeKey<>("DefaultRequest", new TypeInfo(c1337dzM3701a, mm4VarM3702b));
    }

    private DefaultRequest(n91 n91Var) {
        this.block = n91Var;
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Plugin implements HttpClientPlugin<DefaultRequestBuilder, DefaultRequest> {
        public /* synthetic */ Plugin(si0 si0Var) {
            this();
        }

        private final List<String> concatenatePath(List<String> list, List<String> list2) {
            if (list2.isEmpty()) {
                return list;
            }
            if (list.isEmpty() || ((CharSequence) h10.m4361C0(list2)).length() == 0) {
                return list2;
            }
            a82 a82Var = new a82((list2.size() + list.size()) - 1);
            int size = list.size() - 1;
            for (int i = 0; i < size; i++) {
                a82Var.add(list.get(i));
            }
            a82Var.addAll(list2);
            return jd1.m6422c(a82Var);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void mergeUrls(Url url, URLBuilder uRLBuilder) {
            if (uRLBuilder.getProtocolOrNull() == null) {
                uRLBuilder.setProtocolOrNull(url.getProtocolOrNull());
            }
            if (uRLBuilder.getHost().length() > 0) {
                return;
            }
            URLBuilder URLBuilder = URLUtilsKt.URLBuilder(url);
            URLBuilder.setProtocolOrNull(uRLBuilder.getProtocolOrNull());
            if (uRLBuilder.getPort() != 0) {
                URLBuilder.setPort(uRLBuilder.getPort());
            }
            URLBuilder.setEncodedPathSegments(DefaultRequest.Plugin.concatenatePath(URLBuilder.getEncodedPathSegments(), uRLBuilder.getEncodedPathSegments()));
            if (uRLBuilder.getEncodedFragment().length() > 0) {
                URLBuilder.setEncodedFragment(uRLBuilder.getEncodedFragment());
            }
            ParametersBuilder parametersBuilderParametersBuilder$default = ParametersKt.ParametersBuilder$default(0, 1, null);
            StringValuesKt.appendAll(parametersBuilderParametersBuilder$default, URLBuilder.getEncodedParameters());
            URLBuilder.setEncodedParameters(uRLBuilder.getEncodedParameters());
            Iterator<T> it = parametersBuilderParametersBuilder$default.entries().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                String str = (String) entry.getKey();
                List list = (List) entry.getValue();
                if (!URLBuilder.getEncodedParameters().contains(str)) {
                    URLBuilder.getEncodedParameters().appendAll(str, list);
                }
            }
            URLUtilsKt.takeFrom(uRLBuilder, URLBuilder);
        }

        @Override // io.ktor.client.plugins.HttpClientPlugin
        public AttributeKey<DefaultRequest> getKey() {
            return DefaultRequest.key;
        }

        @Override // io.ktor.client.plugins.HttpClientPlugin
        public void install(DefaultRequest defaultRequest, HttpClient httpClient) {
            defaultRequest.getClass();
            httpClient.getClass();
            httpClient.getRequestPipeline().intercept(HttpRequestPipeline.Phases.getBefore(), new DefaultRequest$Plugin$install$1(defaultRequest, null));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // io.ktor.client.plugins.HttpClientPlugin
        public DefaultRequest prepare(n91 n91Var) {
            n91Var.getClass();
            return new DefaultRequest(n91Var, null);
        }

        private Plugin() {
        }
    }

    public /* synthetic */ DefaultRequest(n91 n91Var, si0 si0Var) {
        this(n91Var);
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @KtorDsl
    public static final class DefaultRequestBuilder implements HttpMessageBuilder {
        private final HeadersBuilder headers = new HeadersBuilder(0, 1, null);
        private final URLBuilder url = new URLBuilder(null, null, 0, null, null, null, null, null, false, 511, null);
        private final Attributes attributes = AttributesJvmKt.Attributes(true);

        public static /* synthetic */ void url$default(DefaultRequestBuilder defaultRequestBuilder, String str, String str2, Integer num, String str3, n91 n91Var, int i, Object obj) {
            if ((i & 1) != 0) {
                str = null;
            }
            if ((i & 2) != 0) {
                str2 = null;
            }
            if ((i & 4) != 0) {
                num = null;
            }
            if ((i & 8) != 0) {
                str3 = null;
            }
            if ((i & 16) != 0) {
                n91Var = new C2440ky(18);
            }
            defaultRequestBuilder.url(str, str2, num, str3, n91Var);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit url$lambda$0(URLBuilder uRLBuilder) {
            uRLBuilder.getClass();
            return Unit.INSTANCE;
        }

        public final Attributes getAttributes() {
            return this.attributes;
        }

        @Override // io.ktor.http.HttpMessageBuilder
        public HeadersBuilder getHeaders() {
            return this.headers;
        }

        public final String getHost() {
            return this.url.getHost();
        }

        public final int getPort() {
            return this.url.getPort();
        }

        public final URLBuilder getUrl() {
            return this.url;
        }

        public final void setAttributes(n91 n91Var) {
            n91Var.getClass();
            n91Var.invoke(this.attributes);
        }

        public final void setHost(String str) {
            str.getClass();
            this.url.setHost(str);
        }

        public final void setPort(int i) {
            this.url.setPort(i);
        }

        public final void url(n91 n91Var) {
            n91Var.getClass();
            n91Var.invoke(this.url);
        }

        public final void url(String str, String str2, Integer num, String str3, n91 n91Var) {
            n91Var.getClass();
            URLBuilderKt.set(this.url, str, str2, num, str3, n91Var);
        }

        public final void url(String str) {
            str.getClass();
            URLParserKt.takeFrom(this.url, str);
        }
    }
}
