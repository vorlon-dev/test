package io.ktor.serialization.kotlinx;

import androidx.media3.container.MdtaMetadataEntry;
import androidx.media3.container.NalUnitUtil;
import io.ktor.http.ContentType;
import io.ktor.http.ContentTypesKt;
import io.ktor.http.content.OutgoingContent;
import io.ktor.http.content.TextContent;
import io.ktor.serialization.ContentConverter;
import io.ktor.serialization.JsonConvertException;
import io.ktor.util.reflect.TypeInfo;
import io.ktor.utils.p007io.ByteReadChannel;
import io.ktor.utils.p007io.ByteReadChannelOperationsKt;
import io.ktor.utils.p007io.core.ByteReadPacketKt;
import io.ktor.utils.p007io.core.StringsKt;
import java.nio.charset.Charset;
import java.util.List;
import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p000.C0522cg;
import p000.a34;
import p000.b74;
import p000.f22;
import p000.ff0;
import p000.fx3;
import p000.hg0;
import p000.i44;
import p000.kh0;
import p000.n32;
import p000.oq4;
import p000.r42;
import p000.vz1;
import p000.x21;
import p000.y21;
import p000.z80;
import p000.zw3;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class KotlinxSerializationConverter implements ContentConverter {
    private final List<KotlinxSerializationExtension> extensions;
    private final zw3 format;

    /* JADX INFO: renamed from: io.ktor.serialization.kotlinx.KotlinxSerializationConverter$deserialize$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.ktor.serialization.kotlinx.KotlinxSerializationConverter", m6770f = "KotlinxSerializationConverter.kt", m6771l = {63, MdtaMetadataEntry.TYPE_INDICATOR_INT32}, m6772m = "deserialize")
    public static final class C20071 extends z80 {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C20071(Continuation<? super C20071> continuation) {
            super(continuation);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return KotlinxSerializationConverter.this.deserialize(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.serialization.kotlinx.KotlinxSerializationConverter$serialize$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.ktor.serialization.kotlinx.KotlinxSerializationConverter", m6770f = "KotlinxSerializationConverter.kt", m6771l = {NalUnitUtil.H265_NAL_UNIT_TYPE_UNSPECIFIED}, m6772m = "serialize")
    public static final class C20091 extends z80 {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public C20091(Continuation<? super C20091> continuation) {
            super(continuation);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return KotlinxSerializationConverter.this.serialize(null, null, null, null, this);
        }
    }

    public KotlinxSerializationConverter(zw3 zw3Var) {
        zw3Var.getClass();
        this.format = zw3Var;
        this.extensions = ExtensionsKt.extensions(zw3Var);
        if (zw3Var instanceof b74) {
            return;
        }
        a34.m136i(zw3Var, " is not supported.", "Only binary and string formats are supported, ");
        throw null;
    }

    private final OutgoingContent.ByteArrayContent serializeContent(r42 r42Var, zw3 zw3Var, Object obj, ContentType contentType, Charset charset) {
        if (!(zw3Var instanceof b74)) {
            ff0.m3611f(zw3Var, "Unsupported format ");
            return null;
        }
        r42Var.getClass();
        return new TextContent(((f22) ((b74) zw3Var)).m3517b(r42Var, obj), ContentTypesKt.withCharsetIfNeeded(contentType, charset), null, 4, null);
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00a7 A[Catch: all -> 0x00d4, TryCatch #0 {all -> 0x00d4, blocks: (B:30:0x00a1, B:32:0x00a7, B:34:0x00b7, B:35:0x00d3), top: B:39:0x00a1 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x00b7 A[Catch: all -> 0x00d4, TryCatch #0 {all -> 0x00d4, blocks: (B:30:0x00a1, B:32:0x00a7, B:34:0x00b7, B:35:0x00d3), top: B:39:0x00a1 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Instruction removed from duplicated block: B:34:0x00b7, please report this as an issue */
    @Override // io.ktor.serialization.ContentConverter
    public Object deserialize(final Charset charset, final TypeInfo typeInfo, final ByteReadChannel byteReadChannel, Continuation<Object> continuation) throws Throwable {
        C20071 c20071;
        Charset charset2;
        r42 r42Var;
        i44 i44Var;
        zw3 zw3Var;
        if (continuation instanceof C20071) {
            c20071 = (C20071) continuation;
            int i = c20071.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c20071.label = i - Integer.MIN_VALUE;
            } else {
                c20071 = new C20071(continuation);
            }
        } else {
            c20071 = new C20071(continuation);
        }
        Object objM8601k = c20071.result;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = c20071.label;
        if (i2 == 0) {
            AbstractC2425a.m6890b(objM8601k);
            final hg0 hg0Var = new hg0(this.extensions, 1);
            x21 x21Var = new x21() { // from class: io.ktor.serialization.kotlinx.KotlinxSerializationConverter$deserialize$$inlined$map$1

                /* JADX INFO: renamed from: io.ktor.serialization.kotlinx.KotlinxSerializationConverter$deserialize$$inlined$map$1$2 */
                /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
                public static final class C20062<T> implements y21 {
                    final /* synthetic */ Charset $charset$inlined;
                    final /* synthetic */ ByteReadChannel $content$inlined;
                    final /* synthetic */ y21 $this_unsafeFlow;
                    final /* synthetic */ TypeInfo $typeInfo$inlined;

                    /* JADX INFO: renamed from: io.ktor.serialization.kotlinx.KotlinxSerializationConverter$deserialize$$inlined$map$1$2$1, reason: invalid class name */
                    @kh0(m6769c = "io.ktor.serialization.kotlinx.KotlinxSerializationConverter$deserialize$$inlined$map$1$2", m6770f = "KotlinxSerializationConverter.kt", m6771l = {51, 50}, m6772m = "emit")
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
                            return C20062.this.emit(null, this);
                        }
                    }

                    public C20062(y21 y21Var, Charset charset, TypeInfo typeInfo, ByteReadChannel byteReadChannel) {
                        this.$this_unsafeFlow = y21Var;
                        this.$charset$inlined = charset;
                        this.$typeInfo$inlined = typeInfo;
                        this.$content$inlined = byteReadChannel;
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
                            boolean r0 = r10 instanceof io.ktor.serialization.kotlinx.KotlinxSerializationConverter$deserialize$$inlined$map$1.C20062.AnonymousClass1
                            if (r0 == 0) goto L13
                            r0 = r10
                            io.ktor.serialization.kotlinx.KotlinxSerializationConverter$deserialize$$inlined$map$1$2$1 r0 = (io.ktor.serialization.kotlinx.KotlinxSerializationConverter$deserialize$$inlined$map$1.C20062.AnonymousClass1) r0
                            int r1 = r0.label
                            r2 = -2147483648(0xffffffff80000000, float:-0.0)
                            r3 = r1 & r2
                            if (r3 == 0) goto L13
                            int r1 = r1 - r2
                            r0.label = r1
                            goto L18
                        L13:
                            io.ktor.serialization.kotlinx.KotlinxSerializationConverter$deserialize$$inlined$map$1$2$1 r0 = new io.ktor.serialization.kotlinx.KotlinxSerializationConverter$deserialize$$inlined$map$1$2$1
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
                            io.ktor.serialization.kotlinx.KotlinxSerializationExtension r9 = (io.ktor.serialization.kotlinx.KotlinxSerializationExtension) r9
                            java.nio.charset.Charset r2 = r8.$charset$inlined
                            io.ktor.util.reflect.TypeInfo r6 = r8.$typeInfo$inlined
                            io.ktor.utils.io.ByteReadChannel r8 = r8.$content$inlined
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
                        throw new UnsupportedOperationException("Method not decompiled: io.ktor.serialization.kotlinx.KotlinxSerializationConverter$deserialize$$inlined$map$1.C20062.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                    }
                }

                @Override // p000.x21
                public Object collect(y21 y21Var, Continuation continuation2) {
                    Object objCollect = hg0Var.collect(new C20062(y21Var, charset, typeInfo, byteReadChannel), continuation2);
                    return objCollect == vz1.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
                }
            };
            KotlinxSerializationConverter$deserialize$fromExtension$2 kotlinxSerializationConverter$deserialize$fromExtension$2 = new KotlinxSerializationConverter$deserialize$fromExtension$2(byteReadChannel, null);
            c20071.L$0 = charset;
            c20071.L$1 = typeInfo;
            c20071.L$2 = byteReadChannel;
            c20071.label = 1;
            objM8601k = oq4.m8601k(x21Var, kotlinxSerializationConverter$deserialize$fromExtension$2, c20071);
            if (objM8601k != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i2 == 1) {
            byteReadChannel = (ByteReadChannel) c20071.L$2;
            typeInfo = (TypeInfo) c20071.L$1;
            charset = (Charset) c20071.L$0;
            AbstractC2425a.m6890b(objM8601k);
        } else {
            if (i2 != 2) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            r42Var = (r42) c20071.L$1;
            charset2 = (Charset) c20071.L$0;
            AbstractC2425a.m6890b(objM8601k);
        }
        i44Var = (i44) objM8601k;
        try {
            zw3Var = this.format;
            if (zw3Var instanceof b74) {
                return ((f22) ((b74) zw3Var)).m3516a(r42Var, StringsKt.readText$default(i44Var, charset2, 0, 2, null));
            }
            ByteReadPacketKt.discard$default(i44Var, 0L, 1, null);
            throw new IllegalStateException(("Unsupported format " + this.format).toString());
        } catch (Throwable th) {
            throw new JsonConvertException(n32.m7638n(th, new StringBuilder("Illegal input: ")), th);
        }
        if (!this.extensions.isEmpty() && (objM8601k != null || byteReadChannel.isClosedForRead())) {
            return objM8601k;
        }
        r42 r42VarSerializerForTypeInfo = SerializerLookupKt.serializerForTypeInfo(((f22) this.format).f4745b, typeInfo);
        c20071.L$0 = charset;
        c20071.L$1 = r42VarSerializerForTypeInfo;
        c20071.L$2 = null;
        c20071.label = 2;
        objM8601k = ByteReadChannelOperationsKt.readRemaining(byteReadChannel, c20071);
        if (objM8601k != coroutine_suspended) {
            charset2 = charset;
            r42Var = r42VarSerializerForTypeInfo;
            i44Var = (i44) objM8601k;
            zw3Var = this.format;
            if (zw3Var instanceof b74) {
                return ((f22) ((b74) zw3Var)).m3516a(r42Var, StringsKt.readText$default(i44Var, charset2, 0, 2, null));
            }
            ByteReadPacketKt.discard$default(i44Var, 0L, 1, null);
            throw new IllegalStateException(("Unsupported format " + this.format).toString());
        }
        return coroutine_suspended;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    @Override // io.ktor.serialization.ContentConverter
    public Object serialize(final ContentType contentType, final Charset charset, final TypeInfo typeInfo, final Object obj, Continuation<? super OutgoingContent> continuation) {
        C20091 c20091;
        ContentType contentType2;
        Charset charset2;
        TypeInfo typeInfo2;
        Object obj2;
        r42 r42VarGuessSerializer;
        if (continuation instanceof C20091) {
            c20091 = (C20091) continuation;
            int i = c20091.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c20091.label = i - Integer.MIN_VALUE;
            } else {
                c20091 = new C20091(continuation);
            }
        } else {
            c20091 = new C20091(continuation);
        }
        Object objM8601k = c20091.result;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = c20091.label;
        if (i2 == 0) {
            AbstractC2425a.m6890b(objM8601k);
            final hg0 hg0Var = new hg0(this.extensions, 1);
            x21 x21Var = new x21() { // from class: io.ktor.serialization.kotlinx.KotlinxSerializationConverter$serialize$$inlined$map$1

                /* JADX INFO: renamed from: io.ktor.serialization.kotlinx.KotlinxSerializationConverter$serialize$$inlined$map$1$2 */
                /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
                public static final class C20082<T> implements y21 {
                    final /* synthetic */ Charset $charset$inlined;
                    final /* synthetic */ ContentType $contentType$inlined;
                    final /* synthetic */ y21 $this_unsafeFlow;
                    final /* synthetic */ TypeInfo $typeInfo$inlined;
                    final /* synthetic */ Object $value$inlined;

                    /* JADX INFO: renamed from: io.ktor.serialization.kotlinx.KotlinxSerializationConverter$serialize$$inlined$map$1$2$1, reason: invalid class name */
                    @kh0(m6769c = "io.ktor.serialization.kotlinx.KotlinxSerializationConverter$serialize$$inlined$map$1$2", m6770f = "KotlinxSerializationConverter.kt", m6771l = {51, 50}, m6772m = "emit")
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
                            return C20082.this.emit(null, this);
                        }
                    }

                    public C20082(y21 y21Var, ContentType contentType, Charset charset, TypeInfo typeInfo, Object obj) {
                        this.$this_unsafeFlow = y21Var;
                        this.$contentType$inlined = contentType;
                        this.$charset$inlined = charset;
                        this.$typeInfo$inlined = typeInfo;
                        this.$value$inlined = obj;
                    }

                    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
                    /* JADX WARN: Code restructure failed: missing block: B:22:0x0064, code lost:
                    
                        if (r10.emit(r12, r6) == r0) goto L23;
                     */
                    @Override // p000.y21
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final java.lang.Object emit(java.lang.Object r11, kotlin.coroutines.Continuation r12) {
                        /*
                            r10 = this;
                            boolean r0 = r12 instanceof io.ktor.serialization.kotlinx.KotlinxSerializationConverter$serialize$$inlined$map$1.C20082.AnonymousClass1
                            if (r0 == 0) goto L14
                            r0 = r12
                            io.ktor.serialization.kotlinx.KotlinxSerializationConverter$serialize$$inlined$map$1$2$1 r0 = (io.ktor.serialization.kotlinx.KotlinxSerializationConverter$serialize$$inlined$map$1.C20082.AnonymousClass1) r0
                            int r1 = r0.label
                            r2 = -2147483648(0xffffffff80000000, float:-0.0)
                            r3 = r1 & r2
                            if (r3 == 0) goto L14
                            int r1 = r1 - r2
                            r0.label = r1
                        L12:
                            r6 = r0
                            goto L1a
                        L14:
                            io.ktor.serialization.kotlinx.KotlinxSerializationConverter$serialize$$inlined$map$1$2$1 r0 = new io.ktor.serialization.kotlinx.KotlinxSerializationConverter$serialize$$inlined$map$1$2$1
                            r0.<init>(r12)
                            goto L12
                        L1a:
                            java.lang.Object r12 = r6.result
                            java.lang.Object r0 = p000.vz1.getCOROUTINE_SUSPENDED()
                            int r1 = r6.label
                            r7 = 0
                            r8 = 2
                            r2 = 1
                            if (r1 == 0) goto L3d
                            if (r1 == r2) goto L35
                            if (r1 != r8) goto L2f
                            kotlin.AbstractC2425a.m6890b(r12)
                            goto L67
                        L2f:
                            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
                            p000.C0522cg.m1953m(r10)
                            return r7
                        L35:
                            java.lang.Object r10 = r6.L$0
                            y21 r10 = (p000.y21) r10
                            kotlin.AbstractC2425a.m6890b(r12)
                            goto L5c
                        L3d:
                            kotlin.AbstractC2425a.m6890b(r12)
                            y21 r12 = r10.$this_unsafeFlow
                            r1 = r11
                            io.ktor.serialization.kotlinx.KotlinxSerializationExtension r1 = (io.ktor.serialization.kotlinx.KotlinxSerializationExtension) r1
                            r11 = r2
                            io.ktor.http.ContentType r2 = r10.$contentType$inlined
                            java.nio.charset.Charset r3 = r10.$charset$inlined
                            io.ktor.util.reflect.TypeInfo r4 = r10.$typeInfo$inlined
                            java.lang.Object r5 = r10.$value$inlined
                            r6.L$0 = r12
                            r6.label = r11
                            java.lang.Object r10 = r1.serialize(r2, r3, r4, r5, r6)
                            if (r10 != r0) goto L59
                            goto L66
                        L59:
                            r9 = r12
                            r12 = r10
                            r10 = r9
                        L5c:
                            r6.L$0 = r7
                            r6.label = r8
                            java.lang.Object r10 = r10.emit(r12, r6)
                            if (r10 != r0) goto L67
                        L66:
                            return r0
                        L67:
                            kotlin.Unit r10 = kotlin.Unit.INSTANCE
                            return r10
                        */
                        throw new UnsupportedOperationException("Method not decompiled: io.ktor.serialization.kotlinx.KotlinxSerializationConverter$serialize$$inlined$map$1.C20082.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                    }
                }

                @Override // p000.x21
                public Object collect(y21 y21Var, Continuation continuation2) {
                    Object objCollect = hg0Var.collect(new C20082(y21Var, contentType, charset, typeInfo, obj), continuation2);
                    return objCollect == vz1.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
                }
            };
            KotlinxSerializationConverter$serialize$fromExtension$2 kotlinxSerializationConverter$serialize$fromExtension$2 = new KotlinxSerializationConverter$serialize$fromExtension$2(null);
            c20091.L$0 = contentType;
            c20091.L$1 = charset;
            c20091.L$2 = typeInfo;
            c20091.L$3 = obj;
            c20091.label = 1;
            objM8601k = oq4.m8601k(x21Var, kotlinxSerializationConverter$serialize$fromExtension$2, c20091);
            if (objM8601k == coroutine_suspended) {
                return coroutine_suspended;
            }
            contentType2 = contentType;
            charset2 = charset;
            typeInfo2 = typeInfo;
            obj2 = obj;
        } else {
            if (i2 != 1) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            Object obj3 = c20091.L$3;
            TypeInfo typeInfo3 = (TypeInfo) c20091.L$2;
            Charset charset3 = (Charset) c20091.L$1;
            ContentType contentType3 = (ContentType) c20091.L$0;
            AbstractC2425a.m6890b(objM8601k);
            obj2 = obj3;
            typeInfo2 = typeInfo3;
            contentType2 = contentType3;
            charset2 = charset3;
        }
        OutgoingContent outgoingContent = (OutgoingContent) objM8601k;
        if (outgoingContent != null) {
            return outgoingContent;
        }
        try {
            r42VarGuessSerializer = SerializerLookupKt.serializerForTypeInfo(((f22) this.format).f4745b, typeInfo2);
        } catch (fx3 unused) {
            r42VarGuessSerializer = SerializerLookupKt.guessSerializer(obj2, ((f22) this.format).f4745b);
        }
        return serializeContent(r42VarGuessSerializer, this.format, obj2, contentType2, charset2);
    }
}
