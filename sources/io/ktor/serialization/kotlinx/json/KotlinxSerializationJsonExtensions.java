package io.ktor.serialization.kotlinx.json;

import androidx.media3.extractor.p003ts.TsExtractor;
import io.ktor.http.ContentType;
import io.ktor.http.ContentTypesKt;
import io.ktor.http.content.ChannelWriterContent;
import io.ktor.http.content.OutgoingContent;
import io.ktor.serialization.JsonConvertException;
import io.ktor.serialization.kotlinx.KotlinxSerializationExtension;
import io.ktor.serialization.kotlinx.SerializerLookupKt;
import io.ktor.util.reflect.TypeInfo;
import io.ktor.utils.p007io.ByteReadChannel;
import io.ktor.utils.p007io.ByteWriteChannel;
import java.nio.charset.Charset;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p000.C0522cg;
import p000.C2542my;
import p000.ba1;
import p000.f22;
import p000.fm3;
import p000.kh0;
import p000.n32;
import p000.nz1;
import p000.pa4;
import p000.qw3;
import p000.r42;
import p000.vz1;
import p000.x21;
import p000.z80;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class KotlinxSerializationJsonExtensions implements KotlinxSerializationExtension {
    private final f22 format;
    private final Map<Charset, JsonArraySymbols> jsonArraySymbolsMap;

    /* JADX INFO: renamed from: io.ktor.serialization.kotlinx.json.KotlinxSerializationJsonExtensions$deserialize$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.ktor.serialization.kotlinx.json.KotlinxSerializationJsonExtensions", m6770f = "KotlinxSerializationJsonExtensions.kt", m6771l = {66}, m6772m = "deserialize")
    public static final class C20131 extends z80 {
        int label;
        /* synthetic */ Object result;

        public C20131(Continuation<? super C20131> continuation) {
            super(continuation);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return KotlinxSerializationJsonExtensions.this.deserialize(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.serialization.kotlinx.json.KotlinxSerializationJsonExtensions$serialize$2 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.ktor.serialization.kotlinx.json.KotlinxSerializationJsonExtensions$serialize$2", m6770f = "KotlinxSerializationJsonExtensions.kt", m6771l = {51}, m6772m = "invokeSuspend")
    public static final class C20152 extends pa4 implements ba1 {
        final /* synthetic */ Charset $charset;
        final /* synthetic */ r42 $serializer;
        final /* synthetic */ Object $value;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C20152(Object obj, r42 r42Var, Charset charset, Continuation<? super C20152> continuation) {
            super(2, continuation);
            this.$value = obj;
            this.$serializer = r42Var;
            this.$charset = charset;
        }

        @Override // p000.AbstractC2620on
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C20152 c20152 = KotlinxSerializationJsonExtensions.this.new C20152(this.$value, this.$serializer, this.$charset, continuation);
            c20152.L$0 = obj;
            return c20152;
        }

        @Override // p000.ba1
        public final Object invoke(ByteWriteChannel byteWriteChannel, Continuation<? super Unit> continuation) {
            return ((C20152) create(byteWriteChannel, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                AbstractC2425a.m6890b(obj);
                ByteWriteChannel byteWriteChannel = (ByteWriteChannel) this.L$0;
                KotlinxSerializationJsonExtensions kotlinxSerializationJsonExtensions = KotlinxSerializationJsonExtensions.this;
                Object obj2 = this.$value;
                obj2.getClass();
                r42 r42Var = this.$serializer;
                r42Var.getClass();
                Charset charset = this.$charset;
                this.label = 1;
                if (kotlinxSerializationJsonExtensions.serialize((x21) obj2, r42Var, charset, byteWriteChannel, this) == coroutine_suspended) {
                    return coroutine_suspended;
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

    /* JADX INFO: renamed from: io.ktor.serialization.kotlinx.json.KotlinxSerializationJsonExtensions$serialize$3 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.ktor.serialization.kotlinx.json.KotlinxSerializationJsonExtensions", m6770f = "KotlinxSerializationJsonExtensions.kt", m6771l = {80, 120, TsExtractor.TS_STREAM_TYPE_DVBSUBS}, m6772m = "serialize")
    public static final class C20163<T> extends z80 {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        public C20163(Continuation<? super C20163> continuation) {
            super(continuation);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return KotlinxSerializationJsonExtensions.this.serialize((x21) null, (r42) null, (Charset) null, (ByteWriteChannel) null, this);
        }
    }

    public KotlinxSerializationJsonExtensions(f22 f22Var) {
        f22Var.getClass();
        this.format = f22Var;
        this.jsonArraySymbolsMap = new LinkedHashMap();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00d9, code lost:
    
        if (io.ktor.utils.p007io.ByteWriteChannelOperationsKt.writeFully$default(r3, r4, 0, 0, r8, 6, null) == r11) goto L32;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final <T> java.lang.Object serialize(p000.x21 r17, p000.r42 r18, java.nio.charset.Charset r19, io.ktor.utils.p007io.ByteWriteChannel r20, kotlin.coroutines.Continuation<? super kotlin.Unit> r21) {
        /*
            Method dump skipped, instruction units count: 223
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.serialization.kotlinx.json.KotlinxSerializationJsonExtensions.serialize(x21, r42, java.nio.charset.Charset, io.ktor.utils.io.ByteWriteChannel, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // io.ktor.serialization.kotlinx.KotlinxSerializationExtension
    public Object deserialize(Charset charset, TypeInfo typeInfo, ByteReadChannel byteReadChannel, Continuation<Object> continuation) throws JsonConvertException {
        C20131 c20131;
        if (continuation instanceof C20131) {
            c20131 = (C20131) continuation;
            int i = c20131.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c20131.label = i - Integer.MIN_VALUE;
            } else {
                c20131 = new C20131(continuation);
            }
        } else {
            c20131 = new C20131(continuation);
        }
        Object obj = c20131.result;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = c20131.label;
        try {
            if (i2 != 0) {
                if (i2 == 1) {
                    AbstractC2425a.m6890b(obj);
                    return obj;
                }
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            AbstractC2425a.m6890b(obj);
            if (!nz1.m7903b(charset, C2542my.f10865b) || !nz1.m7903b(typeInfo.getType(), fm3.m3701a(qw3.class))) {
                return null;
            }
            f22 f22Var = this.format;
            c20131.label = 1;
            Object objDeserializeSequence = JsonExtensionsJvmKt.deserializeSequence(f22Var, byteReadChannel, typeInfo, c20131);
            return objDeserializeSequence == coroutine_suspended ? coroutine_suspended : objDeserializeSequence;
        } catch (Throwable th) {
            throw new JsonConvertException(n32.m7638n(th, new StringBuilder("Illegal input: ")), th);
        }
    }

    @Override // io.ktor.serialization.kotlinx.KotlinxSerializationExtension
    public Object serialize(ContentType contentType, Charset charset, TypeInfo typeInfo, Object obj, Continuation<? super OutgoingContent> continuation) {
        if (!nz1.m7903b(charset, C2542my.f10865b) || !nz1.m7903b(typeInfo.getType(), fm3.m3701a(x21.class))) {
            return null;
        }
        return new ChannelWriterContent(new C20152(obj, SerializerLookupKt.serializerForTypeInfo(this.format.f4745b, KotlinxSerializationJsonExtensionsKt.argumentTypeInfo(typeInfo)), charset, null), ContentTypesKt.withCharsetIfNeeded(contentType, charset), null, null, 12, null);
    }
}
