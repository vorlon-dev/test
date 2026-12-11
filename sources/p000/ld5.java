package p000;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.C0618a;
import com.google.firebase.auth.FirebaseAuth;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class ld5 extends ym2 {

    /* JADX INFO: renamed from: a */
    public final i95 f9841a;

    public ld5(i95 i95Var) {
        this.f9841a = i95Var;
    }

    @Override // p000.ym2
    /* JADX INFO: renamed from: a */
    public final Task mo7183a(zm2 zm2Var, String str) {
        i95 i95Var = this.f9841a;
        FirebaseAuth firebaseAuth = FirebaseAuth.getInstance(C0618a.m2197f(i95Var.f7080c));
        C0618a c0618a = firebaseAuth.f2655a;
        kx4 kx4Var = firebaseAuth.f2659e;
        if (zm2Var instanceof ab3) {
            j01 j01Var = new j01(firebaseAuth);
            kx4Var.getClass();
            nc5.m7719a();
            d95 d95Var = new d95((ab3) zm2Var, i95Var.f7078a.m10377j(), str, null);
            d95Var.m11241e(c0618a);
            d95Var.f18865e = j01Var;
            return kx4Var.m6982B(d95Var);
        }
        if (!(zm2Var instanceof rj4)) {
            return Tasks.forException(za5.m11906a(new Status(17499, null, null, null)));
        }
        String str2 = firebaseAuth.f2665k;
        j01 j01Var2 = new j01(firebaseAuth);
        kx4Var.getClass();
        d95 d95Var2 = new d95((rj4) zm2Var, i95Var.f7078a.m10377j(), str, str2);
        d95Var2.m11241e(c0618a);
        d95Var2.f18865e = j01Var2;
        return kx4Var.m6982B(d95Var2);
    }
}
