package io.ktor.client.engine.okhttp;

import io.ktor.client.call.UnsupportedContentTypeException;
import io.ktor.client.engine.UtilsKt;
import io.ktor.client.plugins.HttpTimeoutConfig;
import io.ktor.client.plugins.HttpTimeoutKt;
import io.ktor.client.request.HttpRequestData;
import io.ktor.http.HttpHeaders;
import io.ktor.http.content.OutgoingContent;
import io.ktor.utils.p007io.ByteReadChannel;
import io.ktor.utils.p007io.ByteWriteChannelOperationsKt;
import io.ktor.utils.p007io.WriterScope;
import java.net.SocketTimeoutException;
import java.nio.ByteBuffer;
import java.util.concurrent.CancellationException;
import java.util.concurrent.TimeUnit;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import okhttp3.Headers;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.internal._HeadersCommonKt;
import okhttp3.internal._UtilJvmKt;
import okhttp3.internal.http.HttpMethod;
import p000.C0522cg;
import p000.InterfaceC0444at;
import p000.ba0;
import p000.ba1;
import p000.fa0;
import p000.g36;
import p000.is0;
import p000.kh0;
import p000.nd1;
import p000.pa4;
import p000.qa0;
import p000.s70;
import p000.w50;
import p000.zl3;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class OkHttpEngineKt {

    /* JADX INFO: renamed from: io.ktor.client.engine.okhttp.OkHttpEngineKt$toChannel$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.ktor.client.engine.okhttp.OkHttpEngineKt$toChannel$1", m6770f = "OkHttpEngine.kt", m6771l = {170, 179}, m6772m = "invokeSuspend")
    public static final class C18191 extends pa4 implements ba1 {
        final /* synthetic */ fa0 $context;
        final /* synthetic */ HttpRequestData $requestData;
        final /* synthetic */ InterfaceC0444at $this_toChannel;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C18191(InterfaceC0444at interfaceC0444at, fa0 fa0Var, HttpRequestData httpRequestData, Continuation<? super C18191> continuation) {
            super(2, continuation);
            this.$this_toChannel = interfaceC0444at;
            this.$context = fa0Var;
            this.$requestData = httpRequestData;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$2$lambda$1(zl3 zl3Var, InterfaceC0444at interfaceC0444at, HttpRequestData httpRequestData, fa0 fa0Var, ByteBuffer byteBuffer) throws Throwable {
            Object objM1370i;
            try {
                zl3Var.f20617a = interfaceC0444at.read(byteBuffer);
                return Unit.INSTANCE;
            } catch (Throwable th) {
                th = th;
                try {
                    objM1370i = Result.m12273constructorimpl(g36.m4022h(fa0Var).getCancellationException());
                } catch (Throwable th2) {
                    objM1370i = ba0.m1370i(th2);
                }
                if (Result.m12279isFailureimpl(objM1370i)) {
                    objM1370i = null;
                }
                CancellationException cancellationException = (CancellationException) objM1370i;
                if (cancellationException != null) {
                    th = cancellationException;
                }
                throw OkHttpEngineKt.mapExceptions(th, httpRequestData);
            }
        }

        @Override // p000.AbstractC2620on
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C18191 c18191 = new C18191(this.$this_toChannel, this.$context, this.$requestData, continuation);
            c18191.L$0 = obj;
            return c18191;
        }

        @Override // p000.ba1
        public final Object invoke(WriterScope writerScope, Continuation<? super Unit> continuation) {
            return ((C18191) create(writerScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:47:0x00db  */
        /* JADX WARN: Code duplicated, block: B:49:0x00de  */
        /* JADX WARN: Code duplicated, block: B:54:0x00c7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code restructure failed: missing block: B:30:0x00bc, code lost:
        
            if (r11.flush(r16) == r6) goto L31;
         */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x00bc -> B:8:0x002c). Please report as a decompilation issue!!! */
        @Override // p000.AbstractC2620on
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r17) throws java.lang.Throwable {
            /*
                Method dump skipped, instruction units count: 223
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: io.ktor.client.engine.okhttp.OkHttpEngineKt.C18191.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public static final RequestBody convertToOkHttpBody(OutgoingContent outgoingContent, fa0 fa0Var) {
        outgoingContent.getClass();
        fa0Var.getClass();
        MediaType mediaTypeM8228a = null;
        if (outgoingContent instanceof OutgoingContent.ByteArrayContent) {
            byte[] bArrBytes = ((OutgoingContent.ByteArrayContent) outgoingContent).bytes();
            RequestBody.Companion companion = RequestBody.Companion;
            MediaType.Companion companion2 = MediaType.Companion;
            String strValueOf = String.valueOf(outgoingContent.getContentType());
            companion2.getClass();
            try {
                mediaTypeM8228a = MediaType.Companion.m8228a(strValueOf);
            } catch (IllegalArgumentException unused) {
            }
            int length = bArrBytes.length;
            companion.getClass();
            return RequestBody.Companion.m8238b(mediaTypeM8228a, bArrBytes, 0, length);
        }
        if (outgoingContent instanceof OutgoingContent.ReadChannelContent) {
            return new StreamRequestBody(outgoingContent.getContentLength(), new w50(outgoingContent, 2));
        }
        if (outgoingContent instanceof OutgoingContent.WriteChannelContent) {
            return new StreamRequestBody(outgoingContent.getContentLength(), new is0(5, fa0Var, outgoingContent));
        }
        if (outgoingContent instanceof OutgoingContent.NoContent) {
            RequestBody.Companion.getClass();
            return RequestBody.Companion.m8238b(null, new byte[0], 0, 0);
        }
        if (outgoingContent instanceof OutgoingContent.ContentWrapper) {
            return convertToOkHttpBody(((OutgoingContent.ContentWrapper) outgoingContent).delegate(), fa0Var);
        }
        if (outgoingContent instanceof OutgoingContent.ProtocolUpgrade) {
            throw new UnsupportedContentTypeException(outgoingContent);
        }
        C0522cg.m1945e();
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ByteReadChannel convertToOkHttpBody$lambda$3(OutgoingContent outgoingContent) {
        return ((OutgoingContent.ReadChannelContent) outgoingContent).readFrom();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ByteReadChannel convertToOkHttpBody$lambda$4(fa0 fa0Var, OutgoingContent outgoingContent) {
        return ByteWriteChannelOperationsKt.writer$default((qa0) nd1.f11104a, fa0Var, false, (ba1) new OkHttpEngineKt$convertToOkHttpBody$3$1(outgoingContent, null), 2, (Object) null).getChannel();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Request convertToOkHttpRequest(HttpRequestData httpRequestData, fa0 fa0Var) {
        Request.Builder builder = new Request.Builder();
        builder.m8236c(httpRequestData.getUrl().toString());
        UtilsKt.mergeHeaders(httpRequestData.getHeaders(), httpRequestData.getBody(), new s70(builder, 1));
        builder.m8235b(httpRequestData.getMethod().getValue(), HttpMethod.m8416b(httpRequestData.getMethod().getValue()) ? convertToOkHttpBody(httpRequestData.getBody(), fa0Var) : null);
        return new Request(builder);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit convertToOkHttpRequest$lambda$1$lambda$0(Request.Builder builder, String str, String str2) {
        str.getClass();
        str2.getClass();
        if (str.equals(HttpHeaders.INSTANCE.getContentLength())) {
            return Unit.INSTANCE;
        }
        Headers.Builder builder2 = builder.f12128c;
        builder2.getClass();
        _HeadersCommonKt.m8252b(str);
        _HeadersCommonKt.m8253c(str2, str);
        _HeadersCommonKt.m8251a(builder2, str, str2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Throwable mapExceptions(Throwable th, HttpRequestData httpRequestData) {
        return th instanceof SocketTimeoutException ? HttpTimeoutKt.SocketTimeoutException(httpRequestData, th) : th;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OkHttpClient.Builder setupTimeoutAttributes(OkHttpClient.Builder builder, HttpTimeoutConfig httpTimeoutConfig) {
        Long connectTimeoutMillis = httpTimeoutConfig.getConnectTimeoutMillis();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        if (connectTimeoutMillis != null) {
            long jConvertLongTimeoutToLongWithInfiniteAsZero = HttpTimeoutKt.convertLongTimeoutToLongWithInfiniteAsZero(connectTimeoutMillis.longValue());
            builder.getClass();
            timeUnit.getClass();
            builder.f12109y = _UtilJvmKt.m8274b(jConvertLongTimeoutToLongWithInfiniteAsZero, timeUnit);
        }
        Long socketTimeoutMillis = httpTimeoutConfig.getSocketTimeoutMillis();
        if (socketTimeoutMillis != null) {
            long jLongValue = socketTimeoutMillis.longValue();
            long jConvertLongTimeoutToLongWithInfiniteAsZero2 = HttpTimeoutKt.convertLongTimeoutToLongWithInfiniteAsZero(jLongValue);
            builder.getClass();
            timeUnit.getClass();
            builder.f12110z = _UtilJvmKt.m8274b(jConvertLongTimeoutToLongWithInfiniteAsZero2, timeUnit);
            builder.f12080A = _UtilJvmKt.m8274b(HttpTimeoutKt.convertLongTimeoutToLongWithInfiniteAsZero(jLongValue), timeUnit);
        }
        return builder;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ByteReadChannel toChannel(InterfaceC0444at interfaceC0444at, fa0 fa0Var, HttpRequestData httpRequestData) {
        return ByteWriteChannelOperationsKt.writer$default((qa0) nd1.f11104a, fa0Var, false, (ba1) new C18191(interfaceC0444at, fa0Var, httpRequestData, null), 2, (Object) null).getChannel();
    }
}
