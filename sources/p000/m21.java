package p000;

import com.google.android.gms.tasks.Task;
import com.google.firebase.C0618a;
import com.google.firebase.auth.FirebaseAuth;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class m21 extends AbstractC1554i2 implements rp4 {
    /* JADX INFO: renamed from: i */
    public abstract String mo4875i();

    /* JADX INFO: renamed from: j */
    public abstract boolean mo4876j();

    /* JADX INFO: renamed from: k */
    public final Task m7367k() {
        FirebaseAuth firebaseAuth = FirebaseAuth.getInstance(C0618a.m2197f(((i95) this).f7080c));
        firebaseAuth.getClass();
        i01 i01Var = new i01(firebaseAuth, 0);
        kx4 kx4Var = firebaseAuth.f2659e;
        C0618a c0618a = firebaseAuth.f2655a;
        kx4Var.getClass();
        m95 m95Var = new m95(2, 1);
        m95Var.m11241e(c0618a);
        m95Var.f18864d = this;
        m95Var.f18865e = i01Var;
        m95Var.m11242g(i01Var);
        return kx4Var.m6982B(m95Var);
    }

    /* JADX INFO: renamed from: l */
    public abstract i95 mo4877l(List list);

    /* JADX INFO: renamed from: m */
    public abstract void mo4878m(ArrayList arrayList);
}
