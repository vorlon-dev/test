package p000;

import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.tasks.Task;
import com.google.firebase.C0618a;
import com.google.firebase.auth.FirebaseAuth;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class b26 extends AbstractC3062yw {

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ int f1269r;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ String f1270s;

    /* JADX INFO: renamed from: t */
    public final /* synthetic */ C1508h5 f1271t;

    /* JADX INFO: renamed from: u */
    public final /* synthetic */ FirebaseAuth f1272u;

    public /* synthetic */ b26(FirebaseAuth firebaseAuth, String str, C1508h5 c1508h5, int i) {
        this.f1269r = i;
        this.f1270s = str;
        this.f1271t = c1508h5;
        this.f1272u = firebaseAuth;
    }

    @Override // p000.AbstractC3062yw
    /* JADX INFO: renamed from: C */
    public final Task mo1316C(String str) {
        int i = this.f1269r;
        FirebaseAuth firebaseAuth = this.f1272u;
        switch (i) {
            case 0:
                boolean zIsEmpty = TextUtils.isEmpty(str);
                String str2 = this.f1270s;
                if (zIsEmpty) {
                    Log.i("FirebaseAuth", "Password reset request " + str2 + " with empty reCAPTCHA token");
                } else {
                    Log.i("FirebaseAuth", "Got reCAPTCHA token for password reset of email ".concat(str2));
                }
                kx4 kx4Var = firebaseAuth.f2659e;
                C0618a c0618a = firebaseAuth.f2655a;
                String str3 = firebaseAuth.f2665k;
                kx4Var.getClass();
                C1508h5 c1508h5 = this.f1271t;
                c1508h5.f6362x = 1;
                q95 q95Var = new q95(str2, c1508h5, str3, str, "sendPasswordResetEmail");
                q95Var.m11241e(c0618a);
                return kx4Var.m6982B(q95Var);
            default:
                boolean zIsEmpty2 = TextUtils.isEmpty(str);
                String str4 = this.f1270s;
                if (zIsEmpty2) {
                    Log.i("FirebaseAuth", "Email link sign in for " + str4 + " with empty reCAPTCHA token");
                } else {
                    Log.i("FirebaseAuth", "Got reCAPTCHA token for email link sign in for ".concat(str4));
                }
                kx4 kx4Var2 = firebaseAuth.f2659e;
                C0618a c0618a2 = firebaseAuth.f2655a;
                String str5 = firebaseAuth.f2665k;
                kx4Var2.getClass();
                C1508h5 c1508h6 = this.f1271t;
                c1508h6.f6362x = 6;
                q95 q95Var2 = new q95(str4, c1508h6, str5, str, "sendSignInLinkToEmail");
                q95Var2.m11241e(c0618a2);
                return kx4Var2.m6982B(q95Var2);
        }
    }
}
