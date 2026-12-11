package io.ktor.client.statement;

import io.ktor.client.call.HttpClientCall;
import io.ktor.client.request.HttpRequest;
import io.ktor.http.HttpMessagePropertiesKt;
import io.ktor.util.reflect.TypeInfo;
import io.ktor.utils.p007io.ByteReadChannel;
import io.ktor.utils.p007io.InternalAPI;
import io.ktor.utils.p007io.charsets.EncodingKt;
import java.nio.charset.Charset;
import java.nio.charset.CharsetDecoder;
import kotlin.AbstractC2425a;
import kotlin.coroutines.Continuation;
import p000.C0522cg;
import p000.C1337dz;
import p000.C2542my;
import p000.da0;
import p000.f40;
import p000.fm3;
import p000.h12;
import p000.i44;
import p000.kh0;
import p000.mm4;
import p000.vz1;
import p000.xp0;
import p000.z80;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class HttpResponseKt {

    /* JADX INFO: renamed from: io.ktor.client.statement.HttpResponseKt$bodyAsBytes$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.ktor.client.statement.HttpResponseKt", m6770f = "HttpResponse.kt", m6771l = {147}, m6772m = "bodyAsBytes")
    public static final class C19301 extends z80 {
        int label;
        /* synthetic */ Object result;

        public C19301(Continuation<? super C19301> continuation) {
            super(continuation);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HttpResponseKt.bodyAsBytes(null, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.client.statement.HttpResponseKt$bodyAsChannel$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.ktor.client.statement.HttpResponseKt", m6770f = "HttpResponse.kt", m6771l = {147}, m6772m = "bodyAsChannel")
    public static final class C19311 extends z80 {
        int label;
        /* synthetic */ Object result;

        public C19311(Continuation<? super C19311> continuation) {
            super(continuation);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HttpResponseKt.bodyAsChannel(null, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.client.statement.HttpResponseKt$bodyAsText$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.ktor.client.statement.HttpResponseKt", m6770f = "HttpResponse.kt", m6771l = {147}, m6772m = "bodyAsText")
    public static final class C19321 extends z80 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C19321(Continuation<? super C19321> continuation) {
            super(continuation);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HttpResponseKt.bodyAsText(null, null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object bodyAsBytes(HttpResponse httpResponse, Continuation<? super byte[]> continuation) {
        C19301 c19301;
        mm4 mm4VarM3702b;
        if (continuation instanceof C19301) {
            c19301 = (C19301) continuation;
            int i = c19301.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c19301.label = i - Integer.MIN_VALUE;
            } else {
                c19301 = new C19301(continuation);
            }
        } else {
            c19301 = new C19301(continuation);
        }
        Object objBodyNullable = c19301.result;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = c19301.label;
        if (i2 == 0) {
            AbstractC2425a.m6890b(objBodyNullable);
            HttpClientCall call = httpResponse.getCall();
            C1337dz c1337dzM3701a = fm3.m3701a(byte[].class);
            try {
                mm4VarM3702b = fm3.m3702b(byte[].class);
            } catch (Throwable unused) {
                mm4VarM3702b = null;
            }
            TypeInfo typeInfo = new TypeInfo(c1337dzM3701a, mm4VarM3702b);
            c19301.label = 1;
            objBodyNullable = call.bodyNullable(typeInfo, c19301);
            if (objBodyNullable == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            AbstractC2425a.m6890b(objBodyNullable);
        }
        if (objBodyNullable != null) {
            return (byte[]) objBodyNullable;
        }
        C0522cg.m1954n("null cannot be cast to non-null type kotlin.ByteArray");
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object bodyAsChannel(HttpResponse httpResponse, Continuation<? super ByteReadChannel> continuation) {
        C19311 c19311;
        mm4 mm4VarM3702b;
        if (continuation instanceof C19311) {
            c19311 = (C19311) continuation;
            int i = c19311.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c19311.label = i - Integer.MIN_VALUE;
            } else {
                c19311 = new C19311(continuation);
            }
        } else {
            c19311 = new C19311(continuation);
        }
        Object objBodyNullable = c19311.result;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = c19311.label;
        if (i2 == 0) {
            AbstractC2425a.m6890b(objBodyNullable);
            HttpClientCall call = httpResponse.getCall();
            C1337dz c1337dzM3701a = fm3.m3701a(ByteReadChannel.class);
            try {
                mm4VarM3702b = fm3.m3702b(ByteReadChannel.class);
            } catch (Throwable unused) {
                mm4VarM3702b = null;
            }
            TypeInfo typeInfo = new TypeInfo(c1337dzM3701a, mm4VarM3702b);
            c19311.label = 1;
            objBodyNullable = call.bodyNullable(typeInfo, c19311);
            if (objBodyNullable == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            AbstractC2425a.m6890b(objBodyNullable);
        }
        if (objBodyNullable != null) {
            return (ByteReadChannel) objBodyNullable;
        }
        C0522cg.m1954n("null cannot be cast to non-null type io.ktor.utils.io.ByteReadChannel");
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object bodyAsText(HttpResponse httpResponse, Charset charset, Continuation<? super String> continuation) {
        C19321 c19321;
        mm4 mm4VarM3702b;
        CharsetDecoder charsetDecoder;
        if (continuation instanceof C19321) {
            c19321 = (C19321) continuation;
            int i = c19321.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c19321.label = i - Integer.MIN_VALUE;
            } else {
                c19321 = new C19321(continuation);
            }
        } else {
            c19321 = new C19321(continuation);
        }
        Object objBodyNullable = c19321.result;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = c19321.label;
        if (i2 == 0) {
            AbstractC2425a.m6890b(objBodyNullable);
            Charset charset2 = HttpMessagePropertiesKt.charset(httpResponse);
            if (charset2 != null) {
                charset = charset2;
            }
            CharsetDecoder charsetDecoderNewDecoder = charset.newDecoder();
            HttpClientCall call = httpResponse.getCall();
            C1337dz c1337dzM3701a = fm3.m3701a(i44.class);
            try {
                mm4VarM3702b = fm3.m3702b(i44.class);
            } catch (Throwable unused) {
                mm4VarM3702b = null;
            }
            TypeInfo typeInfo = new TypeInfo(c1337dzM3701a, mm4VarM3702b);
            c19321.L$0 = charsetDecoderNewDecoder;
            c19321.label = 1;
            objBodyNullable = call.bodyNullable(typeInfo, c19321);
            if (objBodyNullable == coroutine_suspended) {
                return coroutine_suspended;
            }
            charsetDecoder = charsetDecoderNewDecoder;
        } else {
            if (i2 != 1) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            charsetDecoder = (CharsetDecoder) c19321.L$0;
            AbstractC2425a.m6890b(objBodyNullable);
        }
        if (objBodyNullable != null) {
            charsetDecoder.getClass();
            return EncodingKt.decode$default(charsetDecoder, (i44) objBodyNullable, 0, 2, null);
        }
        C0522cg.m1954n("null cannot be cast to non-null type kotlinx.io.Source");
        return null;
    }

    public static /* synthetic */ Object bodyAsText$default(HttpResponse httpResponse, Charset charset, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            charset = C2542my.f10865b;
        }
        return bodyAsText(httpResponse, charset, continuation);
    }

    @InternalAPI
    public static final void complete(HttpResponse httpResponse) {
        httpResponse.getClass();
        da0 da0Var = httpResponse.getCoroutineContext().get(xp0.f19105d);
        da0Var.getClass();
        ((h12) ((f40) da0Var)).m4397O();
    }

    public static final ByteReadChannel getContent(HttpResponse httpResponse) {
        httpResponse.getClass();
        return httpResponse.getRawContent();
    }

    public static final HttpRequest getRequest(HttpResponse httpResponse) {
        httpResponse.getClass();
        return httpResponse.getCall().getRequest();
    }

    @InternalAPI
    public static /* synthetic */ void getContent$annotations(HttpResponse httpResponse) {
    }
}
