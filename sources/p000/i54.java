package p000;

import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class i54 implements Continuation, ra0 {

    /* JADX INFO: renamed from: a */
    public final C2767rw f6973a;

    /* JADX INFO: renamed from: b */
    public final fa0 f6974b;

    public i54(C2767rw c2767rw, fa0 fa0Var) {
        this.f6973a = c2767rw;
        this.f6974b = fa0Var;
    }

    @Override // p000.ra0
    public final ra0 getCallerFrame() {
        return this.f6973a;
    }

    @Override // kotlin.coroutines.Continuation
    public final fa0 getContext() {
        return this.f6974b;
    }

    @Override // kotlin.coroutines.Continuation
    public final void resumeWith(Object obj) {
        this.f6973a.resumeWith(obj);
    }
}
