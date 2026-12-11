package p000;

import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.tasks.Task;
import com.google.firebase.C0618a;
import com.google.firebase.auth.FirebaseAuth;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class k65 extends AbstractC3062yw {

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ boolean f8976r;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ m21 f8977s;

    /* JADX INFO: renamed from: t */
    public final /* synthetic */ lq0 f8978t;

    /* JADX INFO: renamed from: u */
    public final /* synthetic */ FirebaseAuth f8979u;

    public k65(FirebaseAuth firebaseAuth, boolean z, m21 m21Var, lq0 lq0Var) {
        this.f8976r = z;
        this.f8977s = m21Var;
        this.f8978t = lq0Var;
        this.f8979u = firebaseAuth;
    }

    @Override // p000.AbstractC3062yw
    /* JADX INFO: renamed from: C */
    public final Task mo1316C(String str) {
        if (TextUtils.isEmpty(str)) {
            Log.i("FirebaseAuth", "Email link login/reauth with empty reCAPTCHA token");
        } else {
            Log.i("FirebaseAuth", "Got reCAPTCHA token for login/reauth with email link");
        }
        boolean z = this.f8976r;
        lq0 lq0Var = this.f8978t;
        FirebaseAuth firebaseAuth = this.f8979u;
        if (!z) {
            kx4 kx4Var = firebaseAuth.f2659e;
            C0618a c0618a = firebaseAuth.f2655a;
            j01 j01Var = new j01(firebaseAuth);
            kx4Var.getClass();
            z95 z95Var = new z95(lq0Var, str, 1);
            z95Var.m11241e(c0618a);
            z95Var.f18865e = j01Var;
            return kx4Var.m6982B(z95Var);
        }
        kx4 kx4Var2 = firebaseAuth.f2659e;
        C0618a c0618a2 = firebaseAuth.f2655a;
        m21 m21Var = this.f8977s;
        lh0.m7228k(m21Var);
        i01 i01Var = new i01(firebaseAuth, 0);
        kx4Var2.getClass();
        z95 z95Var2 = new z95(lq0Var, str, 0);
        z95Var2.m11241e(c0618a2);
        z95Var2.f18864d = m21Var;
        z95Var2.f18865e = i01Var;
        z95Var2.m11242g(i01Var);
        return kx4Var2.m6982B(z95Var2);
    }
}
