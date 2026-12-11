package io.ktor.serialization;

import androidx.webkit.ProxyConfig;
import io.ktor.http.HeaderValue;
import io.ktor.http.Headers;
import io.ktor.http.HttpHeaderValueParserKt;
import io.ktor.http.HttpHeaders;
import io.ktor.http.content.NullBody;
import io.ktor.util.reflect.TypeInfo;
import io.ktor.utils.p007io.ByteReadChannel;
import io.ktor.utils.p007io.InternalAPI;
import io.ktor.utils.p007io.charsets.CharsetJVMKt;
import java.nio.charset.Charset;
import java.util.Iterator;
import java.util.List;
import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p000.C0522cg;
import p000.C2542my;
import p000.hg0;
import p000.kh0;
import p000.nz1;
import p000.oq4;
import p000.s42;
import p000.vz1;
import p000.x21;
import p000.y21;
import p000.z80;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ContentConverterKt {

    /* JADX INFO: renamed from: io.ktor.serialization.ContentConverterKt$deserialize$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.ktor.serialization.ContentConverterKt", m6770f = "ContentConverter.kt", m6771l = {113}, m6772m = "deserialize")
    public static final class C20051 extends z80 {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C20051(Continuation<? super C20051> continuation) {
            super(continuation);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ContentConverterKt.deserialize(null, null, null, null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @InternalAPI
    public static final Object deserialize(List<? extends ContentConverter> list, final ByteReadChannel byteReadChannel, final TypeInfo typeInfo, final Charset charset, Continuation<Object> continuation) {
        C20051 c20051;
        if (continuation instanceof C20051) {
            c20051 = (C20051) continuation;
            int i = c20051.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c20051.label = i - Integer.MIN_VALUE;
            } else {
                c20051 = new C20051(continuation);
            }
        } else {
            c20051 = new C20051(continuation);
        }
        Object objM8601k = c20051.result;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = c20051.label;
        if (i2 == 0) {
            AbstractC2425a.m6890b(objM8601k);
            final hg0 hg0Var = new hg0(list, 1);
            x21 x21Var = new x21() { // from class: io.ktor.serialization.ContentConverterKt$deserialize$$inlined$map$1

                /* JADX INFO: renamed from: io.ktor.serialization.ContentConverterKt$deserialize$$inlined$map$1$2 */
                /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
                public static final class C20042<T> implements y21 {
                    final /* synthetic */ ByteReadChannel $body$inlined;
                    final /* synthetic */ Charset $charset$inlined;
                    final /* synthetic */ y21 $this_unsafeFlow;
                    final /* synthetic */ TypeInfo $typeInfo$inlined;

                    /* JADX INFO: renamed from: io.ktor.serialization.ContentConverterKt$deserialize$$inlined$map$1$2$1, reason: invalid class name */
                    @kh0(m6769c = "io.ktor.serialization.ContentConverterKt$deserialize$$inlined$map$1$2", m6770f = "ContentConverter.kt", m6771l = {51, 50}, m6772m = "emit")
                    public static final class AnonymousClass1 extends z80 {
                        Object L$0;
                        int label;
                        /* synthetic */ Object result;

                        public AnonymousClass1(Continuation continuation) {
                            super(continuation);
                        }

                        @Override // p000.AbstractC2620on
                        public final Object invokeSuspend(Object obj) {
                            this.result = obj;
                            this.label |= Integer.MIN_VALUE;
                            return C20042.this.emit(null, this);
                        }
                    }

                    public C20042(y21 y21Var, Charset charset, TypeInfo typeInfo, ByteReadChannel byteReadChannel) {
                        this.$this_unsafeFlow = y21Var;
                        this.$charset$inlined = charset;
                        this.$typeInfo$inlined = typeInfo;
                        this.$body$inlined = byteReadChannel;
                    }

                    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                    /* JADX WARN: Code restructure failed: missing block: B:21:0x005e, code lost:
                    
                        if (r8.emit(r10, r0) == r1) goto L22;
                     */
                    @Override // p000.y21
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final java.lang.Object emit(java.lang.Object r9, kotlin.coroutines.Continuation r10) {
                        /*
                            r8 = this;
                            boolean r0 = r10 instanceof io.ktor.serialization.ContentConverterKt$deserialize$$inlined$map$1.C20042.AnonymousClass1
                            if (r0 == 0) goto L13
                            r0 = r10
                            io.ktor.serialization.ContentConverterKt$deserialize$$inlined$map$1$2$1 r0 = (io.ktor.serialization.ContentConverterKt$deserialize$$inlined$map$1.C20042.AnonymousClass1) r0
                            int r1 = r0.label
                            r2 = -2147483648(0xffffffff80000000, float:-0.0)
                            r3 = r1 & r2
                            if (r3 == 0) goto L13
                            int r1 = r1 - r2
                            r0.label = r1
                            goto L18
                        L13:
                            io.ktor.serialization.ContentConverterKt$deserialize$$inlined$map$1$2$1 r0 = new io.ktor.serialization.ContentConverterKt$deserialize$$inlined$map$1$2$1
                            r0.<init>(r10)
                        L18:
                            java.lang.Object r10 = r0.result
                            java.lang.Object r1 = p000.vz1.getCOROUTINE_SUSPENDED()
                            int r2 = r0.label
                            r3 = 0
                            r4 = 2
                            r5 = 1
                            if (r2 == 0) goto L3b
                            if (r2 == r5) goto L33
                            if (r2 != r4) goto L2d
                            kotlin.AbstractC2425a.m6890b(r10)
                            goto L61
                        L2d:
                            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                            p000.C0522cg.m1953m(r8)
                            return r3
                        L33:
                            java.lang.Object r8 = r0.L$0
                            y21 r8 = (p000.y21) r8
                            kotlin.AbstractC2425a.m6890b(r10)
                            goto L56
                        L3b:
                            kotlin.AbstractC2425a.m6890b(r10)
                            y21 r10 = r8.$this_unsafeFlow
                            io.ktor.serialization.ContentConverter r9 = (io.ktor.serialization.ContentConverter) r9
                            java.nio.charset.Charset r2 = r8.$charset$inlined
                            io.ktor.util.reflect.TypeInfo r6 = r8.$typeInfo$inlined
                            io.ktor.utils.io.ByteReadChannel r8 = r8.$body$inlined
                            r0.L$0 = r10
                            r0.label = r5
                            java.lang.Object r8 = r9.deserialize(r2, r6, r8, r0)
                            if (r8 != r1) goto L53
                            goto L60
                        L53:
                            r7 = r10
                            r10 = r8
                            r8 = r7
                        L56:
                            r0.L$0 = r3
                            r0.label = r4
                            java.lang.Object r8 = r8.emit(r10, r0)
                            if (r8 != r1) goto L61
                        L60:
                            return r1
                        L61:
                            kotlin.Unit r8 = kotlin.Unit.INSTANCE
                            return r8
                        */
                        throw new UnsupportedOperationException("Method not decompiled: io.ktor.serialization.ContentConverterKt$deserialize$$inlined$map$1.C20042.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                    }
                }

                @Override // p000.x21
                public Object collect(y21 y21Var, Continuation continuation2) {
                    Object objCollect = hg0Var.collect(new C20042(y21Var, charset, typeInfo, byteReadChannel), continuation2);
                    return objCollect == vz1.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
                }
            };
            ContentConverterKt$deserialize$result$2 contentConverterKt$deserialize$result$2 = new ContentConverterKt$deserialize$result$2(byteReadChannel, null);
            c20051.L$0 = byteReadChannel;
            c20051.L$1 = typeInfo;
            c20051.label = 1;
            objM8601k = oq4.m8601k(x21Var, contentConverterKt$deserialize$result$2, c20051);
            if (objM8601k == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            typeInfo = (TypeInfo) c20051.L$1;
            byteReadChannel = (ByteReadChannel) c20051.L$0;
            AbstractC2425a.m6890b(objM8601k);
        }
        if (objM8601k != null) {
            return objM8601k;
        }
        if (!byteReadChannel.isClosedForRead()) {
            return byteReadChannel;
        }
        s42 kotlinType = typeInfo.getKotlinType();
        if (kotlinType != null && kotlinType.mo7533a()) {
            return NullBody.INSTANCE;
        }
        throw new ContentConvertException("No suitable converter found for " + typeInfo, null, 2, null);
    }

    public static final Charset suitableCharset(Headers headers, Charset charset) {
        headers.getClass();
        charset.getClass();
        Charset charsetSuitableCharsetOrNull = suitableCharsetOrNull(headers, charset);
        return charsetSuitableCharsetOrNull == null ? charset : charsetSuitableCharsetOrNull;
    }

    public static /* synthetic */ Charset suitableCharset$default(Headers headers, Charset charset, int i, Object obj) {
        if ((i & 1) != 0) {
            charset = C2542my.f10865b;
        }
        return suitableCharset(headers, charset);
    }

    public static final Charset suitableCharsetOrNull(Headers headers, Charset charset) {
        headers.getClass();
        charset.getClass();
        Iterator<HeaderValue> it = HttpHeaderValueParserKt.parseAndSortHeader(headers.get(HttpHeaders.INSTANCE.getAcceptCharset())).iterator();
        while (it.hasNext()) {
            String strComponent1 = it.next().component1();
            if (nz1.m7903b(strComponent1, ProxyConfig.MATCH_ALL_SCHEMES)) {
                return charset;
            }
            C2542my c2542my = C2542my.f10864a;
            if (CharsetJVMKt.isSupported(c2542my, strComponent1)) {
                return CharsetJVMKt.forName(c2542my, strComponent1);
            }
        }
        return null;
    }

    public static /* synthetic */ Charset suitableCharsetOrNull$default(Headers headers, Charset charset, int i, Object obj) {
        if ((i & 1) != 0) {
            charset = C2542my.f10865b;
        }
        return suitableCharsetOrNull(headers, charset);
    }
}
