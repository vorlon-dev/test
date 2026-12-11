package io.ktor.client.plugins.compression;

import io.ktor.client.statement.HttpResponse;
import io.ktor.client.statement.HttpResponseKt;
import io.ktor.http.HttpMessagePropertiesKt;
import io.ktor.http.HttpMethod;
import io.ktor.util.ContentEncoder;
import java.util.Map;
import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p000.C0522cg;
import p000.ba1;
import p000.kh0;
import p000.nz1;
import p000.pa4;
import p000.vz1;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@kh0(m6769c = "io.ktor.client.plugins.compression.ContentEncodingKt$ContentEncoding$2$3", m6770f = "ContentEncoding.kt", m6771l = {}, m6772m = "invokeSuspend")
public final class ContentEncodingKt$ContentEncoding$2$3 extends pa4 implements ba1 {
    final /* synthetic */ Map<String, ContentEncoder> $encoders;
    final /* synthetic */ ContentEncodingConfig.Mode $mode;
    /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ContentEncodingKt$ContentEncoding$2$3(ContentEncodingConfig.Mode mode, Map<String, ? extends ContentEncoder> map, Continuation<? super ContentEncodingKt$ContentEncoding$2$3> continuation) {
        super(2, continuation);
        this.$mode = mode;
        this.$encoders = map;
    }

    @Override // p000.AbstractC2620on
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ContentEncodingKt$ContentEncoding$2$3 contentEncodingKt$ContentEncoding$2$3 = new ContentEncodingKt$ContentEncoding$2$3(this.$mode, this.$encoders, continuation);
        contentEncodingKt$ContentEncoding$2$3.L$0 = obj;
        return contentEncodingKt$ContentEncoding$2$3;
    }

    @Override // p000.ba1
    public final Object invoke(HttpResponse httpResponse, Continuation<? super HttpResponse> continuation) {
        return ((ContentEncodingKt$ContentEncoding$2$3) create(httpResponse, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        vz1.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        AbstractC2425a.m6890b(obj);
        HttpResponse httpResponse = (HttpResponse) this.L$0;
        if (!this.$mode.getResponse$ktor_client_encoding()) {
            return null;
        }
        HttpMethod method = HttpResponseKt.getRequest(httpResponse).getMethod();
        Long lContentLength = HttpMessagePropertiesKt.contentLength(httpResponse);
        if (lContentLength != null && lContentLength.longValue() == 0) {
            return null;
        }
        if (lContentLength == null && nz1.m7903b(method, HttpMethod.Companion.getHead())) {
            return null;
        }
        return ContentEncodingKt.ContentEncoding$lambda$8$decode(httpResponse.getCall(), this.$encoders, httpResponse);
    }
}
