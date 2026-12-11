package io.ktor.client.plugins.contentnegotiation;

import io.ktor.client.plugins.api.ClientPlugin;
import io.ktor.client.plugins.api.ClientPluginBuilder;
import io.ktor.client.plugins.api.CreatePluginUtilsKt;
import io.ktor.client.request.HttpRequestBuilder;
import io.ktor.http.ContentType;
import io.ktor.http.HttpStatusCode;
import io.ktor.http.Url;
import io.ktor.http.content.OutgoingContent;
import io.ktor.serialization.ContentConverterKt;
import io.ktor.util.AttributeKey;
import io.ktor.util.Attributes;
import io.ktor.util.logging.KtorSimpleLoggerJvmKt;
import io.ktor.util.reflect.TypeInfo;
import io.ktor.utils.p007io.ByteReadChannel;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p000.C0522cg;
import p000.C1337dz;
import p000.C2440ky;
import p000.d42;
import p000.fm3;
import p000.h10;
import p000.i15;
import p000.j10;
import p000.mm4;
import p000.mr0;
import p000.t42;
import p000.v42;
import p000.vz1;
import p000.yc2;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ContentNegotiationKt {
    private static final ClientPlugin<ContentNegotiationConfig> ContentNegotiation;
    private static final AttributeKey<List<ContentType>> ExcludedContentTypes;
    private static final yc2 LOGGER = KtorSimpleLoggerJvmKt.KtorSimpleLogger("io.ktor.client.plugins.contentnegotiation.ContentNegotiation");
    private static final Set<d42> DefaultCommonIgnoredTypes = i15.m4789u(fm3.m3701a(byte[].class), fm3.m3701a(String.class), fm3.m3701a(HttpStatusCode.class), fm3.m3701a(ByteReadChannel.class), fm3.m3701a(OutgoingContent.class));

    static {
        mm4 mm4VarM3703c;
        C1337dz c1337dzM3701a = fm3.m3701a(List.class);
        try {
            t42 t42Var = v42.Companion;
            mm4 mm4VarM3702b = fm3.m3702b(ContentType.class);
            t42Var.getClass();
            mm4VarM3703c = fm3.m3703c(List.class, t42.m9939a(mm4VarM3702b));
        } catch (Throwable unused) {
            mm4VarM3703c = null;
        }
        ExcludedContentTypes = new AttributeKey<>("ExcludedContentTypesAttr", new TypeInfo(c1337dzM3701a, mm4VarM3703c));
        ContentNegotiation = CreatePluginUtilsKt.createClientPlugin("ContentNegotiation", ContentNegotiationKt$ContentNegotiation$1.INSTANCE, new C2440ky(6));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ContentNegotiation$lambda$16(ClientPluginBuilder clientPluginBuilder) {
        clientPluginBuilder.getClass();
        List<ContentNegotiationConfig.ConverterRegistration> registrations$ktor_client_content_negotiation = ((ContentNegotiationConfig) clientPluginBuilder.getPluginConfig()).getRegistrations$ktor_client_content_negotiation();
        Set<d42> ignoredTypes$ktor_client_content_negotiation = ((ContentNegotiationConfig) clientPluginBuilder.getPluginConfig()).getIgnoredTypes$ktor_client_content_negotiation();
        clientPluginBuilder.transformRequestBody(new ContentNegotiationKt$ContentNegotiation$2$1(registrations$ktor_client_content_negotiation, ignoredTypes$ktor_client_content_negotiation, clientPluginBuilder, null));
        clientPluginBuilder.transformResponseBody(new ContentNegotiationKt$ContentNegotiation$2$2(ignoredTypes$ktor_client_content_negotiation, registrations$ktor_client_content_negotiation, clientPluginBuilder, null));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:101:0x0271 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:102:0x0272  */
    /* JADX WARN: Code duplicated, block: B:105:0x027b  */
    /* JADX WARN: Code duplicated, block: B:107:0x02a0  */
    /* JADX WARN: Code duplicated, block: B:109:0x02a4  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:92:0x0238  */
    /* JADX WARN: Code duplicated, block: B:94:0x0248  */
    /* JADX WARN: Code duplicated, block: B:97:0x025a  */
    /* JADX WARN: Code duplicated, block: B:98:0x025c  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r4v9, types: [java.util.ArrayList] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:102:0x0272 -> B:103:0x0277). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object ContentNegotiation$lambda$16$convertRequest(java.util.List<io.ktor.client.plugins.contentnegotiation.ContentNegotiationConfig.ConverterRegistration> r15, java.util.Set<? extends p000.d42> r16, io.ktor.client.plugins.api.ClientPluginBuilder<io.ktor.client.plugins.contentnegotiation.ContentNegotiationConfig> r17, io.ktor.client.request.HttpRequestBuilder r18, java.lang.Object r19, kotlin.coroutines.Continuation<? super io.ktor.http.content.OutgoingContent> r20) {
        /*
            Method dump skipped, instruction units count: 787
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.client.plugins.contentnegotiation.ContentNegotiationKt.ContentNegotiation$lambda$16$convertRequest(java.util.List, java.util.Set, io.ktor.client.plugins.api.ClientPluginBuilder, io.ktor.client.request.HttpRequestBuilder, java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence ContentNegotiation$lambda$16$convertRequest$lambda$11(ContentNegotiationConfig.ConverterRegistration converterRegistration) {
        converterRegistration.getClass();
        return converterRegistration.getConverter().toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object ContentNegotiation$lambda$16$convertResponse(Set<? extends d42> set, List<ContentNegotiationConfig.ConverterRegistration> list, ClientPluginBuilder<ContentNegotiationConfig> clientPluginBuilder, Url url, TypeInfo typeInfo, Object obj, ContentType contentType, Charset charset, Continuation<Object> continuation) {
        ContentNegotiationKt$ContentNegotiation$2$convertResponse$1 contentNegotiationKt$ContentNegotiation$2$convertResponse$1;
        if (continuation instanceof ContentNegotiationKt$ContentNegotiation$2$convertResponse$1) {
            contentNegotiationKt$ContentNegotiation$2$convertResponse$1 = (ContentNegotiationKt$ContentNegotiation$2$convertResponse$1) continuation;
            int i = contentNegotiationKt$ContentNegotiation$2$convertResponse$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                contentNegotiationKt$ContentNegotiation$2$convertResponse$1.label = i - Integer.MIN_VALUE;
            } else {
                contentNegotiationKt$ContentNegotiation$2$convertResponse$1 = new ContentNegotiationKt$ContentNegotiation$2$convertResponse$1(continuation);
            }
        } else {
            contentNegotiationKt$ContentNegotiation$2$convertResponse$1 = new ContentNegotiationKt$ContentNegotiation$2$convertResponse$1(continuation);
        }
        Object objDeserialize = contentNegotiationKt$ContentNegotiation$2$convertResponse$1.result;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = contentNegotiationKt$ContentNegotiation$2$convertResponse$1.label;
        if (i2 == 0) {
            AbstractC2425a.m6890b(objDeserialize);
            if (!(obj instanceof ByteReadChannel)) {
                LOGGER.mo4279h("Response body is already transformed. Skipping ContentNegotiation for " + url + '.');
                return null;
            }
            if (set.contains(typeInfo.getType())) {
                LOGGER.mo4279h("Response body type " + typeInfo.getType() + " is in ignored types. Skipping ContentNegotiation for " + url + '.');
                return null;
            }
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : list) {
                if (((ContentNegotiationConfig.ConverterRegistration) obj2).getContentTypeMatcher().contains(contentType)) {
                    arrayList.add(obj2);
                }
            }
            ArrayList arrayList2 = new ArrayList(j10.m6215t0(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(((ContentNegotiationConfig.ConverterRegistration) it.next()).getConverter());
            }
            if (arrayList2.isEmpty()) {
                arrayList2 = null;
            }
            if (arrayList2 == null) {
                LOGGER.mo4279h("None of the registered converters match response with Content-Type=" + contentType + ". Skipping ContentNegotiation for " + url + '.');
                return null;
            }
            contentNegotiationKt$ContentNegotiation$2$convertResponse$1.L$0 = url;
            contentNegotiationKt$ContentNegotiation$2$convertResponse$1.label = 1;
            objDeserialize = ContentConverterKt.deserialize(arrayList2, (ByteReadChannel) obj, typeInfo, charset, contentNegotiationKt$ContentNegotiation$2$convertResponse$1);
            if (objDeserialize == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            url = (Url) contentNegotiationKt$ContentNegotiation$2$convertResponse$1.L$0;
            AbstractC2425a.m6890b(objDeserialize);
        }
        if (!(objDeserialize instanceof ByteReadChannel)) {
            LOGGER.mo4279h("Response body was converted to " + fm3.m3701a(objDeserialize.getClass()) + " for " + url + '.');
        }
        return objDeserialize;
    }

    public static final void exclude(HttpRequestBuilder httpRequestBuilder, ContentType... contentTypeArr) {
        httpRequestBuilder.getClass();
        contentTypeArr.getClass();
        Attributes attributes = httpRequestBuilder.getAttributes();
        AttributeKey<List<ContentType>> attributeKey = ExcludedContentTypes;
        List list = (List) attributes.getOrNull(attributeKey);
        if (list == null) {
            list = mr0.f10746a;
        }
        httpRequestBuilder.getAttributes().put(attributeKey, h10.m4374P0(list, contentTypeArr));
    }

    public static final ClientPlugin<ContentNegotiationConfig> getContentNegotiation() {
        return ContentNegotiation;
    }

    public static final Set<d42> getDefaultCommonIgnoredTypes() {
        return DefaultCommonIgnoredTypes;
    }

    public static final AttributeKey<List<ContentType>> getExcludedContentTypes() {
        return ExcludedContentTypes;
    }

    public static /* synthetic */ void getContentNegotiation$annotations() {
    }
}
