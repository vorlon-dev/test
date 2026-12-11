package io.ktor.client.plugins;

import p000.da1;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class RequestExceptionHandlerWrapper implements HandlerWrapper {
    private final da1 handler;

    public RequestExceptionHandlerWrapper(da1 da1Var) {
        da1Var.getClass();
        this.handler = da1Var;
    }

    public final da1 getHandler() {
        return this.handler;
    }
}
