package io.ktor.client.plugins.observer;

import io.ktor.client.statement.HttpResponse;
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
@kh0(m6769c = "io.ktor.client.plugins.observer.ResponseObserverConfig$responseHandler$1", m6770f = "ResponseObserver.kt", m6771l = {}, m6772m = "invokeSuspend")
public final class ResponseObserverConfig$responseHandler$1 extends pa4 implements ba1 {
    int label;

    public ResponseObserverConfig$responseHandler$1(Continuation<? super ResponseObserverConfig$responseHandler$1> continuation) {
        super(2, continuation);
    }

    @Override // p000.AbstractC2620on
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ResponseObserverConfig$responseHandler$1(continuation);
    }

    @Override // p000.ba1
    public final Object invoke(HttpResponse httpResponse, Continuation<? super Unit> continuation) {
        return ((ResponseObserverConfig$responseHandler$1) create(httpResponse, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        vz1.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            AbstractC2425a.m6890b(obj);
            return Unit.INSTANCE;
        }
        C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
        return null;
    }
}
