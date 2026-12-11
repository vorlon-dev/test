package p000;

import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class u12 extends C2891uv {

    /* JADX INFO: renamed from: x */
    public final c22 f16670x;

    public u12(Continuation continuation, c22 c22Var) {
        super(1, continuation);
        this.f16670x = c22Var;
    }

    @Override // p000.C2891uv
    /* JADX INFO: renamed from: p */
    public final Throwable mo10239p(c22 c22Var) {
        Throwable thM10813c;
        c22 c22Var2 = this.f16670x;
        c22Var2.getClass();
        Object obj = c22.f1977a.get(c22Var2);
        if (!(obj instanceof w12) || (thM10813c = ((w12) obj).m10813c()) == null) {
            return obj instanceof i40 ? ((i40) obj).f6952a : c22Var.getCancellationException();
        }
        return thM10813c;
    }

    @Override // p000.C2891uv
    /* JADX INFO: renamed from: x */
    public final String mo10240x() {
        return "AwaitContinuation";
    }
}
