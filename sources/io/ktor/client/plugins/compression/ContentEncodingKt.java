package io.ktor.client.plugins.compression;

import io.ktor.client.HttpClientConfig;
import io.ktor.client.plugins.api.ClientPlugin;
import io.ktor.client.plugins.api.ClientPluginBuilder;
import io.ktor.client.plugins.api.CreatePluginUtilsKt;
import io.ktor.client.plugins.observer.DelegatedCallKt;
import io.ktor.client.request.HttpRequestBuilder;
import io.ktor.client.statement.HttpResponse;
import io.ktor.http.Headers;
import io.ktor.http.HeadersBuilder;
import io.ktor.http.HeadersKt;
import io.ktor.http.HttpHeaders;
import io.ktor.util.AttributeKey;
import io.ktor.util.ContentEncoder;
import io.ktor.util.logging.KtorSimpleLoggerJvmKt;
import io.ktor.util.reflect.TypeInfo;
import io.ktor.utils.p007io.ByteReadChannel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Unit;
import p000.AbstractC2606oe;
import p000.C1337dz;
import p000.C2440ky;
import p000.C2845ts;
import p000.fm3;
import p000.h10;
import p000.j10;
import p000.l91;
import p000.mm4;
import p000.mr0;
import p000.n91;
import p000.o74;
import p000.oa1;
import p000.qa0;
import p000.s70;
import p000.t42;
import p000.v42;
import p000.yc2;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ContentEncodingKt {
    private static final AttributeKey<List<String>> CompressionListAttribute;
    private static final AttributeKey<List<String>> DecompressionListAttribute;
    private static final yc2 LOGGER = KtorSimpleLoggerJvmKt.KtorSimpleLogger("io.ktor.client.plugins.compression.ContentEncoding");
    private static final ClientPlugin<ContentEncodingConfig> ContentEncoding = CreatePluginUtilsKt.createClientPlugin("HttpEncoding", C18651.INSTANCE, new C2440ky(3));

    /* JADX INFO: renamed from: io.ktor.client.plugins.compression.ContentEncodingKt$ContentEncoding$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public /* synthetic */ class C18651 extends oa1 implements l91 {
        public static final C18651 INSTANCE = new C18651();

        public C18651() {
            super(0, ContentEncodingConfig.class, "<init>", "<init>()V", 0);
        }

        @Override // p000.l91
        public final ContentEncodingConfig invoke() {
            return new ContentEncodingConfig();
        }
    }

    static {
        mm4 mm4VarM3703c;
        C1337dz c1337dzM3701a = fm3.m3701a(List.class);
        mm4 mm4VarM3703c2 = null;
        try {
            t42 t42Var = v42.Companion;
            mm4 mm4VarM3702b = fm3.m3702b(String.class);
            t42Var.getClass();
            mm4VarM3703c = fm3.m3703c(List.class, t42.m9939a(mm4VarM3702b));
        } catch (Throwable unused) {
            mm4VarM3703c = null;
        }
        CompressionListAttribute = new AttributeKey<>("CompressionListAttribute", new TypeInfo(c1337dzM3701a, mm4VarM3703c));
        C1337dz c1337dzM3701a2 = fm3.m3701a(List.class);
        try {
            t42 t42Var2 = v42.Companion;
            mm4 mm4VarM3702b2 = fm3.m3702b(String.class);
            t42Var2.getClass();
            mm4VarM3703c2 = fm3.m3703c(List.class, t42.m9939a(mm4VarM3702b2));
        } catch (Throwable unused2) {
        }
        DecompressionListAttribute = new AttributeKey<>("DecompressionListAttribute", new TypeInfo(c1337dzM3701a2, mm4VarM3703c2));
    }

    public static final void ContentEncoding(HttpClientConfig<?> httpClientConfig, ContentEncodingConfig.Mode mode, n91 n91Var) {
        httpClientConfig.getClass();
        mode.getClass();
        n91Var.getClass();
        httpClientConfig.install(ContentEncoding, new C2845ts(4, mode, n91Var));
    }

    public static /* synthetic */ void ContentEncoding$default(HttpClientConfig httpClientConfig, ContentEncodingConfig.Mode mode, n91 n91Var, int i, Object obj) {
        if ((i & 1) != 0) {
            mode = ContentEncodingConfig.Mode.DecompressResponse;
        }
        if ((i & 2) != 0) {
            n91Var = new C2440ky(4);
        }
        ContentEncoding(httpClientConfig, mode, n91Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ContentEncoding$lambda$10(ContentEncodingConfig.Mode mode, n91 n91Var, ContentEncodingConfig contentEncodingConfig) {
        contentEncodingConfig.getClass();
        contentEncodingConfig.setMode(mode);
        n91Var.invoke(contentEncodingConfig);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ContentEncoding$lambda$8(ClientPluginBuilder clientPluginBuilder) {
        clientPluginBuilder.getClass();
        Map<String, ContentEncoder> encoders$ktor_client_encoding = ((ContentEncodingConfig) clientPluginBuilder.getPluginConfig()).getEncoders$ktor_client_encoding();
        Map<String, Float> qualityValues$ktor_client_encoding = ((ContentEncodingConfig) clientPluginBuilder.getPluginConfig()).getQualityValues$ktor_client_encoding();
        ContentEncodingConfig.Mode mode = ((ContentEncodingConfig) clientPluginBuilder.getPluginConfig()).getMode();
        StringBuilder sb = new StringBuilder();
        for (ContentEncoder contentEncoder : encoders$ktor_client_encoding.values()) {
            if (sb.length() > 0) {
                sb.append(',');
            }
            sb.append(contentEncoder.getName());
            Float f = qualityValues$ktor_client_encoding.get(contentEncoder.getName());
            if (f != null) {
                float fFloatValue = f.floatValue();
                double d = fFloatValue;
                if (0.0d > d || d > 1.0d) {
                    throw new IllegalStateException(("Invalid quality value: " + fFloatValue + " for encoder: " + contentEncoder).toString());
                }
                sb.append(";q=".concat(o74.m7972E1(5, String.valueOf(fFloatValue))));
            }
        }
        clientPluginBuilder.onRequest(new ContentEncodingKt$ContentEncoding$2$1(mode, sb.toString(), null));
        clientPluginBuilder.m5486on(AfterRenderHook.INSTANCE, new ContentEncodingKt$ContentEncoding$2$2(mode, clientPluginBuilder, encoders$ktor_client_encoding, null));
        clientPluginBuilder.m5486on(ReceiveStateHook.INSTANCE, new ContentEncodingKt$ContentEncoding$2$3(mode, encoders$ktor_client_encoding, null));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final HttpResponse ContentEncoding$lambda$8$decode(qa0 qa0Var, Map<String, ? extends ContentEncoder> map, HttpResponse httpResponse) {
        String str = httpResponse.getHeaders().get(HttpHeaders.INSTANCE.getContentEncoding());
        if (str == null) {
            LOGGER.mo4279h("Empty or no Content-Encoding header in response. Skipping ContentEncoding for " + httpResponse.getCall().getRequest().getUrl());
            return httpResponse;
        }
        List listM8001v1 = o74.m8001v1(str, new String[]{","}, 0, 6);
        ArrayList arrayList = new ArrayList(j10.m6215t0(listM8001v1, 10));
        Iterator it = listM8001v1.iterator();
        while (it.hasNext()) {
            String lowerCase = o74.m7974G1((String) it.next()).toString().toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            arrayList.add(lowerCase);
        }
        ByteReadChannel rawContent = httpResponse.getRawContent();
        for (String str2 : h10.m4376R0(arrayList)) {
            ContentEncoder contentEncoder = map.get(str2);
            if (contentEncoder == null) {
                throw new UnsupportedContentEncodingException(str2);
            }
            LOGGER.mo4279h("Decoding response with " + contentEncoder + " for " + httpResponse.getCall().getRequest().getUrl());
            rawContent = contentEncoder.decode(rawContent, httpResponse.getCoroutineContext());
        }
        Headers headers = HeadersKt.headers(new C2845ts(5, httpResponse, arrayList));
        httpResponse.getCall().getAttributes().put(DecompressionListAttribute, arrayList);
        return DelegatedCallKt.wrap(httpResponse.getCall(), rawContent, headers).getResponse();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ContentEncoding$lambda$8$decode$lambda$7(HttpResponse httpResponse, List list, HeadersBuilder headersBuilder) {
        headersBuilder.getClass();
        httpResponse.getHeaders().forEach(new s70(headersBuilder, 0));
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (!list.contains((String) obj)) {
                arrayList.add(obj);
            }
        }
        if (!arrayList.isEmpty()) {
            headersBuilder.append(HttpHeaders.INSTANCE.getContentEncoding(), h10.m4367I0(arrayList, ",", null, null, null, 62));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ContentEncoding$lambda$8$decode$lambda$7$lambda$5(HeadersBuilder headersBuilder, String str, List list) {
        str.getClass();
        list.getClass();
        HttpHeaders httpHeaders = HttpHeaders.INSTANCE;
        if (str.equalsIgnoreCase(httpHeaders.getContentEncoding()) || str.equalsIgnoreCase(httpHeaders.getContentLength())) {
            return Unit.INSTANCE;
        }
        headersBuilder.appendAll(str, list);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ContentEncoding$lambda$9(ContentEncodingConfig contentEncodingConfig) {
        contentEncodingConfig.getClass();
        ContentEncodingConfig.gzip$default(contentEncodingConfig, null, 1, null);
        ContentEncodingConfig.deflate$default(contentEncodingConfig, null, 1, null);
        ContentEncodingConfig.identity$default(contentEncodingConfig, null, 1, null);
        return Unit.INSTANCE;
    }

    public static final void compress(HttpRequestBuilder httpRequestBuilder, String... strArr) {
        httpRequestBuilder.getClass();
        strArr.getClass();
        httpRequestBuilder.getAttributes().put(CompressionListAttribute, AbstractC2606oe.m8077c0(strArr));
    }

    public static final List<String> getAppliedDecoders(HttpResponse httpResponse) {
        httpResponse.getClass();
        List<String> list = (List) httpResponse.getCall().getAttributes().getOrNull(DecompressionListAttribute);
        return list == null ? mr0.f10746a : list;
    }

    public static final AttributeKey<List<String>> getCompressionListAttribute() {
        return CompressionListAttribute;
    }

    public static final ClientPlugin<ContentEncodingConfig> getContentEncoding() {
        return ContentEncoding;
    }

    public static final AttributeKey<List<String>> getDecompressionListAttribute() {
        return DecompressionListAttribute;
    }

    public static /* synthetic */ void getContentEncoding$annotations() {
    }

    public static final void compress(HttpRequestBuilder httpRequestBuilder, List<String> list) {
        httpRequestBuilder.getClass();
        list.getClass();
        httpRequestBuilder.getAttributes().put(CompressionListAttribute, list);
    }
}
