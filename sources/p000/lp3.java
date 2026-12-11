package p000;

import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class lp3 extends AbstractC2620on {
    public lp3(Continuation continuation) {
        super(continuation);
        if (continuation == null || continuation.getContext() == jr0.f8629a) {
            return;
        }
        C0522cg.m1952l("Coroutines with restricted suspension must have EmptyCoroutineContext");
        throw null;
    }

    @Override // kotlin.coroutines.Continuation
    public fa0 getContext() {
        return jr0.f8629a;
    }
}
