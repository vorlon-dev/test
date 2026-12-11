package p000;

import com.google.firebase.auth.FirebaseAuth;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class j01 implements fv5 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ FirebaseAuth f8083a;

    public j01(FirebaseAuth firebaseAuth) {
        Objects.requireNonNull(firebaseAuth);
        this.f8083a = firebaseAuth;
    }

    @Override // p000.fv5
    /* JADX INFO: renamed from: b */
    public final void mo3967b(ue5 ue5Var, m21 m21Var) {
        lh0.m7228k(ue5Var);
        lh0.m7228k(m21Var);
        ((i95) m21Var).f7078a = ue5Var;
        FirebaseAuth firebaseAuth = this.f8083a;
        firebaseAuth.getClass();
        FirebaseAuth.m2213t(firebaseAuth, m21Var, ue5Var, true, false);
    }
}
