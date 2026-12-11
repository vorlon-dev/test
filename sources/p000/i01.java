package p000;

import com.google.android.gms.common.api.Status;
import com.google.firebase.auth.FirebaseAuth;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class i01 implements rj5, fv5 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f6886a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ FirebaseAuth f6887b;

    public i01(FirebaseAuth firebaseAuth, int i) {
        this.f6886a = i;
        switch (i) {
            case 1:
                this.f6887b = firebaseAuth;
                break;
            default:
                Objects.requireNonNull(firebaseAuth);
                this.f6887b = firebaseAuth;
                break;
        }
    }

    @Override // p000.rj5
    /* JADX INFO: renamed from: a */
    public final void mo4756a(Status status) {
        int i = this.f6886a;
        FirebaseAuth firebaseAuth = this.f6887b;
        switch (i) {
            case 0:
                int i2 = status.f2424a;
                if (i2 == 17011 || i2 == 17021 || i2 == 17005 || i2 == 17091) {
                    firebaseAuth.m2226l();
                }
                break;
            default:
                int i3 = status.f2424a;
                if (i3 == 17011 || i3 == 17021 || i3 == 17005) {
                    firebaseAuth.m2226l();
                }
                break;
        }
    }

    @Override // p000.fv5
    /* JADX INFO: renamed from: b */
    public final void mo3967b(ue5 ue5Var, m21 m21Var) {
        int i = this.f6886a;
        FirebaseAuth firebaseAuth = this.f6887b;
        switch (i) {
            case 0:
                lh0.m7228k(ue5Var);
                lh0.m7228k(m21Var);
                ((i95) m21Var).f7078a = ue5Var;
                firebaseAuth.getClass();
                FirebaseAuth.m2213t(firebaseAuth, m21Var, ue5Var, true, true);
                break;
            default:
                firebaseAuth.getClass();
                FirebaseAuth.m2213t(firebaseAuth, m21Var, ue5Var, true, true);
                break;
        }
    }
}
