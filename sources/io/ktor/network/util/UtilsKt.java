package io.ktor.network.util;

import p000.ep3;
import p000.l91;
import p000.n91;
import p000.qa0;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class UtilsKt {
    public static final long INFINITE_TIMEOUT_MS = Long.MAX_VALUE;

    public static final Timeout createTimeout(qa0 qa0Var, String str, long j, l91 l91Var, n91 n91Var) {
        qa0Var.getClass();
        str.getClass();
        l91Var.getClass();
        n91Var.getClass();
        return new Timeout(str, j, l91Var, qa0Var, n91Var);
    }

    public static /* synthetic */ Timeout createTimeout$default(qa0 qa0Var, String str, long j, l91 l91Var, n91 n91Var, int i, Object obj) {
        if ((i & 1) != 0) {
            str = "";
        }
        if ((i & 4) != 0) {
            l91Var = new ep3(29);
        }
        return createTimeout(qa0Var, str, j, l91Var, n91Var);
    }

    public static final <T> T withTimeout(Timeout timeout, l91 l91Var) {
        l91Var.getClass();
        if (timeout == null) {
            return (T) l91Var.invoke();
        }
        timeout.start();
        try {
            return (T) l91Var.invoke();
        } finally {
            timeout.stop();
        }
    }
}
