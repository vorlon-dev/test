package io.ktor.client.plugins.observer;

import io.ktor.client.HttpClientConfig;
import io.ktor.client.plugins.api.ClientPlugin;
import io.ktor.client.plugins.api.ClientPluginBuilder;
import io.ktor.client.plugins.api.CreatePluginUtilsKt;
import kotlin.Unit;
import p000.C2771s;
import p000.ba1;
import p000.l91;
import p000.oa1;
import p000.rd2;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ResponseObserverKt {
    private static final ClientPlugin<ResponseObserverConfig> ResponseObserver = CreatePluginUtilsKt.createClientPlugin("ResponseObserver", C18791.INSTANCE, new rd2(12));

    /* JADX INFO: renamed from: io.ktor.client.plugins.observer.ResponseObserverKt$ResponseObserver$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public /* synthetic */ class C18791 extends oa1 implements l91 {
        public static final C18791 INSTANCE = new C18791();

        public C18791() {
            super(0, ResponseObserverConfig.class, "<init>", "<init>()V", 0);
        }

        @Override // p000.l91
        public final ResponseObserverConfig invoke() {
            return new ResponseObserverConfig();
        }
    }

    public static final void ResponseObserver(HttpClientConfig<?> httpClientConfig, ba1 ba1Var) {
        httpClientConfig.getClass();
        ba1Var.getClass();
        httpClientConfig.install(ResponseObserver, new C2771s(ba1Var, 28));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ResponseObserver$lambda$0(ClientPluginBuilder clientPluginBuilder) {
        clientPluginBuilder.getClass();
        ba1 responseHandler$ktor_client_core = ((ResponseObserverConfig) clientPluginBuilder.getPluginConfig()).getResponseHandler$ktor_client_core();
        clientPluginBuilder.m5486on(AfterReceiveHook.INSTANCE, new ResponseObserverKt$ResponseObserver$2$1(((ResponseObserverConfig) clientPluginBuilder.getPluginConfig()).getFilter$ktor_client_core(), clientPluginBuilder, responseHandler$ktor_client_core, null));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ResponseObserver$lambda$1(ba1 ba1Var, ResponseObserverConfig responseObserverConfig) {
        responseObserverConfig.getClass();
        responseObserverConfig.setResponseHandler$ktor_client_core(ba1Var);
        return Unit.INSTANCE;
    }

    public static final ClientPlugin<ResponseObserverConfig> getResponseObserver() {
        return ResponseObserver;
    }

    public static /* synthetic */ void getResponseObserver$annotations() {
    }
}
