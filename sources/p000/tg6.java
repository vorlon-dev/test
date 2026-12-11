package p000;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class tg6 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f16108a;

    public /* synthetic */ tg6(int i) {
        this.f16108a = i;
    }

    /* JADX INFO: renamed from: a */
    public final void m10039a(if6 if6Var, Iterator it, mg6 mg6Var) {
        switch (this.f16108a) {
            case 0:
                break;
            default:
                if (!if6Var.f7180c) {
                    C0522cg.m1953m("non repeating key");
                } else if (if6Var.f7181d && ((e85) e85.f4150b.get()).f4151a > 20) {
                    while (it.hasNext()) {
                        mg6Var.m7478a(it.next(), if6Var.f7178a);
                    }
                } else {
                    if6Var.mo4147a(it, mg6Var);
                }
                break;
        }
    }

    /* JADX INFO: renamed from: b */
    private final void m10038b(if6 if6Var, Iterator it, mg6 mg6Var) {
    }
}
