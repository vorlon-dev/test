package io.ktor.client.plugins.compression;

import io.ktor.client.plugins.api.OnRequestContext;
import io.ktor.client.request.HttpRequestBuilder;
import io.ktor.http.HeadersBuilder;
import io.ktor.http.HttpHeaders;
import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p000.C0522cg;
import p000.ea1;
import p000.kh0;
import p000.pa4;
import p000.vz1;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@kh0(m6769c = "io.ktor.client.plugins.compression.ContentEncodingKt$ContentEncoding$2$1", m6770f = "ContentEncoding.kt", m6771l = {}, m6772m = "invokeSuspend")
public final class ContentEncodingKt$ContentEncoding$2$1 extends pa4 implements ea1 {
    final /* synthetic */ ContentEncodingConfig.Mode $mode;
    final /* synthetic */ String $requestHeader;
    /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ContentEncodingKt$ContentEncoding$2$1(ContentEncodingConfig.Mode mode, String str, Continuation<? super ContentEncodingKt$ContentEncoding$2$1> continuation) {
        super(4, continuation);
        this.$mode = mode;
        this.$requestHeader = str;
    }

    @Override // p000.ea1
    public final Object invoke(OnRequestContext onRequestContext, HttpRequestBuilder httpRequestBuilder, Object obj, Continuation<? super Unit> continuation) {
        ContentEncodingKt$ContentEncoding$2$1 contentEncodingKt$ContentEncoding$2$1 = new ContentEncodingKt$ContentEncoding$2$1(this.$mode, this.$requestHeader, continuation);
        contentEncodingKt$ContentEncoding$2$1.L$0 = httpRequestBuilder;
        return contentEncodingKt$ContentEncoding$2$1.invokeSuspend(Unit.INSTANCE);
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
        if (!this.$mode.getResponse$ktor_client_encoding()) {
            return Unit.INSTANCE;
        }
        HeadersBuilder headers = httpRequestBuilder.getHeaders();
        HttpHeaders httpHeaders = HttpHeaders.INSTANCE;
        if (headers.contains(httpHeaders.getAcceptEncoding())) {
            return Unit.INSTANCE;
        }
        ContentEncodingKt.LOGGER.mo4279h("Adding Accept-Encoding=" + this.$requestHeader + " for " + httpRequestBuilder.getUrl());
        httpRequestBuilder.getHeaders().set(httpHeaders.getAcceptEncoding(), this.$requestHeader);
        return Unit.INSTANCE;
    }
}
