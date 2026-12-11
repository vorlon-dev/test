package io.ktor.client.plugins;

import io.ktor.utils.p007io.KtorDsl;
import p000.si0;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@KtorDsl
public final class UserAgentConfig {
    private String agent;

    public /* synthetic */ UserAgentConfig(String str, int i, si0 si0Var) {
        this((i & 1) != 0 ? "Ktor http-client" : str);
    }

    public final String getAgent() {
        return this.agent;
    }

    public final void setAgent(String str) {
        str.getClass();
        this.agent = str;
    }

    public UserAgentConfig(String str) {
        str.getClass();
        this.agent = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public UserAgentConfig() {
        this(null, 1, 0 == true ? 1 : 0);
    }
}
