package io.ktor.client.plugins;

import io.ktor.client.plugins.api.ClientPluginBuilder;
import io.ktor.client.request.HttpRequestBuilder;
import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p000.C0522cg;
import p000.da0;
import p000.da1;
import p000.f12;
import p000.f40;
import p000.h12;
import p000.i40;
import p000.kh0;
import p000.n91;
import p000.pa4;
import p000.vz1;
import p000.w94;
import p000.xp0;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@kh0(m6769c = "io.ktor.client.plugins.HttpRequestLifecycleKt$HttpRequestLifecycle$1$1", m6770f = "HttpRequestLifecycle.kt", m6771l = {29}, m6772m = "invokeSuspend")
public final class HttpRequestLifecycleKt$HttpRequestLifecycle$1$1 extends pa4 implements da1 {
    final /* synthetic */ ClientPluginBuilder<Unit> $this_createClientPlugin;
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HttpRequestLifecycleKt$HttpRequestLifecycle$1$1(ClientPluginBuilder<Unit> clientPluginBuilder, Continuation<? super HttpRequestLifecycleKt$HttpRequestLifecycle$1$1> continuation) {
        super(3, continuation);
        this.$this_createClientPlugin = clientPluginBuilder;
    }

    @Override // p000.da1
    public final Object invoke(HttpRequestBuilder httpRequestBuilder, n91 n91Var, Continuation<? super Unit> continuation) {
        HttpRequestLifecycleKt$HttpRequestLifecycle$1$1 httpRequestLifecycleKt$HttpRequestLifecycle$1$1 = new HttpRequestLifecycleKt$HttpRequestLifecycle$1$1(this.$this_createClientPlugin, continuation);
        httpRequestLifecycleKt$HttpRequestLifecycle$1$1.L$0 = httpRequestBuilder;
        httpRequestLifecycleKt$HttpRequestLifecycle$1$1.L$1 = n91Var;
        return httpRequestLifecycleKt$HttpRequestLifecycle$1$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        f40 f40Var;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            f40Var = (f40) this.L$0;
            try {
                AbstractC2425a.m6890b(obj);
                ((h12) f40Var).m4397O();
                return Unit.INSTANCE;
            } catch (Throwable th) {
                th = th;
                try {
                    h12 h12Var = (h12) f40Var;
                    h12Var.getClass();
                    h12Var.m1801z(new i40(th, false));
                    throw th;
                } catch (Throwable th2) {
                    ((h12) f40Var).m4397O();
                    throw th2;
                }
            }
        }
        AbstractC2425a.m6890b(obj);
        HttpRequestBuilder httpRequestBuilder = (HttpRequestBuilder) this.L$0;
        n91 n91Var = (n91) this.L$1;
        w94 w94Var = new w94(httpRequestBuilder.getExecutionContext());
        da0 da0Var = this.$this_createClientPlugin.getClient().getCoroutineContext().get(xp0.f19105d);
        da0Var.getClass();
        HttpRequestLifecycleKt.attachToClientEngineJob(w94Var, (f12) da0Var);
        try {
            httpRequestBuilder.setExecutionContext$ktor_client_core(w94Var);
            this.L$0 = w94Var;
            this.label = 1;
            if (n91Var.invoke(this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            f40Var = w94Var;
            ((h12) f40Var).m4397O();
            return Unit.INSTANCE;
        } catch (Throwable th3) {
            th = th3;
            f40Var = w94Var;
            h12 h12Var2 = (h12) f40Var;
            h12Var2.getClass();
            h12Var2.m1801z(new i40(th, false));
            throw th;
        }
    }
}
