package io.ktor.client.plugins;

import p000.ba1;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ExceptionHandlerWrapper implements HandlerWrapper {
    private final ba1 handler;

    public ExceptionHandlerWrapper(ba1 ba1Var) {
        ba1Var.getClass();
        this.handler = ba1Var;
    }

    public final ba1 getHandler() {
        return this.handler;
    }
}
