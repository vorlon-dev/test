package io.ktor.serialization.kotlinx;

import io.ktor.http.content.OutgoingContent;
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
@kh0(m6769c = "io.ktor.serialization.kotlinx.KotlinxSerializationConverter$serialize$fromExtension$2", m6770f = "KotlinxSerializationConverter.kt", m6771l = {}, m6772m = "invokeSuspend")
public final class KotlinxSerializationConverter$serialize$fromExtension$2 extends pa4 implements ba1 {
    /* synthetic */ Object L$0;
    int label;

    public KotlinxSerializationConverter$serialize$fromExtension$2(Continuation<? super KotlinxSerializationConverter$serialize$fromExtension$2> continuation) {
        super(2, continuation);
    }

    @Override // p000.AbstractC2620on
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        KotlinxSerializationConverter$serialize$fromExtension$2 kotlinxSerializationConverter$serialize$fromExtension$2 = new KotlinxSerializationConverter$serialize$fromExtension$2(continuation);
        kotlinxSerializationConverter$serialize$fromExtension$2.L$0 = obj;
        return kotlinxSerializationConverter$serialize$fromExtension$2;
    }

    @Override // p000.ba1
    public final Object invoke(OutgoingContent outgoingContent, Continuation<? super Boolean> continuation) {
        return ((KotlinxSerializationConverter$serialize$fromExtension$2) create(outgoingContent, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        vz1.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            AbstractC2425a.m6890b(obj);
            return Boolean.valueOf(((OutgoingContent) this.L$0) != null);
        }
        C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
        return null;
    }
}
