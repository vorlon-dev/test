package io.ktor.serialization.kotlinx;

import io.ktor.utils.p007io.ByteReadChannel;
import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p000.C0522cg;
import p000.ba1;
import p000.kh0;
import p000.pa4;
import p000.vz1;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@kh0(m6769c = "io.ktor.serialization.kotlinx.KotlinxSerializationConverter$deserialize$fromExtension$2", m6770f = "KotlinxSerializationConverter.kt", m6771l = {}, m6772m = "invokeSuspend")
public final class KotlinxSerializationConverter$deserialize$fromExtension$2 extends pa4 implements ba1 {
    final /* synthetic */ ByteReadChannel $content;
    /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KotlinxSerializationConverter$deserialize$fromExtension$2(ByteReadChannel byteReadChannel, Continuation<? super KotlinxSerializationConverter$deserialize$fromExtension$2> continuation) {
        super(2, continuation);
        this.$content = byteReadChannel;
    }

    @Override // p000.AbstractC2620on
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        KotlinxSerializationConverter$deserialize$fromExtension$2 kotlinxSerializationConverter$deserialize$fromExtension$2 = new KotlinxSerializationConverter$deserialize$fromExtension$2(this.$content, continuation);
        kotlinxSerializationConverter$deserialize$fromExtension$2.L$0 = obj;
        return kotlinxSerializationConverter$deserialize$fromExtension$2;
    }

    @Override // p000.ba1
    public final Object invoke(Object obj, Continuation<? super Boolean> continuation) {
        return ((KotlinxSerializationConverter$deserialize$fromExtension$2) create(obj, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        vz1.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            AbstractC2425a.m6890b(obj);
            return Boolean.valueOf(this.L$0 != null || this.$content.isClosedForRead());
        }
        C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
        return null;
    }
}
