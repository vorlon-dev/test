package io.ktor.client.plugins.sse;

import io.ktor.util.logging.LoggerJvmKt;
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
import p000.yc2;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@kh0(m6769c = "io.ktor.client.plugins.sse.DefaultClientSSESession$_incoming$2", m6770f = "DefaultClientSSESession.kt", m6771l = {}, m6772m = "invokeSuspend")
public final class DefaultClientSSESession$_incoming$2 extends pa4 implements da1 {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ DefaultClientSSESession this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DefaultClientSSESession$_incoming$2(DefaultClientSSESession defaultClientSSESession, Continuation<? super DefaultClientSSESession$_incoming$2> continuation) {
        super(3, continuation);
        this.this$0 = defaultClientSSESession;
    }

    @Override // p000.da1
    public final Object invoke(y21 y21Var, Throwable th, Continuation<? super Unit> continuation) {
        DefaultClientSSESession$_incoming$2 defaultClientSSESession$_incoming$2 = new DefaultClientSSESession$_incoming$2(this.this$0, continuation);
        defaultClientSSESession$_incoming$2.L$0 = th;
        return defaultClientSSESession$_incoming$2.invokeSuspend(Unit.INSTANCE);
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) throws Throwable {
        vz1.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        AbstractC2425a.m6890b(obj);
        Throwable th = (Throwable) this.L$0;
        if (th instanceof CancellationException) {
            return Unit.INSTANCE;
        }
        yc2 logger = SSEKt.getLOGGER();
        if (LoggerJvmKt.isTraceEnabled(logger)) {
            logger.mo4279h("Error during SSE session processing: " + th);
        }
        this.this$0.close();
        throw th;
    }
}
