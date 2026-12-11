package io.ktor.client.plugins.api;

import io.ktor.client.HttpClient;
import io.ktor.client.call.HttpClientCall;
import io.ktor.client.plugins.HttpClientPluginKt;
import io.ktor.client.plugins.HttpSend;
import io.ktor.client.request.HttpRequestBuilder;
import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p000.C0522cg;
import p000.da1;
import p000.fa0;
import p000.kh0;
import p000.pa4;
import p000.qa0;
import p000.vz1;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class Send implements ClientHook<da1> {
    public static final Send INSTANCE = new Send();

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Sender implements qa0 {
        private final fa0 coroutineContext;
        private final io.ktor.client.plugins.Sender httpSendSender;

        public Sender(io.ktor.client.plugins.Sender sender, fa0 fa0Var) {
            sender.getClass();
            fa0Var.getClass();
            this.httpSendSender = sender;
            this.coroutineContext = fa0Var;
        }

        @Override // p000.qa0
        public fa0 getCoroutineContext() {
            return this.coroutineContext;
        }

        public final Object proceed(HttpRequestBuilder httpRequestBuilder, Continuation<? super HttpClientCall> continuation) {
            return this.httpSendSender.execute(httpRequestBuilder, continuation);
        }
    }

    /* JADX INFO: renamed from: io.ktor.client.plugins.api.Send$install$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.ktor.client.plugins.api.Send$install$1", m6770f = "CommonHooks.kt", m6771l = {52}, m6772m = "invokeSuspend")
    public static final class C18391 extends pa4 implements da1 {
        final /* synthetic */ HttpClient $client;
        final /* synthetic */ da1 $handler;
        private /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C18391(da1 da1Var, HttpClient httpClient, Continuation<? super C18391> continuation) {
            super(3, continuation);
            this.$handler = da1Var;
            this.$client = httpClient;
        }

        @Override // p000.da1
        public final Object invoke(io.ktor.client.plugins.Sender sender, HttpRequestBuilder httpRequestBuilder, Continuation<? super HttpClientCall> continuation) {
            C18391 c18391 = new C18391(this.$handler, this.$client, continuation);
            c18391.L$0 = sender;
            c18391.L$1 = httpRequestBuilder;
            return c18391.invokeSuspend(Unit.INSTANCE);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    AbstractC2425a.m6890b(obj);
                    return obj;
                }
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            AbstractC2425a.m6890b(obj);
            io.ktor.client.plugins.Sender sender = (io.ktor.client.plugins.Sender) this.L$0;
            HttpRequestBuilder httpRequestBuilder = (HttpRequestBuilder) this.L$1;
            da1 da1Var = this.$handler;
            Sender sender2 = new Sender(sender, this.$client.getCoroutineContext());
            this.L$0 = null;
            this.label = 1;
            Object objInvoke = da1Var.invoke(sender2, httpRequestBuilder, this);
            return objInvoke == coroutine_suspended ? coroutine_suspended : objInvoke;
        }
    }

    private Send() {
    }

    @Override // io.ktor.client.plugins.api.ClientHook
    public void install(HttpClient httpClient, da1 da1Var) {
        httpClient.getClass();
        da1Var.getClass();
        ((HttpSend) HttpClientPluginKt.plugin(httpClient, HttpSend.Plugin)).intercept(new C18391(da1Var, httpClient, null));
    }
}
