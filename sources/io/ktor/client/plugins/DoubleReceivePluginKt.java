package io.ktor.client.plugins;

import io.ktor.client.plugins.api.ClientPlugin;
import io.ktor.client.plugins.api.ClientPluginBuilder;
import io.ktor.client.plugins.api.CreatePluginUtilsKt;
import io.ktor.client.request.HttpRequestBuilder;
import io.ktor.client.statement.HttpReceivePipeline;
import io.ktor.client.statement.HttpResponse;
import io.ktor.util.AttributeKey;
import io.ktor.util.reflect.TypeInfo;
import kotlin.Unit;
import p000.C1337dz;
import p000.C2440ky;
import p000.fm3;
import p000.mm4;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class DoubleReceivePluginKt {
    private static final AttributeKey<Unit> RESPONSE_BODY_SAVED;
    private static final AttributeKey<Unit> SKIP_SAVE_BODY;
    private static final ClientPlugin<SaveBodyPluginConfig> SaveBodyPlugin;

    static {
        mm4 mm4VarM3702b;
        C1337dz c1337dzM3701a = fm3.m3701a(Unit.class);
        mm4 mm4VarM3702b2 = null;
        try {
            mm4VarM3702b = fm3.m3702b(Unit.class);
        } catch (Throwable unused) {
            mm4VarM3702b = null;
        }
        SKIP_SAVE_BODY = new AttributeKey<>("SkipSaveBody", new TypeInfo(c1337dzM3701a, mm4VarM3702b));
        C1337dz c1337dzM3701a2 = fm3.m3701a(Unit.class);
        try {
            mm4VarM3702b2 = fm3.m3702b(Unit.class);
        } catch (Throwable unused2) {
        }
        RESPONSE_BODY_SAVED = new AttributeKey<>("ResponseBodySaved", new TypeInfo(c1337dzM3701a2, mm4VarM3702b2));
        SaveBodyPlugin = CreatePluginUtilsKt.createClientPlugin("DoubleReceivePlugin", DoubleReceivePluginKt$SaveBodyPlugin$1.INSTANCE, new C2440ky(20));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SaveBodyPlugin$lambda$0(ClientPluginBuilder clientPluginBuilder) {
        clientPluginBuilder.getClass();
        clientPluginBuilder.getClient().getReceivePipeline().intercept(HttpReceivePipeline.Phases.getBefore(), new DoubleReceivePluginKt$SaveBodyPlugin$2$1(((SaveBodyPluginConfig) clientPluginBuilder.getPluginConfig()).getDisabled(), null));
        return Unit.INSTANCE;
    }

    public static final ClientPlugin<SaveBodyPluginConfig> getSaveBodyPlugin() {
        return SaveBodyPlugin;
    }

    public static final boolean isSaved(HttpResponse httpResponse) {
        httpResponse.getClass();
        return httpResponse.getCall().getAttributes().contains(RESPONSE_BODY_SAVED);
    }

    public static final void skipSavingBody(HttpRequestBuilder httpRequestBuilder) {
        httpRequestBuilder.getClass();
        httpRequestBuilder.getAttributes().put(SKIP_SAVE_BODY, Unit.INSTANCE);
    }

    public static /* synthetic */ void getSaveBodyPlugin$annotations() {
    }
}
