package io.ktor.serialization.kotlinx.json;

import io.ktor.serialization.kotlinx.SerializerLookupKt;
import io.ktor.util.reflect.TypeInfo;
import io.ktor.utils.p007io.ByteReadChannel;
import io.ktor.utils.p007io.jvm.javaio.BlockingKt;
import java.io.InputStream;
import java.util.Iterator;
import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p000.C0522cg;
import p000.a32;
import p000.b32;
import p000.ba1;
import p000.cj0;
import p000.e70;
import p000.f22;
import p000.il3;
import p000.in0;
import p000.kd1;
import p000.kh0;
import p000.kj0;
import p000.m32;
import p000.mh0;
import p000.pa4;
import p000.qa0;
import p000.qw3;
import p000.r42;
import p000.vz1;
import p000.ym4;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class JsonExtensionsJvmKt {

    /* JADX INFO: renamed from: io.ktor.serialization.kotlinx.json.JsonExtensionsJvmKt$deserializeSequence$2 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.ktor.serialization.kotlinx.json.JsonExtensionsJvmKt$deserializeSequence$2", m6770f = "JsonExtensionsJvm.kt", m6771l = {}, m6772m = "invokeSuspend")
    public static final class C20122 extends pa4 implements ba1 {
        final /* synthetic */ ByteReadChannel $content;
        final /* synthetic */ f22 $format;
        final /* synthetic */ TypeInfo $typeInfo;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C20122(ByteReadChannel byteReadChannel, TypeInfo typeInfo, f22 f22Var, Continuation<? super C20122> continuation) {
            super(2, continuation);
            this.$content = byteReadChannel;
            this.$typeInfo = typeInfo;
            this.$format = f22Var;
        }

        @Override // p000.AbstractC2620on
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C20122(this.$content, this.$typeInfo, this.$format, continuation);
        }

        @Override // p000.ba1
        public final Object invoke(qa0 qa0Var, Continuation<? super qw3> continuation) {
            return ((C20122) create(qa0Var, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            mh0 mh0Var;
            Iterator b32Var;
            vz1.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            AbstractC2425a.m6890b(obj);
            InputStream inputStream$default = BlockingKt.toInputStream$default(this.$content, null, 1, null);
            r42 r42VarSerializerForTypeInfo = SerializerLookupKt.serializerForTypeInfo(this.$format.f4745b, KotlinxSerializationJsonExtensionsKt.argumentTypeInfo(this.$typeInfo));
            f22 f22Var = this.$format;
            r42 r42Var = r42VarSerializerForTypeInfo;
            f22Var.getClass();
            inputStream$default.getClass();
            r42Var.getClass();
            il3 il3Var = new il3(new kd1(inputStream$default), new char[16384]);
            if (il3Var.m11445v() == 8) {
                il3Var.m11436g((byte) 8);
                mh0Var = mh0.f10605b;
            } else {
                mh0Var = mh0.f10604a;
            }
            int iOrdinal = mh0Var.ordinal();
            if (iOrdinal == 0) {
                b32Var = new b32(f22Var, il3Var, r42Var);
            } else {
                if (iOrdinal != 1) {
                    if (iOrdinal != 2) {
                        C0522cg.m1945e();
                        return null;
                    }
                    C0522cg.m1953m("AbstractJsonLexer.determineFormat must be called beforehand.");
                    return null;
                }
                b32Var = new a32(f22Var, il3Var, r42Var);
            }
            return new e70(new m32(b32Var, 0));
        }
    }

    public static final Object deserializeSequence(f22 f22Var, ByteReadChannel byteReadChannel, TypeInfo typeInfo, Continuation<? super qw3> continuation) {
        kj0 kj0Var = in0.f7320a;
        return ym4.m11678K(cj0.f2297b, new C20122(byteReadChannel, typeInfo, f22Var, null), continuation);
    }
}
