package p000;

import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class kp3 implements gi3 {

    /* JADX INFO: renamed from: a */
    public final Set f9393a;

    /* JADX INFO: renamed from: b */
    public final gi3 f9394b;

    public kp3(Set set, gi3 gi3Var) {
        this.f9393a = set;
        this.f9394b = gi3Var;
    }

    @Override // p000.gi3
    /* JADX INFO: renamed from: a */
    public final void mo2787a(bt0 bt0Var) {
        if (this.f9393a.contains(kf0.class)) {
            this.f9394b.mo2787a(bt0Var);
        } else {
            a73.m206q(bt0Var, ".", "Attempting to publish an undeclared event ");
        }
    }
}
