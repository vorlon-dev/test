package p000;

import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class hx0 extends o52 implements l91 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ ex0 f6840a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hx0(ex0 ex0Var) {
        super(0);
        this.f6840a = ex0Var;
    }

    @Override // p000.l91
    public final Object invoke() {
        ex0 ex0Var = this.f6840a;
        synchronized (ex0Var) {
            try {
                n54 n54Var = ex0Var.f4640d;
                if (n54Var != null) {
                    n54Var.cancel(null);
                }
                ex0Var.f4640d = null;
                ex0Var.f4641e = null;
            } catch (Throwable th) {
                throw th;
            }
        }
        return Unit.INSTANCE;
    }
}
