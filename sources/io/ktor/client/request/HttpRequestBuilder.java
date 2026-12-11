package io.ktor.client.request;

import io.ktor.client.engine.HttpClientEngineCapability;
import io.ktor.client.engine.HttpClientEngineCapabilityKt;
import io.ktor.client.utils.EmptyContent;
import io.ktor.http.Headers;
import io.ktor.http.HeadersBuilder;
import io.ktor.http.HttpMessageBuilder;
import io.ktor.http.HttpMethod;
import io.ktor.http.URLBuilder;
import io.ktor.http.URLUtilsKt;
import io.ktor.http.Url;
import io.ktor.http.content.OutgoingContent;
import io.ktor.util.Attributes;
import io.ktor.util.AttributesJvmKt;
import io.ktor.util.AttributesKt;
import io.ktor.util.StringValuesKt;
import io.ktor.util.reflect.TypeInfo;
import io.ktor.utils.p007io.InternalAPI;
import java.util.LinkedHashMap;
import java.util.Map;
import p000.ba1;
import p000.cb1;
import p000.f12;
import p000.lh0;
import p000.n91;
import p000.qg1;
import p000.si0;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class HttpRequestBuilder implements HttpMessageBuilder {
    public static final Companion Companion = new Companion(null);
    private final URLBuilder url = new URLBuilder(null, null, 0, null, null, null, null, null, false, 511, null);
    private HttpMethod method = HttpMethod.Companion.getGet();
    private final HeadersBuilder headers = new HeadersBuilder(0, 1, null);
    private Object body = EmptyContent.INSTANCE;
    private f12 executionContext = lh0.m7221a();
    private final Attributes attributes = AttributesJvmKt.Attributes(true);

    /* JADX INFO: Access modifiers changed from: private */
    public static final Map setCapability$lambda$0() {
        return new LinkedHashMap();
    }

    public final HttpRequestData build() {
        Url urlBuild = this.url.build();
        HttpMethod httpMethod = this.method;
        Headers headersBuild = getHeaders().build();
        Object obj = this.body;
        OutgoingContent outgoingContent = obj instanceof OutgoingContent ? (OutgoingContent) obj : null;
        if (outgoingContent != null) {
            return new HttpRequestData(urlBuild, httpMethod, headersBuild, outgoingContent, this.executionContext, this.attributes);
        }
        qg1.m9209q(this.body, "No request transformation found: ");
        return null;
    }

    public final Attributes getAttributes() {
        return this.attributes;
    }

    public final Object getBody() {
        return this.body;
    }

    public final TypeInfo getBodyType() {
        return (TypeInfo) this.attributes.getOrNull(RequestBodyKt.getBodyTypeAttributeKey());
    }

    public final <T> T getCapabilityOrNull(HttpClientEngineCapability<T> httpClientEngineCapability) {
        httpClientEngineCapability.getClass();
        Map map = (Map) this.attributes.getOrNull(HttpClientEngineCapabilityKt.getENGINE_CAPABILITIES_KEY());
        if (map != null) {
            return (T) map.get(httpClientEngineCapability);
        }
        return null;
    }

    public final f12 getExecutionContext() {
        return this.executionContext;
    }

    @Override // io.ktor.http.HttpMessageBuilder
    public HeadersBuilder getHeaders() {
        return this.headers;
    }

    public final HttpMethod getMethod() {
        return this.method;
    }

    public final URLBuilder getUrl() {
        return this.url;
    }

    public final void setAttributes(n91 n91Var) {
        n91Var.getClass();
        n91Var.invoke(this.attributes);
    }

    @InternalAPI
    public final void setBody(Object obj) {
        obj.getClass();
        this.body = obj;
    }

    @InternalAPI
    public final void setBodyType(TypeInfo typeInfo) {
        Attributes attributes = this.attributes;
        if (typeInfo != null) {
            attributes.put(RequestBodyKt.getBodyTypeAttributeKey(), typeInfo);
        } else {
            attributes.remove(RequestBodyKt.getBodyTypeAttributeKey());
        }
    }

    public final <T> void setCapability(HttpClientEngineCapability<T> httpClientEngineCapability, T t) {
        httpClientEngineCapability.getClass();
        t.getClass();
        ((Map) this.attributes.computeIfAbsent(HttpClientEngineCapabilityKt.getENGINE_CAPABILITIES_KEY(), new cb1(15))).put(httpClientEngineCapability, t);
    }

    public final void setExecutionContext$ktor_client_core(f12 f12Var) {
        f12Var.getClass();
        this.executionContext = f12Var;
    }

    public final void setMethod(HttpMethod httpMethod) {
        httpMethod.getClass();
        this.method = httpMethod;
    }

    public final HttpRequestBuilder takeFrom(HttpRequestBuilder httpRequestBuilder) {
        httpRequestBuilder.getClass();
        this.method = httpRequestBuilder.method;
        this.body = httpRequestBuilder.body;
        setBodyType(httpRequestBuilder.getBodyType());
        URLUtilsKt.takeFrom(this.url, httpRequestBuilder.url);
        URLBuilder uRLBuilder = this.url;
        uRLBuilder.setEncodedPathSegments(uRLBuilder.getEncodedPathSegments());
        StringValuesKt.appendAll(getHeaders(), httpRequestBuilder.getHeaders());
        AttributesKt.putAll(this.attributes, httpRequestBuilder.attributes);
        return this;
    }

    @InternalAPI
    public final HttpRequestBuilder takeFromWithExecutionContext(HttpRequestBuilder httpRequestBuilder) {
        httpRequestBuilder.getClass();
        this.executionContext = httpRequestBuilder.executionContext;
        return takeFrom(httpRequestBuilder);
    }

    public final void url(ba1 ba1Var) {
        ba1Var.getClass();
        URLBuilder uRLBuilder = this.url;
        ba1Var.invoke(uRLBuilder, uRLBuilder);
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Companion {
        public /* synthetic */ Companion(si0 si0Var) {
            this();
        }

        private Companion() {
        }
    }
}
