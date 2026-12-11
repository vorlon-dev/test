package io.ktor.client.engine.okhttp;

import java.util.concurrent.CancellationException;
import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p000.C0522cg;
import p000.da1;
import p000.kh0;
import p000.pa4;
import p000.vz1;
import p000.y21;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@kh0(m6769c = "io.ktor.client.engine.okhttp.OkHttpSSESession$incoming$1", m6770f = "OkHttpSSESession.kt", m6771l = {}, m6772m = "invokeSuspend")
public final class OkHttpSSESession$incoming$1 extends pa4 implements da1 {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ OkHttpSSESession this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OkHttpSSESession$incoming$1(OkHttpSSESession okHttpSSESession, Continuation<? super OkHttpSSESession$incoming$1> continuation) {
        super(3, continuation);
        this.this$0 = okHttpSSESession;
    }

    @Override // p000.da1
    public final Object invoke(y21 y21Var, Throwable th, Continuation<? super Unit> continuation) {
        OkHttpSSESession$incoming$1 okHttpSSESession$incoming$1 = new OkHttpSSESession$incoming$1(this.this$0, continuation);
        okHttpSSESession$incoming$1.L$0 = th;
        return okHttpSSESession$incoming$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        vz1.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        AbstractC2425a.m6890b(obj);
        if (((Throwable) this.L$0) instanceof CancellationException) {
            this.this$0.close(null);
        }
        return Unit.INSTANCE;
    }
}
