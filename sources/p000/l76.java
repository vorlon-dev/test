package p000;

import com.google.android.gms.common.api.Status;
import com.google.firebase.auth.FirebaseAuth;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class l76 implements rj5 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ m21 f9719a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ FirebaseAuth f9720b;

    public l76(FirebaseAuth firebaseAuth, m21 m21Var) {
        this.f9719a = m21Var;
        this.f9720b = firebaseAuth;
    }

    @Override // p000.rj5
    /* JADX INFO: renamed from: a */
    public final void mo4756a(Status status) {
        int i = status.f2424a;
        if (i == 17011 || i == 17021 || i == 17005) {
            this.f9720b.m2226l();
        }
    }
}
