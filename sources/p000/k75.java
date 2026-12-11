package p000;

import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.tasks.Task;
import com.google.firebase.C0618a;
import com.google.firebase.auth.FirebaseAuth;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class k75 extends AbstractC3062yw {

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ String f8996r;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ boolean f8997s;

    /* JADX INFO: renamed from: t */
    public final /* synthetic */ m21 f8998t;

    /* JADX INFO: renamed from: u */
    public final /* synthetic */ String f8999u;

    /* JADX INFO: renamed from: v */
    public final /* synthetic */ String f9000v;

    /* JADX INFO: renamed from: w */
    public final /* synthetic */ FirebaseAuth f9001w;

    public k75(FirebaseAuth firebaseAuth, String str, boolean z, m21 m21Var, String str2, String str3) {
        this.f8996r = str;
        this.f8997s = z;
        this.f8998t = m21Var;
        this.f8999u = str2;
        this.f9000v = str3;
        this.f9001w = firebaseAuth;
    }

    @Override // p000.AbstractC3062yw
    /* JADX INFO: renamed from: C */
    public final Task mo1316C(String str) {
        boolean zIsEmpty = TextUtils.isEmpty(str);
        String str2 = this.f8996r;
        if (zIsEmpty) {
            Log.i("FirebaseAuth", "Logging in as " + str2 + " with empty reCAPTCHA token");
        } else {
            Log.i("FirebaseAuth", "Got reCAPTCHA token for login with email " + str2);
        }
        boolean z = this.f8997s;
        String str3 = this.f9000v;
        String str4 = this.f8999u;
        FirebaseAuth firebaseAuth = this.f9001w;
        if (!z) {
            kx4 kx4Var = firebaseAuth.f2659e;
            C0618a c0618a = firebaseAuth.f2655a;
            j01 j01Var = new j01(firebaseAuth);
            kx4Var.getClass();
            d95 d95Var = new d95(str2, str4, str3, str, 2);
            d95Var.m11241e(c0618a);
            d95Var.f18865e = j01Var;
            return kx4Var.m6982B(d95Var);
        }
        kx4 kx4Var2 = firebaseAuth.f2659e;
        C0618a c0618a2 = firebaseAuth.f2655a;
        m21 m21Var = this.f8998t;
        lh0.m7228k(m21Var);
        i01 i01Var = new i01(firebaseAuth, 0);
        kx4Var2.getClass();
        d95 d95Var2 = new d95(str2, str4, str3, str, 1);
        d95Var2.m11241e(c0618a2);
        d95Var2.f18864d = m21Var;
        d95Var2.f18865e = i01Var;
        d95Var2.m11242g(i01Var);
        return kx4Var2.m6982B(d95Var2);
    }
}
