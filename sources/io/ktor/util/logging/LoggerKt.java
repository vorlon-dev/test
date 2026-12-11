package io.ktor.util.logging;

import p000.fm3;
import p000.l91;
import p000.yc2;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class LoggerKt {
    public static final void error(yc2 yc2Var, Throwable th) {
        yc2Var.getClass();
        th.getClass();
        String message = th.getMessage();
        if (message == null) {
            message = "Exception of type " + fm3.m3701a(th.getClass());
        }
        yc2Var.mo4276e(message, th);
    }

    public static final void trace(yc2 yc2Var, l91 l91Var) {
        yc2Var.getClass();
        l91Var.getClass();
        if (LoggerJvmKt.isTraceEnabled(yc2Var)) {
            yc2Var.mo4279h((String) l91Var.invoke());
        }
    }
}
