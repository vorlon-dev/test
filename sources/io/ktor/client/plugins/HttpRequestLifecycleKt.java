package io.ktor.client.plugins;

import io.ktor.client.plugins.api.ClientPlugin;
import io.ktor.client.plugins.api.ClientPluginBuilder;
import io.ktor.client.plugins.api.CreatePluginUtilsKt;
import io.ktor.util.logging.KtorSimpleLoggerJvmKt;
import kotlin.Unit;
import p000.AbstractC3062yw;
import p000.C2771s;
import p000.c22;
import p000.f12;
import p000.f40;
import p000.h12;
import p000.on0;
import p000.ui1;
import p000.yc2;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class HttpRequestLifecycleKt {
    private static final yc2 LOGGER = KtorSimpleLoggerJvmKt.KtorSimpleLogger("io.ktor.client.plugins.HttpRequestLifecycle");
    private static final ClientPlugin<Unit> HttpRequestLifecycle = CreatePluginUtilsKt.createClientPlugin("RequestLifecycle", new ui1(12));

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit HttpRequestLifecycle$lambda$0(ClientPluginBuilder clientPluginBuilder) {
        clientPluginBuilder.getClass();
        clientPluginBuilder.m5486on(SetupRequestContext.INSTANCE, new HttpRequestLifecycleKt$HttpRequestLifecycle$1$1(clientPluginBuilder, null));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void attachToClientEngineJob(f40 f40Var, f12 f12Var) {
        ((c22) f40Var).invokeOnCompletion(new C2771s(f12Var.invokeOnCompletion(new C2771s(f40Var, 14)), 15));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit attachToClientEngineJob$lambda$1(f40 f40Var, Throwable th) {
        if (th != null) {
            LOGGER.mo4279h("Cancelling request because engine Job failed with error: " + th);
            ((c22) f40Var).cancel(AbstractC3062yw.m11772a("Engine failed", th));
        } else {
            LOGGER.mo4279h("Cancelling request because engine Job completed");
            ((h12) f40Var).m4397O();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit attachToClientEngineJob$lambda$2(on0 on0Var, Throwable th) {
        on0Var.dispose();
        return Unit.INSTANCE;
    }

    public static final ClientPlugin<Unit> getHttpRequestLifecycle() {
        return HttpRequestLifecycle;
    }
}
