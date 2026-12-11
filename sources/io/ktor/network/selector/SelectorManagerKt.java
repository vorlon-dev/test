package io.ktor.network.selector;

import java.io.Closeable;
import java.io.IOException;
import p000.fa0;
import p000.jr0;
import p000.n91;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class SelectorManagerKt {
    public static final SelectorManager SelectorManager(fa0 fa0Var) {
        fa0Var.getClass();
        return new ActorSelectorManager(fa0Var);
    }

    public static /* synthetic */ SelectorManager SelectorManager$default(fa0 fa0Var, int i, Object obj) {
        if ((i & 1) != 0) {
            fa0Var = jr0.f8629a;
        }
        return SelectorManager(fa0Var);
    }

    public static final <C extends Closeable, R> R buildOrClose(SelectorManager selectorManager, n91 n91Var, n91 n91Var2) throws IOException {
        selectorManager.getClass();
        n91Var.getClass();
        n91Var2.getClass();
        Closeable closeable = (Closeable) n91Var.invoke(selectorManager.getProvider());
        try {
            return (R) n91Var2.invoke(closeable);
        } catch (Throwable th) {
            closeable.close();
            throw th;
        }
    }
}
