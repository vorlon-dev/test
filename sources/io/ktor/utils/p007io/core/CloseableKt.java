package io.ktor.utils.p007io.core;

import java.io.Closeable;
import p000.dc0;
import p000.n91;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class CloseableKt {
    public static final <T extends Closeable, R> R use(T t, n91 n91Var) throws Exception {
        n91Var.getClass();
        try {
            R r = (R) n91Var.invoke(t);
            dc0.m2972M(t, null);
            return r;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                dc0.m2972M(t, th);
                throw th2;
            }
        }
    }
}
