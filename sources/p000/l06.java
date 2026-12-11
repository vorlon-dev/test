package p000;

import android.text.TextUtils;
import android.util.Log;
import android.util.SparseArray;
import com.google.firebase.auth.FirebaseAuth;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class l06 extends za3 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ xa3 f9585a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ mx5 f9586b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ za3 f9587c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ FirebaseAuth f9588d;

    public l06(FirebaseAuth firebaseAuth, xa3 xa3Var, mx5 mx5Var, za3 za3Var) {
        this.f9585a = xa3Var;
        this.f9586b = mx5Var;
        this.f9587c = za3Var;
        this.f9588d = firebaseAuth;
    }

    @Override // p000.za3
    public final void onCodeAutoRetrievalTimeOut(String str) {
        this.f9587c.onCodeAutoRetrievalTimeOut(str);
    }

    @Override // p000.za3
    public final void onCodeSent(String str, ya3 ya3Var) {
        this.f9587c.onCodeSent(str, ya3Var);
    }

    @Override // p000.za3
    public final void onVerificationCompleted(wa3 wa3Var) {
        this.f9587c.onVerificationCompleted(wa3Var);
    }

    @Override // p000.za3
    public final void onVerificationFailed(a11 a11Var) {
        xa3 xa3Var = this.f9585a;
        String str = xa3Var.f18840e;
        SparseArray sparseArray = za5.f20401a;
        boolean z = a11Var instanceof n01;
        if (z ? ((n01) a11Var).f10904a.endsWith("ALTERNATE_CLIENT_IDENTIFIER_REQUIRED") : false) {
            xa3Var.f18845j = true;
            Log.d("FirebaseAuth", "Re-triggering phone verification with Recaptcha flow forced for phone number " + str);
            FirebaseAuth.m2211r(xa3Var);
            return;
        }
        mx5 mx5Var = this.f9586b;
        boolean zIsEmpty = TextUtils.isEmpty(mx5Var.f10863c);
        za3 za3Var = this.f9587c;
        if (zIsEmpty) {
            Log.d("FirebaseAuth", "Invoking original failure callbacks after phone verification failure for " + str + ", error - " + a11Var.getMessage());
            za3Var.onVerificationFailed(a11Var);
            return;
        }
        if ((z ? ((n01) a11Var).f10904a.endsWith("APP_NOT_AUTHORIZED") : false) && this.f9588d.m2231u().m299o() && TextUtils.isEmpty(mx5Var.f10862b)) {
            xa3Var.f18846k = true;
            Log.d("FirebaseAuth", "Re-triggering phone verification with non-reCAPTCHA Enterprise flow for phone number " + str);
            FirebaseAuth.m2211r(xa3Var);
            return;
        }
        Log.d("FirebaseAuth", "Invoking original failure callbacks after reCAPTCHA Enterprise + phone verification failure for " + str + ", error - " + a11Var.getMessage());
        za3Var.onVerificationFailed(a11Var);
    }
}
