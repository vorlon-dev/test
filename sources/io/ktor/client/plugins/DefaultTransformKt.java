package io.ktor.client.plugins;

import androidx.media3.container.MdtaMetadataEntry;
import androidx.media3.extractor.p003ts.TsExtractor;
import com.google.firebase.firestore.index.FirestoreIndexValueWriter;
import com.ryanheise.audioservice.AudioService;
import io.ktor.client.HttpClient;
import io.ktor.client.call.HttpClientCall;
import io.ktor.client.request.HttpRequestBuilder;
import io.ktor.client.request.HttpRequestPipeline;
import io.ktor.client.statement.HttpResponse;
import io.ktor.client.statement.HttpResponseContainer;
import io.ktor.client.statement.HttpResponsePipeline;
import io.ktor.http.ContentType;
import io.ktor.http.Headers;
import io.ktor.http.HeadersBuilder;
import io.ktor.http.HttpHeaders;
import io.ktor.http.HttpMessageBuilder;
import io.ktor.http.HttpMessagePropertiesKt;
import io.ktor.http.HttpMethod;
import io.ktor.http.HttpStatusCode;
import io.ktor.http.cio.CIOMultipartDataBase;
import io.ktor.http.content.MultiPartData;
import io.ktor.http.content.OutgoingContent;
import io.ktor.http.content.TextContent;
import io.ktor.util.logging.KtorSimpleLoggerJvmKt;
import io.ktor.util.pipeline.PipelineContext;
import io.ktor.util.reflect.TypeInfo;
import io.ktor.utils.p007io.ByteReadChannel;
import io.ktor.utils.p007io.ByteReadChannelKt;
import io.ktor.utils.p007io.ByteReadChannelOperationsKt;
import io.ktor.utils.p007io.ByteWriteChannelOperationsKt;
import io.ktor.utils.p007io.DeprecationKt;
import io.ktor.utils.p007io.WriterJob;
import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p000.C0522cg;
import p000.a73;
import p000.ba1;
import p000.d42;
import p000.da1;
import p000.f12;
import p000.f40;
import p000.fm3;
import p000.h12;
import p000.i44;
import p000.kh0;
import p000.nz1;
import p000.pa4;
import p000.qa0;
import p000.vz1;
import p000.xp0;
import p000.yc2;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class DefaultTransformKt {
    private static final yc2 LOGGER = KtorSimpleLoggerJvmKt.KtorSimpleLogger("io.ktor.client.plugins.defaultTransformers");

    /* JADX INFO: renamed from: io.ktor.client.plugins.DefaultTransformKt$defaultTransformers$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.ktor.client.plugins.DefaultTransformKt$defaultTransformers$1", m6770f = "DefaultTransform.kt", m6771l = {FirestoreIndexValueWriter.INDEX_TYPE_REFERENCE_SEGMENT}, m6772m = "invokeSuspend")
    public static final class C18241 extends pa4 implements da1 {
        private /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        public C18241(Continuation<? super C18241> continuation) {
            super(3, continuation);
        }

        @Override // p000.da1
        public final Object invoke(PipelineContext<Object, HttpRequestBuilder> pipelineContext, Object obj, Continuation<? super Unit> continuation) {
            C18241 c18241 = new C18241(continuation);
            c18241.L$0 = pipelineContext;
            c18241.L$1 = obj;
            return c18241.invokeSuspend(Unit.INSTANCE);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            OutgoingContent outgoingContentPlatformRequestDefaultTransform;
            Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                AbstractC2425a.m6890b(obj);
                final PipelineContext pipelineContext = (PipelineContext) this.L$0;
                final Object obj2 = this.L$1;
                HeadersBuilder headers = ((HttpRequestBuilder) pipelineContext.getContext()).getHeaders();
                HttpHeaders httpHeaders = HttpHeaders.INSTANCE;
                if (headers.get(httpHeaders.getAccept()) == null) {
                    ((HttpRequestBuilder) pipelineContext.getContext()).getHeaders().append(httpHeaders.getAccept(), "*/*");
                }
                final ContentType contentType = HttpMessagePropertiesKt.contentType((HttpMessageBuilder) pipelineContext.getContext());
                if (obj2 instanceof String) {
                    String str = (String) obj2;
                    if (contentType == null) {
                        contentType = ContentType.Text.INSTANCE.getPlain();
                    }
                    outgoingContentPlatformRequestDefaultTransform = new TextContent(str, contentType, null, 4, null);
                } else if (obj2 instanceof byte[]) {
                    outgoingContentPlatformRequestDefaultTransform = new OutgoingContent.ByteArrayContent(contentType, obj2) { // from class: io.ktor.client.plugins.DefaultTransformKt$defaultTransformers$1$content$1
                        final /* synthetic */ Object $body;
                        private final long contentLength;
                        private final ContentType contentType;

                        {
                            this.$body = obj2;
                            this.contentType = contentType == null ? ContentType.Application.INSTANCE.getOctetStream() : contentType;
                            this.contentLength = ((byte[]) obj2).length;
                        }

                        @Override // io.ktor.http.content.OutgoingContent.ByteArrayContent
                        public byte[] bytes() {
                            return (byte[]) this.$body;
                        }

                        @Override // io.ktor.http.content.OutgoingContent
                        public Long getContentLength() {
                            return Long.valueOf(this.contentLength);
                        }

                        @Override // io.ktor.http.content.OutgoingContent
                        public ContentType getContentType() {
                            return this.contentType;
                        }
                    };
                } else if (obj2 instanceof ByteReadChannel) {
                    outgoingContentPlatformRequestDefaultTransform = new OutgoingContent.ReadChannelContent(pipelineContext, contentType, obj2) { // from class: io.ktor.client.plugins.DefaultTransformKt$defaultTransformers$1$content$2
                        final /* synthetic */ Object $body;
                        private final Long contentLength;
                        private final ContentType contentType;

                        {
                            this.$body = obj2;
                            String str2 = pipelineContext.getContext().getHeaders().get(HttpHeaders.INSTANCE.getContentLength());
                            this.contentLength = str2 != null ? Long.valueOf(Long.parseLong(str2)) : null;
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
                            return (ByteReadChannel) this.$body;
                        }
                    };
                } else {
                    outgoingContentPlatformRequestDefaultTransform = obj2 instanceof OutgoingContent ? (OutgoingContent) obj2 : DefaultTransformersJvmKt.platformRequestDefaultTransform(contentType, (HttpRequestBuilder) pipelineContext.getContext(), obj2);
                }
                if ((outgoingContentPlatformRequestDefaultTransform != null ? outgoingContentPlatformRequestDefaultTransform.getContentType() : null) != null) {
                    ((HttpRequestBuilder) pipelineContext.getContext()).getHeaders().remove(httpHeaders.getContentType());
                    DefaultTransformKt.LOGGER.mo4279h("Transformed with default transformers request body for " + ((HttpRequestBuilder) pipelineContext.getContext()).getUrl() + " from " + fm3.m3701a(obj2.getClass()));
                    this.L$0 = null;
                    this.label = 1;
                    if (pipelineContext.proceedWith(outgoingContentPlatformRequestDefaultTransform, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: io.ktor.client.plugins.DefaultTransformKt$defaultTransformers$2 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.ktor.client.plugins.DefaultTransformKt$defaultTransformers$2", m6770f = "DefaultTransform.kt", m6771l = {TsExtractor.TS_SYNC_BYTE, MdtaMetadataEntry.TYPE_INDICATOR_8_BIT_UNSIGNED_INT, MdtaMetadataEntry.TYPE_INDICATOR_8_BIT_UNSIGNED_INT, 80, 80, 84, AudioService.KEYCODE_BYPASS_PLAY, 115, 120, TsExtractor.TS_STREAM_TYPE_DTS_HD}, m6772m = "invokeSuspend")
    public static final class C18252 extends pa4 implements da1 {
        final /* synthetic */ HttpClient $this_defaultTransformers;
        private /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        Object L$2;
        Object L$3;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C18252(HttpClient httpClient, Continuation<? super C18252> continuation) {
            super(3, continuation);
            this.$this_defaultTransformers = httpClient;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$1$lambda$0(f40 f40Var) {
            ((h12) f40Var).m4397O();
            return Unit.INSTANCE;
        }

        @Override // p000.da1
        public final Object invoke(PipelineContext<HttpResponseContainer, HttpClientCall> pipelineContext, HttpResponseContainer httpResponseContainer, Continuation<? super Unit> continuation) {
            C18252 c18252 = new C18252(this.$this_defaultTransformers, continuation);
            c18252.L$0 = pipelineContext;
            c18252.L$1 = httpResponseContainer;
            return c18252.invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:100:0x033d  */
        /* JADX WARN: Code duplicated, block: B:37:0x0168  */
        /* JADX WARN: Code duplicated, block: B:52:0x01cd  */
        /* JADX WARN: Code duplicated, block: B:56:0x01e6  */
        /* JADX WARN: Code duplicated, block: B:97:0x0335  */
        /* JADX WARN: Instruction removed from duplicated block: B:100:0x033d, please report this as an issue */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) throws Throwable {
            PipelineContext pipelineContext;
            TypeInfo typeInfoComponent1;
            Object remaining;
            PipelineContext pipelineContext2;
            TypeInfo typeInfo;
            Object objProceedWith;
            TypeInfo typeInfo2;
            Object objProceedWith2;
            Object objProceedWith3;
            Object byteArray;
            PipelineContext pipelineContext3;
            Object remaining2;
            PipelineContext pipelineContext4;
            TypeInfo typeInfo3;
            Object objProceedWith4;
            Object objProceedWith5;
            Object objProceedWith6;
            byte[] bArr;
            Long lContentLength;
            Object objProceedWith7;
            TypeInfo typeInfo4;
            Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
            Object obj2 = null;
            switch (this.label) {
                case 0:
                    AbstractC2425a.m6890b(obj);
                    pipelineContext = (PipelineContext) this.L$0;
                    HttpResponseContainer httpResponseContainer = (HttpResponseContainer) this.L$1;
                    typeInfoComponent1 = httpResponseContainer.component1();
                    Object objComponent2 = httpResponseContainer.component2();
                    if (!(objComponent2 instanceof ByteReadChannel)) {
                        return Unit.INSTANCE;
                    }
                    HttpResponse response = ((HttpClientCall) pipelineContext.getContext()).getResponse();
                    d42 type = typeInfoComponent1.getType();
                    if (nz1.m7903b(type, fm3.m3701a(Unit.class))) {
                        ByteReadChannelKt.cancel((ByteReadChannel) objComponent2);
                        HttpResponseContainer httpResponseContainer2 = new HttpResponseContainer(typeInfoComponent1, Unit.INSTANCE);
                        this.L$0 = pipelineContext;
                        this.L$1 = typeInfoComponent1;
                        this.label = 1;
                        objProceedWith4 = pipelineContext.proceedWith(httpResponseContainer2, this);
                        if (objProceedWith4 != coroutine_suspended) {
                            typeInfo2 = typeInfoComponent1;
                            obj2 = (HttpResponseContainer) objProceedWith4;
                            typeInfoComponent1 = typeInfo2;
                            if (obj2 != null) {
                                DefaultTransformKt.LOGGER.mo4279h("Transformed with default transformers response body for " + ((HttpClientCall) pipelineContext.getContext()).getRequest().getUrl() + " to " + typeInfoComponent1.getType());
                            }
                            return Unit.INSTANCE;
                        }
                    } else if (nz1.m7903b(type, fm3.m3701a(Integer.TYPE))) {
                        this.L$0 = pipelineContext;
                        this.L$1 = typeInfoComponent1;
                        this.L$2 = pipelineContext;
                        this.L$3 = typeInfoComponent1;
                        this.label = 2;
                        remaining2 = ByteReadChannelOperationsKt.readRemaining((ByteReadChannel) objComponent2, this);
                        if (remaining2 != coroutine_suspended) {
                            pipelineContext4 = pipelineContext;
                            typeInfo3 = typeInfoComponent1;
                            HttpResponseContainer httpResponseContainer3 = new HttpResponseContainer(typeInfoComponent1, new Integer(Integer.parseInt(DeprecationKt.readText((i44) remaining2))));
                            this.L$0 = pipelineContext;
                            this.L$1 = typeInfo3;
                            this.L$2 = null;
                            this.L$3 = null;
                            this.label = 3;
                            objProceedWith5 = pipelineContext4.proceedWith(httpResponseContainer3, this);
                            if (objProceedWith5 != coroutine_suspended) {
                                typeInfo2 = typeInfo3;
                                obj2 = (HttpResponseContainer) objProceedWith5;
                                typeInfoComponent1 = typeInfo2;
                                if (obj2 != null) {
                                    DefaultTransformKt.LOGGER.mo4279h("Transformed with default transformers response body for " + ((HttpClientCall) pipelineContext.getContext()).getRequest().getUrl() + " to " + typeInfoComponent1.getType());
                                }
                                return Unit.INSTANCE;
                            }
                        }
                    } else if (nz1.m7903b(type, fm3.m3701a(i44.class)) || nz1.m7903b(type, fm3.m3701a(i44.class))) {
                        this.L$0 = pipelineContext;
                        this.L$1 = typeInfoComponent1;
                        this.L$2 = pipelineContext;
                        this.L$3 = typeInfoComponent1;
                        this.label = 4;
                        remaining = ByteReadChannelOperationsKt.readRemaining((ByteReadChannel) objComponent2, this);
                        if (remaining != coroutine_suspended) {
                            pipelineContext2 = pipelineContext;
                            typeInfo = typeInfoComponent1;
                            HttpResponseContainer httpResponseContainer4 = new HttpResponseContainer(typeInfoComponent1, remaining);
                            this.L$0 = pipelineContext;
                            this.L$1 = typeInfo;
                            this.L$2 = null;
                            this.L$3 = null;
                            this.label = 5;
                            objProceedWith6 = pipelineContext2.proceedWith(httpResponseContainer4, this);
                            if (objProceedWith6 != coroutine_suspended) {
                                typeInfo2 = typeInfo;
                                obj2 = (HttpResponseContainer) objProceedWith6;
                                typeInfoComponent1 = typeInfo2;
                                if (obj2 != null) {
                                    DefaultTransformKt.LOGGER.mo4279h("Transformed with default transformers response body for " + ((HttpClientCall) pipelineContext.getContext()).getRequest().getUrl() + " to " + typeInfoComponent1.getType());
                                }
                                return Unit.INSTANCE;
                            }
                        }
                    } else if (nz1.m7903b(type, fm3.m3701a(byte[].class))) {
                        this.L$0 = pipelineContext;
                        this.L$1 = typeInfoComponent1;
                        this.label = 6;
                        byteArray = ByteReadChannelOperationsKt.toByteArray((ByteReadChannel) objComponent2, this);
                        if (byteArray != coroutine_suspended) {
                            pipelineContext3 = pipelineContext;
                            bArr = (byte[]) byteArray;
                            lContentLength = HttpMessagePropertiesKt.contentLength(((HttpClientCall) pipelineContext3.getContext()).getResponse());
                            if (!nz1.m7903b(((HttpClientCall) pipelineContext3.getContext()).getRequest().getMethod(), HttpMethod.Companion.getHead())) {
                                DefaultTransformKt.checkContentLength(lContentLength, bArr.length);
                            }
                            HttpResponseContainer httpResponseContainer5 = new HttpResponseContainer(typeInfoComponent1, bArr);
                            this.L$0 = pipelineContext3;
                            this.L$1 = typeInfoComponent1;
                            this.label = 7;
                            objProceedWith7 = pipelineContext3.proceedWith(httpResponseContainer5, this);
                            if (objProceedWith7 != coroutine_suspended) {
                                typeInfo4 = typeInfoComponent1;
                                typeInfoComponent1 = typeInfo4;
                                pipelineContext = pipelineContext3;
                                obj2 = (HttpResponseContainer) objProceedWith7;
                                if (obj2 != null) {
                                    DefaultTransformKt.LOGGER.mo4279h("Transformed with default transformers response body for " + ((HttpClientCall) pipelineContext.getContext()).getRequest().getUrl() + " to " + typeInfoComponent1.getType());
                                }
                                return Unit.INSTANCE;
                            }
                        }
                    } else if (nz1.m7903b(type, fm3.m3701a(ByteReadChannel.class))) {
                        h12 h12Var = new h12((f12) response.getCoroutineContext().get(xp0.f19105d));
                        WriterJob writerJobWriter$default = ByteWriteChannelOperationsKt.writer$default((qa0) pipelineContext, this.$this_defaultTransformers.getCoroutineContext(), false, (ba1) new DefaultTransformKt$defaultTransformers$2$result$channel$1(objComponent2, response, null), 2, (Object) null);
                        ByteWriteChannelOperationsKt.invokeOnCompletion(writerJobWriter$default, new C1836a(h12Var, 0));
                        HttpResponseContainer httpResponseContainer6 = new HttpResponseContainer(typeInfoComponent1, writerJobWriter$default.getChannel());
                        this.L$0 = pipelineContext;
                        this.L$1 = typeInfoComponent1;
                        this.label = 8;
                        objProceedWith3 = pipelineContext.proceedWith(httpResponseContainer6, this);
                        if (objProceedWith3 != coroutine_suspended) {
                            typeInfo2 = typeInfoComponent1;
                            obj2 = (HttpResponseContainer) objProceedWith3;
                            typeInfoComponent1 = typeInfo2;
                            if (obj2 != null) {
                                DefaultTransformKt.LOGGER.mo4279h("Transformed with default transformers response body for " + ((HttpClientCall) pipelineContext.getContext()).getRequest().getUrl() + " to " + typeInfoComponent1.getType());
                            }
                            return Unit.INSTANCE;
                        }
                    } else {
                        if (!nz1.m7903b(type, fm3.m3701a(HttpStatusCode.class))) {
                            if (nz1.m7903b(type, fm3.m3701a(MultiPartData.class))) {
                                Headers headers = ((HttpClientCall) pipelineContext.getContext()).getResponse().getHeaders();
                                HttpHeaders httpHeaders = HttpHeaders.INSTANCE;
                                String str = headers.get(httpHeaders.getContentType());
                                if (str == null) {
                                    C0522cg.m1953m("No content type provided for multipart");
                                    return null;
                                }
                                ContentType contentType = ContentType.Companion.parse(str);
                                if (!contentType.match(ContentType.MultiPart.INSTANCE.getFormData())) {
                                    a73.m207r(contentType, "Expected multipart/form-data, got ");
                                    return null;
                                }
                                String str2 = ((HttpClientCall) pipelineContext.getContext()).getResponse().getHeaders().get(httpHeaders.getContentLength());
                                HttpResponseContainer httpResponseContainer7 = new HttpResponseContainer(typeInfoComponent1, new CIOMultipartDataBase(pipelineContext.getCoroutineContext(), (ByteReadChannel) objComponent2, str, str2 != null ? new Long(Long.parseLong(str2)) : null, 0L, 16, null));
                                this.L$0 = pipelineContext;
                                this.L$1 = typeInfoComponent1;
                                this.label = 10;
                                objProceedWith = pipelineContext.proceedWith(httpResponseContainer7, this);
                                if (objProceedWith != coroutine_suspended) {
                                    typeInfo2 = typeInfoComponent1;
                                    obj2 = (HttpResponseContainer) objProceedWith;
                                    typeInfoComponent1 = typeInfo2;
                                }
                            }
                            if (obj2 != null) {
                                DefaultTransformKt.LOGGER.mo4279h("Transformed with default transformers response body for " + ((HttpClientCall) pipelineContext.getContext()).getRequest().getUrl() + " to " + typeInfoComponent1.getType());
                            }
                            return Unit.INSTANCE;
                        }
                        ByteReadChannelKt.cancel((ByteReadChannel) objComponent2);
                        HttpResponseContainer httpResponseContainer8 = new HttpResponseContainer(typeInfoComponent1, response.getStatus());
                        this.L$0 = pipelineContext;
                        this.L$1 = typeInfoComponent1;
                        this.label = 9;
                        objProceedWith2 = pipelineContext.proceedWith(httpResponseContainer8, this);
                        if (objProceedWith2 != coroutine_suspended) {
                            typeInfo2 = typeInfoComponent1;
                            obj2 = (HttpResponseContainer) objProceedWith2;
                            typeInfoComponent1 = typeInfo2;
                            if (obj2 != null) {
                                DefaultTransformKt.LOGGER.mo4279h("Transformed with default transformers response body for " + ((HttpClientCall) pipelineContext.getContext()).getRequest().getUrl() + " to " + typeInfoComponent1.getType());
                            }
                            return Unit.INSTANCE;
                        }
                    }
                    return coroutine_suspended;
                case 1:
                    typeInfo2 = (TypeInfo) this.L$1;
                    PipelineContext pipelineContext5 = (PipelineContext) this.L$0;
                    AbstractC2425a.m6890b(obj);
                    pipelineContext = pipelineContext5;
                    objProceedWith4 = obj;
                    obj2 = (HttpResponseContainer) objProceedWith4;
                    typeInfoComponent1 = typeInfo2;
                    if (obj2 != null) {
                        DefaultTransformKt.LOGGER.mo4279h("Transformed with default transformers response body for " + ((HttpClientCall) pipelineContext.getContext()).getRequest().getUrl() + " to " + typeInfoComponent1.getType());
                    }
                    return Unit.INSTANCE;
                case 2:
                    TypeInfo typeInfo5 = (TypeInfo) this.L$3;
                    PipelineContext pipelineContext6 = (PipelineContext) this.L$2;
                    typeInfo3 = (TypeInfo) this.L$1;
                    PipelineContext pipelineContext7 = (PipelineContext) this.L$0;
                    AbstractC2425a.m6890b(obj);
                    pipelineContext4 = pipelineContext6;
                    pipelineContext = pipelineContext7;
                    typeInfoComponent1 = typeInfo5;
                    remaining2 = obj;
                    HttpResponseContainer httpResponseContainer9 = new HttpResponseContainer(typeInfoComponent1, new Integer(Integer.parseInt(DeprecationKt.readText((i44) remaining2))));
                    this.L$0 = pipelineContext;
                    this.L$1 = typeInfo3;
                    this.L$2 = null;
                    this.L$3 = null;
                    this.label = 3;
                    objProceedWith5 = pipelineContext4.proceedWith(httpResponseContainer9, this);
                    if (objProceedWith5 != coroutine_suspended) {
                        typeInfo2 = typeInfo3;
                        obj2 = (HttpResponseContainer) objProceedWith5;
                        typeInfoComponent1 = typeInfo2;
                        if (obj2 != null) {
                            DefaultTransformKt.LOGGER.mo4279h("Transformed with default transformers response body for " + ((HttpClientCall) pipelineContext.getContext()).getRequest().getUrl() + " to " + typeInfoComponent1.getType());
                        }
                        return Unit.INSTANCE;
                    }
                    return coroutine_suspended;
                case 3:
                    typeInfo2 = (TypeInfo) this.L$1;
                    PipelineContext pipelineContext8 = (PipelineContext) this.L$0;
                    AbstractC2425a.m6890b(obj);
                    pipelineContext = pipelineContext8;
                    objProceedWith5 = obj;
                    obj2 = (HttpResponseContainer) objProceedWith5;
                    typeInfoComponent1 = typeInfo2;
                    if (obj2 != null) {
                        DefaultTransformKt.LOGGER.mo4279h("Transformed with default transformers response body for " + ((HttpClientCall) pipelineContext.getContext()).getRequest().getUrl() + " to " + typeInfoComponent1.getType());
                    }
                    return Unit.INSTANCE;
                case 4:
                    TypeInfo typeInfo6 = (TypeInfo) this.L$3;
                    PipelineContext pipelineContext9 = (PipelineContext) this.L$2;
                    typeInfo = (TypeInfo) this.L$1;
                    PipelineContext pipelineContext10 = (PipelineContext) this.L$0;
                    AbstractC2425a.m6890b(obj);
                    pipelineContext2 = pipelineContext9;
                    pipelineContext = pipelineContext10;
                    typeInfoComponent1 = typeInfo6;
                    remaining = obj;
                    HttpResponseContainer httpResponseContainer10 = new HttpResponseContainer(typeInfoComponent1, remaining);
                    this.L$0 = pipelineContext;
                    this.L$1 = typeInfo;
                    this.L$2 = null;
                    this.L$3 = null;
                    this.label = 5;
                    objProceedWith6 = pipelineContext2.proceedWith(httpResponseContainer10, this);
                    if (objProceedWith6 != coroutine_suspended) {
                        typeInfo2 = typeInfo;
                        obj2 = (HttpResponseContainer) objProceedWith6;
                        typeInfoComponent1 = typeInfo2;
                        if (obj2 != null) {
                            DefaultTransformKt.LOGGER.mo4279h("Transformed with default transformers response body for " + ((HttpClientCall) pipelineContext.getContext()).getRequest().getUrl() + " to " + typeInfoComponent1.getType());
                        }
                        return Unit.INSTANCE;
                    }
                    return coroutine_suspended;
                case 5:
                    typeInfo2 = (TypeInfo) this.L$1;
                    PipelineContext pipelineContext11 = (PipelineContext) this.L$0;
                    AbstractC2425a.m6890b(obj);
                    pipelineContext = pipelineContext11;
                    objProceedWith6 = obj;
                    obj2 = (HttpResponseContainer) objProceedWith6;
                    typeInfoComponent1 = typeInfo2;
                    if (obj2 != null) {
                        DefaultTransformKt.LOGGER.mo4279h("Transformed with default transformers response body for " + ((HttpClientCall) pipelineContext.getContext()).getRequest().getUrl() + " to " + typeInfoComponent1.getType());
                    }
                    return Unit.INSTANCE;
                case 6:
                    TypeInfo typeInfo7 = (TypeInfo) this.L$1;
                    pipelineContext3 = (PipelineContext) this.L$0;
                    AbstractC2425a.m6890b(obj);
                    typeInfoComponent1 = typeInfo7;
                    byteArray = obj;
                    bArr = (byte[]) byteArray;
                    lContentLength = HttpMessagePropertiesKt.contentLength(((HttpClientCall) pipelineContext3.getContext()).getResponse());
                    if (!nz1.m7903b(((HttpClientCall) pipelineContext3.getContext()).getRequest().getMethod(), HttpMethod.Companion.getHead())) {
                        DefaultTransformKt.checkContentLength(lContentLength, bArr.length);
                    }
                    HttpResponseContainer httpResponseContainer11 = new HttpResponseContainer(typeInfoComponent1, bArr);
                    this.L$0 = pipelineContext3;
                    this.L$1 = typeInfoComponent1;
                    this.label = 7;
                    objProceedWith7 = pipelineContext3.proceedWith(httpResponseContainer11, this);
                    if (objProceedWith7 != coroutine_suspended) {
                        typeInfo4 = typeInfoComponent1;
                        typeInfoComponent1 = typeInfo4;
                        pipelineContext = pipelineContext3;
                        obj2 = (HttpResponseContainer) objProceedWith7;
                        if (obj2 != null) {
                            DefaultTransformKt.LOGGER.mo4279h("Transformed with default transformers response body for " + ((HttpClientCall) pipelineContext.getContext()).getRequest().getUrl() + " to " + typeInfoComponent1.getType());
                        }
                        return Unit.INSTANCE;
                    }
                    return coroutine_suspended;
                case 7:
                    typeInfo4 = (TypeInfo) this.L$1;
                    PipelineContext pipelineContext12 = (PipelineContext) this.L$0;
                    AbstractC2425a.m6890b(obj);
                    pipelineContext3 = pipelineContext12;
                    objProceedWith7 = obj;
                    typeInfoComponent1 = typeInfo4;
                    pipelineContext = pipelineContext3;
                    obj2 = (HttpResponseContainer) objProceedWith7;
                    if (obj2 != null) {
                        DefaultTransformKt.LOGGER.mo4279h("Transformed with default transformers response body for " + ((HttpClientCall) pipelineContext.getContext()).getRequest().getUrl() + " to " + typeInfoComponent1.getType());
                    }
                    return Unit.INSTANCE;
                case 8:
                    typeInfo2 = (TypeInfo) this.L$1;
                    PipelineContext pipelineContext13 = (PipelineContext) this.L$0;
                    AbstractC2425a.m6890b(obj);
                    pipelineContext = pipelineContext13;
                    objProceedWith3 = obj;
                    obj2 = (HttpResponseContainer) objProceedWith3;
                    typeInfoComponent1 = typeInfo2;
                    if (obj2 != null) {
                        DefaultTransformKt.LOGGER.mo4279h("Transformed with default transformers response body for " + ((HttpClientCall) pipelineContext.getContext()).getRequest().getUrl() + " to " + typeInfoComponent1.getType());
                    }
                    return Unit.INSTANCE;
                case 9:
                    typeInfo2 = (TypeInfo) this.L$1;
                    PipelineContext pipelineContext14 = (PipelineContext) this.L$0;
                    AbstractC2425a.m6890b(obj);
                    pipelineContext = pipelineContext14;
                    objProceedWith2 = obj;
                    obj2 = (HttpResponseContainer) objProceedWith2;
                    typeInfoComponent1 = typeInfo2;
                    if (obj2 != null) {
                        DefaultTransformKt.LOGGER.mo4279h("Transformed with default transformers response body for " + ((HttpClientCall) pipelineContext.getContext()).getRequest().getUrl() + " to " + typeInfoComponent1.getType());
                    }
                    return Unit.INSTANCE;
                case 10:
                    typeInfo2 = (TypeInfo) this.L$1;
                    PipelineContext pipelineContext15 = (PipelineContext) this.L$0;
                    AbstractC2425a.m6890b(obj);
                    pipelineContext = pipelineContext15;
                    objProceedWith = obj;
                    obj2 = (HttpResponseContainer) objProceedWith;
                    typeInfoComponent1 = typeInfo2;
                    if (obj2 != null) {
                        DefaultTransformKt.LOGGER.mo4279h("Transformed with default transformers response body for " + ((HttpClientCall) pipelineContext.getContext()).getRequest().getUrl() + " to " + typeInfoComponent1.getType());
                    }
                    return Unit.INSTANCE;
                default:
                    C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                    return null;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void checkContentLength(Long l, long j) {
        if (l == null || l.longValue() == j) {
            return;
        }
        throw new IllegalStateException(("Content-Length mismatch: expected " + l + " bytes, but received " + j + " bytes").toString());
    }

    public static final void defaultTransformers(HttpClient httpClient) {
        httpClient.getClass();
        httpClient.getRequestPipeline().intercept(HttpRequestPipeline.Phases.getRender(), new C18241(null));
        httpClient.getResponsePipeline().intercept(HttpResponsePipeline.Phases.getParse(), new C18252(httpClient, null));
        DefaultTransformersJvmKt.platformResponseDefaultTransformers(httpClient);
    }
}
