package io.ktor.client.utils;

import io.ktor.utils.p007io.InternalAPI;
import p000.cj0;
import p000.ha0;
import p000.in0;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class CoroutineDispatcherUtilsKt {
    @InternalAPI
    public static final ha0 clientDispatcher(in0 in0Var, int i, String str) {
        in0Var.getClass();
        str.getClass();
        return cj0.f2297b.mo1983L(i, null);
    }

    public static /* synthetic */ ha0 clientDispatcher$default(in0 in0Var, int i, String str, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            str = "ktor-client-dispatcher";
        }
        return clientDispatcher(in0Var, i, str);
    }
}
