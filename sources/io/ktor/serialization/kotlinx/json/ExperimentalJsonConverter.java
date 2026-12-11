package io.ktor.serialization.kotlinx.json;

import io.ktor.http.ContentType;
import io.ktor.http.content.ChannelWriterContent;
import io.ktor.http.content.OutgoingContent;
import io.ktor.serialization.ContentConverter;
import io.ktor.serialization.JsonConvertException;
import io.ktor.serialization.kotlinx.SerializerLookupKt;
import io.ktor.util.reflect.TypeInfo;
import io.ktor.utils.p007io.ByteReadChannel;
import io.ktor.utils.p007io.ByteReadChannelOperationsKt;
import io.ktor.utils.p007io.ByteWriteChannel;
import io.ktor.utils.p007io.core.ByteReadPacketKt;
import java.nio.charset.Charset;
import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p000.AbstractC3062yw;
import p000.C0522cg;
import p000.C2757rs;
import p000.ba1;
import p000.f22;
import p000.fx3;
import p000.gr3;
import p000.i15;
import p000.i44;
import p000.kh0;
import p000.n32;
import p000.pa4;
import p000.r42;
import p000.vz1;
import p000.z80;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ExperimentalJsonConverter implements ContentConverter {
    private final f22 format;

    /* JADX INFO: renamed from: io.ktor.serialization.kotlinx.json.ExperimentalJsonConverter$deserialize$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.ktor.serialization.kotlinx.json.ExperimentalJsonConverter", m6770f = "ExperimentalJsonConverter.kt", m6771l = {51}, m6772m = "deserialize")
    public static final class C20101 extends z80 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C20101(Continuation<? super C20101> continuation) {
            super(continuation);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ExperimentalJsonConverter.this.deserialize(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.serialization.kotlinx.json.ExperimentalJsonConverter$serialize$2 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.ktor.serialization.kotlinx.json.ExperimentalJsonConverter$serialize$2", m6770f = "ExperimentalJsonConverter.kt", m6771l = {}, m6772m = "invokeSuspend")
    public static final class C20112 extends pa4 implements ba1 {
        final /* synthetic */ C2757rs $buffer;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C20112(C2757rs c2757rs, Continuation<? super C20112> continuation) {
            super(2, continuation);
            this.$buffer = c2757rs;
        }

        @Override // p000.AbstractC2620on
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C20112 c20112 = new C20112(this.$buffer, continuation);
            c20112.L$0 = obj;
            return c20112;
        }

        @Override // p000.ba1
        public final Object invoke(ByteWriteChannel byteWriteChannel, Continuation<? super Unit> continuation) {
            return ((C20112) create(byteWriteChannel, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            vz1.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            AbstractC2425a.m6890b(obj);
            ((ByteWriteChannel) this.L$0).getWriteBuffer().mo7530r(this.$buffer);
            return Unit.INSTANCE;
        }
    }

    public ExperimentalJsonConverter(f22 f22Var) {
        f22Var.getClass();
        this.format = f22Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // io.ktor.serialization.ContentConverter
    public Object deserialize(Charset charset, TypeInfo typeInfo, ByteReadChannel byteReadChannel, Continuation<Object> continuation) throws Throwable {
        C20101 c20101;
        r42 r42Var;
        if (continuation instanceof C20101) {
            c20101 = (C20101) continuation;
            int i = c20101.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c20101.label = i - Integer.MIN_VALUE;
            } else {
                c20101 = new C20101(continuation);
            }
        } else {
            c20101 = new C20101(continuation);
        }
        Object remaining = c20101.result;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = c20101.label;
        if (i2 == 0) {
            AbstractC2425a.m6890b(remaining);
            r42 r42VarSerializerForTypeInfo = SerializerLookupKt.serializerForTypeInfo(this.format.f4745b, typeInfo);
            c20101.L$0 = r42VarSerializerForTypeInfo;
            c20101.label = 1;
            remaining = ByteReadChannelOperationsKt.readRemaining(byteReadChannel, c20101);
            if (remaining == coroutine_suspended) {
                return coroutine_suspended;
            }
            r42Var = r42VarSerializerForTypeInfo;
        } else {
            if (i2 != 1) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            r42Var = (r42) c20101.L$0;
            AbstractC2425a.m6890b(remaining);
        }
        try {
            return i15.m4779j(this.format, r42Var, (i44) remaining);
        } catch (Throwable th) {
            throw new JsonConvertException(n32.m7638n(th, new StringBuilder("Illegal input: ")), th);
        }
    }

    @Override // io.ktor.serialization.ContentConverter
    public Object serialize(ContentType contentType, Charset charset, TypeInfo typeInfo, Object obj, Continuation<? super OutgoingContent> continuation) {
        r42 r42VarGuessSerializer;
        try {
            r42VarGuessSerializer = SerializerLookupKt.serializerForTypeInfo(this.format.f4745b, typeInfo);
        } catch (fx3 unused) {
            r42VarGuessSerializer = SerializerLookupKt.guessSerializer(obj, this.format.f4745b);
        }
        C2757rs c2757rs = new C2757rs();
        f22 f22Var = this.format;
        r42VarGuessSerializer.getClass();
        f22Var.getClass();
        AbstractC3062yw.m11777f(f22Var, new gr3(c2757rs, 15), r42VarGuessSerializer, obj);
        return new ChannelWriterContent(new C20112(c2757rs, null), contentType, null, new Long(ByteReadPacketKt.getRemaining(c2757rs)), 4, null);
    }
}
