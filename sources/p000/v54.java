package p000;

import java.util.Set;
import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class v54 extends o52 implements l91 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ w54 f17475a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ l91 f17476b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v54(w54 w54Var, l91 l91Var) {
        super(0);
        this.f17475a = w54Var;
        this.f17476b = l91Var;
    }

    @Override // p000.l91
    public final Object invoke() {
        r54 r54Var;
        w54 w54Var = this.f17475a;
        r54 r54Var2 = w54Var.f18069b;
        if (r54Var2 != null) {
            return r54Var2;
        }
        gp1 gp1Var = (gp1) this.f17476b.invoke();
        pr0 pr0Var = pr0.f13592a;
        if (gp1Var == null) {
            r54Var = new r54(x54.NO_STORE, pr0Var);
        } else {
            try {
                Set setM7475b = ((mf3) gp1Var).m7475b();
                r54Var = setM7475b == null ? new r54(x54.MISSING, pr0Var) : new r54(x54.STORE, u30.m10280h(setM7475b));
            } catch (Throwable th) {
                if (th instanceof CancellationException) {
                    throw th;
                }
                r54Var = new r54(x54.UNREADABLE, pr0Var);
            }
        }
        w54Var.f18069b = r54Var;
        return r54Var;
    }
}
