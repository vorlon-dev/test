package p000;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class en0 implements Executor {

    /* JADX INFO: renamed from: a */
    public final ha0 f4482a;

    public en0(ha0 ha0Var) {
        this.f4482a = ha0Var;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) throws zm0 {
        ha0 ha0Var = this.f4482a;
        jr0 jr0Var = jr0.f8629a;
        if (oq4.m8574N(ha0Var, jr0Var)) {
            oq4.m8573M(ha0Var, jr0Var, runnable);
        } else {
            runnable.run();
        }
    }

    public final String toString() {
        return this.f4482a.toString();
    }
}
