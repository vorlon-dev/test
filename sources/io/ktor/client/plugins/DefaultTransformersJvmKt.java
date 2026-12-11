package io.ktor.client.plugins;

import io.ktor.client.HttpClient;
import io.ktor.client.call.HttpClientCall;
import io.ktor.client.request.HttpRequestBuilder;
import io.ktor.client.statement.HttpResponseContainer;
import io.ktor.client.statement.HttpResponsePipeline;
import io.ktor.http.ContentType;
import io.ktor.http.HttpHeaders;
import io.ktor.http.content.OutgoingContent;
import io.ktor.util.pipeline.PipelineContext;
import io.ktor.util.reflect.TypeInfo;
import io.ktor.utils.p007io.ByteReadChannel;
import io.ktor.utils.p007io.jvm.javaio.BlockingKt;
import io.ktor.utils.p007io.jvm.javaio.ReadingKt;
import java.io.InputStream;
import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p000.C0522cg;
import p000.da1;
import p000.f12;
import p000.fm3;
import p000.kh0;
import p000.nz1;
import p000.pa4;
import p000.vz1;
import p000.xp0;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class DefaultTransformersJvmKt {

    /* JADX INFO: renamed from: io.ktor.client.plugins.DefaultTransformersJvmKt$platformResponseDefaultTransformers$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.ktor.client.plugins.DefaultTransformersJvmKt$platformResponseDefaultTransformers$1", m6770f = "DefaultTransformersJvm.kt", m6771l = {33}, m6772m = "invokeSuspend")
    public static final class C18271 extends pa4 implements da1 {
        private /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        public C18271(Continuation<? super C18271> continuation) {
            super(3, continuation);
        }

        @Override // p000.da1
        public final Object invoke(PipelineContext<HttpResponseContainer, HttpClientCall> pipelineContext, HttpResponseContainer httpResponseContainer, Continuation<? super Unit> continuation) {
            C18271 c18271 = new C18271(continuation);
            c18271.L$0 = pipelineContext;
            c18271.L$1 = httpResponseContainer;
            return c18271.invokeSuspend(Unit.INSTANCE);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                AbstractC2425a.m6890b(obj);
                PipelineContext pipelineContext = (PipelineContext) this.L$0;
                HttpResponseContainer httpResponseContainer = (HttpResponseContainer) this.L$1;
                TypeInfo typeInfoComponent1 = httpResponseContainer.component1();
                Object objComponent2 = httpResponseContainer.component2();
                if (!(objComponent2 instanceof ByteReadChannel)) {
                    return Unit.INSTANCE;
                }
                if (nz1.m7903b(typeInfoComponent1.getType(), fm3.m3701a(InputStream.class))) {
                    HttpResponseContainer httpResponseContainer2 = new HttpResponseContainer(typeInfoComponent1, new C1828x56473813(BlockingKt.toInputStream((ByteReadChannel) objComponent2, (f12) ((HttpClientCall) pipelineContext.getContext()).getCoroutineContext().get(xp0.f19105d))));
                    this.L$0 = null;
                    this.label = 1;
                    if (pipelineContext.proceedWith(httpResponseContainer2, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            } else {
                if (i != 1) {
                    C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                AbstractC2425a.m6890b(obj);
            }
            return Unit.INSTANCE;
        }
    }

    public static final OutgoingContent platformRequestDefaultTransform(ContentType contentType, HttpRequestBuilder httpRequestBuilder, Object obj) {
        httpRequestBuilder.getClass();
        obj.getClass();
        if (obj instanceof InputStream) {
            return new OutgoingContent.ReadChannelContent(httpRequestBuilder, contentType, obj) { // from class: io.ktor.client.plugins.DefaultTransformersJvmKt.platformRequestDefaultTransform.1
                final /* synthetic */ Object $body;
                private final Long contentLength;
                private final ContentType contentType;

                {
                    this.$body = obj;
                    String str = httpRequestBuilder.getHeaders().get(HttpHeaders.INSTANCE.getContentLength());
                    this.contentLength = str != null ? Long.valueOf(Long.parseLong(str)) : null;
                    this.contentType = contentType == null ? ContentType.Application.INSTANCE.getOctetStream() : contentType;
                }

                @Override // io.ktor.http.content.OutgoingContent
                public Long getContentLength() {
                    return this.contentLength;
                }

                @Override // io.ktor.http.content.OutgoingContent
                public ContentType getContentType() {
                    return this.contentType;
                }

                @Override // io.ktor.http.content.OutgoingContent.ReadChannelContent
                public ByteReadChannel readFrom() {
                    return ReadingKt.toByteReadChannelWithArrayPool$default((InputStream) this.$body, null, null, 3, null);
                }
            };
        }
        return null;
    }

    public static final void platformResponseDefaultTransformers(HttpClient httpClient) {
        httpClient.getClass();
        httpClient.getResponsePipeline().intercept(HttpResponsePipeline.Phases.getParse(), new C18271(null));
    }
}
