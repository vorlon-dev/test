package io.ktor.client.plugins.api;

import kotlin.Unit;
import p000.l91;
import p000.n91;
import p000.v90;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class CreatePluginUtilsKt {
    public static final ClientPlugin<Unit> createClientPlugin(String str, n91 n91Var) {
        str.getClass();
        n91Var.getClass();
        return createClientPlugin(str, new v90(8), n91Var);
    }

    public static final <PluginConfigT> ClientPlugin<PluginConfigT> createClientPlugin(String str, l91 l91Var, n91 n91Var) {
        str.getClass();
        l91Var.getClass();
        n91Var.getClass();
        return new ClientPluginImpl(str, l91Var, n91Var);
    }
}
