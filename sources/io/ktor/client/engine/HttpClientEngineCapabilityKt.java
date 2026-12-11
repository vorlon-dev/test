package io.ktor.client.engine;

import io.ktor.client.plugins.HttpTimeoutCapability;
import io.ktor.util.AttributeKey;
import io.ktor.util.reflect.TypeInfo;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p000.C1337dz;
import p000.fm3;
import p000.gm3;
import p000.i15;
import p000.mm4;
import p000.t42;
import p000.v42;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class HttpClientEngineCapabilityKt {
    private static final Set<HttpClientEngineCapability<?>> DEFAULT_CAPABILITIES;
    private static final AttributeKey<Map<HttpClientEngineCapability<?>, Object>> ENGINE_CAPABILITIES_KEY;

    static {
        mm4 mm4Var;
        C1337dz c1337dzM3701a = fm3.m3701a(Map.class);
        try {
            v42.Companion.getClass();
            v42 v42VarM9939a = t42.m9939a(fm3.m3703c(HttpClientEngineCapability.class, v42.f17455c));
            v42 v42VarM9939a2 = t42.m9939a(fm3.m3702b(Object.class));
            gm3 gm3Var = fm3.f5138a;
            C1337dz c1337dzM3701a2 = fm3.m3701a(Map.class);
            List listAsList = Arrays.asList(v42VarM9939a, v42VarM9939a2);
            gm3Var.getClass();
            listAsList.getClass();
            gm3Var.getClass();
            mm4Var = new mm4(c1337dzM3701a2, listAsList, 2);
        } catch (Throwable unused) {
            mm4Var = null;
        }
        ENGINE_CAPABILITIES_KEY = new AttributeKey<>("EngineCapabilities", new TypeInfo(c1337dzM3701a, mm4Var));
        DEFAULT_CAPABILITIES = i15.m4788t(HttpTimeoutCapability.INSTANCE);
    }

    public static final Set<HttpClientEngineCapability<?>> getDEFAULT_CAPABILITIES() {
        return DEFAULT_CAPABILITIES;
    }

    public static final AttributeKey<Map<HttpClientEngineCapability<?>, Object>> getENGINE_CAPABILITIES_KEY() {
        return ENGINE_CAPABILITIES_KEY;
    }
}
