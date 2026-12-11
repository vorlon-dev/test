package io.ktor.client.plugins.compression;

import io.ktor.client.plugins.api.ClientPluginBuilder;
import io.ktor.client.request.HttpRequestBuilder;
import io.ktor.http.content.CompressedContentKt;
import io.ktor.http.content.OutgoingContent;
import io.ktor.util.ContentEncoder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p000.C0522cg;
import p000.da1;
import p000.j10;
import p000.kh0;
import p000.pa4;
import p000.vz1;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@kh0(m6769c = "io.ktor.client.plugins.compression.ContentEncodingKt$ContentEncoding$2$2", m6770f = "ContentEncoding.kt", m6771l = {}, m6772m = "invokeSuspend")
public final class ContentEncodingKt$ContentEncoding$2$2 extends pa4 implements da1 {
    final /* synthetic */ Map<String, ContentEncoder> $encoders;
    final /* synthetic */ ContentEncodingConfig.Mode $mode;
    final /* synthetic */ ClientPluginBuilder<ContentEncodingConfig> $this_createClientPlugin;
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ContentEncodingKt$ContentEncoding$2$2(ContentEncodingConfig.Mode mode, ClientPluginBuilder<ContentEncodingConfig> clientPluginBuilder, Map<String, ? extends ContentEncoder> map, Continuation<? super ContentEncodingKt$ContentEncoding$2$2> continuation) {
        super(3, continuation);
        this.$mode = mode;
        this.$this_createClientPlugin = clientPluginBuilder;
        this.$encoders = map;
    }

    @Override // p000.da1
    public final Object invoke(HttpRequestBuilder httpRequestBuilder, OutgoingContent outgoingContent, Continuation<? super OutgoingContent> continuation) {
        ContentEncodingKt$ContentEncoding$2$2 contentEncodingKt$ContentEncoding$2$2 = new ContentEncodingKt$ContentEncoding$2$2(this.$mode, this.$this_createClientPlugin, this.$encoders, continuation);
        contentEncodingKt$ContentEncoding$2$2.L$0 = httpRequestBuilder;
        contentEncodingKt$ContentEncoding$2$2.L$1 = outgoingContent;
        return contentEncodingKt$ContentEncoding$2$2.invokeSuspend(Unit.INSTANCE);
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        vz1.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        AbstractC2425a.m6890b(obj);
        HttpRequestBuilder httpRequestBuilder = (HttpRequestBuilder) this.L$0;
        OutgoingContent outgoingContent = (OutgoingContent) this.L$1;
        if (this.$mode.getRequest$ktor_client_encoding()) {
            List<String> list = (List) httpRequestBuilder.getAttributes().getOrNull(ContentEncodingKt.getCompressionListAttribute());
            if (list == null) {
                ContentEncodingKt.LOGGER.mo4279h("Skipping request compression for " + httpRequestBuilder.getUrl() + " because no compressions set");
                return null;
            }
            ContentEncodingKt.LOGGER.mo4279h("Compressing request body for " + httpRequestBuilder.getUrl() + " using " + list);
            Map<String, ContentEncoder> map = this.$encoders;
            ArrayList arrayList = new ArrayList(j10.m6215t0(list, 10));
            for (String str : list) {
                ContentEncoder contentEncoder = map.get(str);
                if (contentEncoder == null) {
                    throw new UnsupportedContentEncodingException(str);
                }
                arrayList.add(contentEncoder);
            }
            if (!arrayList.isEmpty()) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    OutgoingContent outgoingContentCompressed = CompressedContentKt.compressed(outgoingContent, (ContentEncoder) it.next(), httpRequestBuilder.getExecutionContext());
                    if (outgoingContentCompressed != null) {
                        outgoingContent = outgoingContentCompressed;
                    }
                }
                return outgoingContent;
            }
        }
        return null;
    }
}
