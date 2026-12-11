package io.ktor.client.plugins.api;

import io.ktor.client.HttpClient;
import io.ktor.util.AttributeKey;
import io.ktor.util.reflect.TypeInfo;
import java.util.Collections;
import java.util.List;
import p000.C1337dz;
import p000.a73;
import p000.fm3;
import p000.gm3;
import p000.km4;
import p000.l91;
import p000.mm4;
import p000.n91;
import p000.t42;
import p000.v42;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
final class ClientPluginImpl<PluginConfigT> implements ClientPlugin<PluginConfigT> {
    private final n91 body;
    private final l91 createConfiguration;
    private final AttributeKey<ClientPluginInstance<PluginConfigT>> key;

    public ClientPluginImpl(String str, l91 l91Var, n91 n91Var) {
        mm4 mm4VarM3703c;
        str.getClass();
        l91Var.getClass();
        n91Var.getClass();
        this.createConfiguration = l91Var;
        this.body = n91Var;
        C1337dz c1337dzM3701a = fm3.m3701a(ClientPluginInstance.class);
        try {
            t42 t42Var = v42.Companion;
            C1337dz c1337dzM3701a2 = fm3.m3701a(ClientPluginImpl.class);
            fm3.f5138a.getClass();
            km4 km4Var = new km4(c1337dzM3701a2);
            mm4 mm4VarM3702b = fm3.m3702b(Object.class);
            gm3 gm3Var = fm3.f5138a;
            List listSingletonList = Collections.singletonList(mm4VarM3702b);
            gm3Var.getClass();
            listSingletonList.getClass();
            if (km4Var.f9351e == null) {
                km4Var.f9351e = listSingletonList;
            } else {
                a73.m204o(km4Var, "' have already been initialized.", "Upper bounds of type parameter '");
            }
            List list = Collections.EMPTY_LIST;
            list.getClass();
            mm4 mm4Var = new mm4(km4Var, list, 0);
            t42Var.getClass();
            mm4VarM3703c = fm3.m3703c(ClientPluginInstance.class, t42.m9939a(mm4Var));
        } catch (Throwable unused) {
            mm4VarM3703c = null;
        }
        this.key = new AttributeKey<>(str, new TypeInfo(c1337dzM3701a, mm4VarM3703c));
    }

    @Override // io.ktor.client.plugins.HttpClientPlugin
    public AttributeKey<ClientPluginInstance<PluginConfigT>> getKey() {
        return this.key;
    }

    @Override // io.ktor.client.plugins.HttpClientPlugin
    public void install(ClientPluginInstance<PluginConfigT> clientPluginInstance, HttpClient httpClient) {
        clientPluginInstance.getClass();
        httpClient.getClass();
        clientPluginInstance.install(httpClient);
    }

    @Override // io.ktor.client.plugins.HttpClientPlugin
    public ClientPluginInstance<PluginConfigT> prepare(n91 n91Var) {
        n91Var.getClass();
        Object objInvoke = this.createConfiguration.invoke();
        n91Var.invoke(objInvoke);
        return new ClientPluginInstance<>(getKey(), objInvoke, this.body);
    }
}
