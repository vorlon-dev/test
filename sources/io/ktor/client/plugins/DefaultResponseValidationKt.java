package io.ktor.client.plugins;

import io.ktor.client.HttpClientConfig;
import io.ktor.util.AttributeKey;
import io.ktor.util.logging.KtorSimpleLoggerJvmKt;
import io.ktor.util.reflect.TypeInfo;
import kotlin.Unit;
import p000.C1337dz;
import p000.C2771s;
import p000.fm3;
import p000.mm4;
import p000.yc2;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class DefaultResponseValidationKt {
    private static final String BODY_FAILED_DECODING = "<body failed decoding>";
    private static final String DEPRECATED_EXCEPTION_CTOR = "Please, provide response text in constructor";
    private static final yc2 LOGGER;
    private static final String NO_RESPONSE_TEXT = "<no response text provided>";
    private static final AttributeKey<Unit> ValidateMark;

    static {
        mm4 mm4VarM3702b;
        C1337dz c1337dzM3701a = fm3.m3701a(Unit.class);
        try {
            mm4VarM3702b = fm3.m3702b(Unit.class);
        } catch (Throwable unused) {
            mm4VarM3702b = null;
        }
        ValidateMark = new AttributeKey<>("ValidateMark", new TypeInfo(c1337dzM3701a, mm4VarM3702b));
        LOGGER = KtorSimpleLoggerJvmKt.KtorSimpleLogger("io.ktor.client.plugins.DefaultResponseValidation");
    }

    public static final void addDefaultResponseValidation(HttpClientConfig<?> httpClientConfig) {
        httpClientConfig.getClass();
        HttpCallValidatorKt.HttpResponseValidator(httpClientConfig, new C2771s(httpClientConfig, 5));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit addDefaultResponseValidation$lambda$0(HttpClientConfig httpClientConfig, HttpCallValidatorConfig httpCallValidatorConfig) {
        httpCallValidatorConfig.getClass();
        httpCallValidatorConfig.setExpectSuccess$ktor_client_core(httpClientConfig.getExpectSuccess());
        httpCallValidatorConfig.validateResponse(new DefaultResponseValidationKt$addDefaultResponseValidation$1$1(null));
        return Unit.INSTANCE;
    }
}
