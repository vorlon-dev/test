package io.ktor.client.plugins;

import io.ktor.utils.p007io.KtorDsl;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@KtorDsl
public final class HttpRedirectConfig {
    private boolean allowHttpsDowngrade;
    private boolean checkHttpMethod = true;

    public final boolean getAllowHttpsDowngrade() {
        return this.allowHttpsDowngrade;
    }

    public final boolean getCheckHttpMethod() {
        return this.checkHttpMethod;
    }

    public final void setAllowHttpsDowngrade(boolean z) {
        this.allowHttpsDowngrade = z;
    }

    public final void setCheckHttpMethod(boolean z) {
        this.checkHttpMethod = z;
    }
}
