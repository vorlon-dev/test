package p000;

import com.google.firebase.auth.FirebaseAuth;
import io.flutter.plugins.firebase.auth.PhoneNumberVerificationStreamHandler$onListen$callbacks$1;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class pc5 extends za3 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f13334a = 1;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ za3 f13335b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f13336c;

    public pc5(za3 za3Var, String str) {
        this.f13335b = za3Var;
        this.f13336c = str;
    }

    @Override // p000.za3
    public final void onCodeAutoRetrievalTimeOut(String str) {
        switch (this.f13334a) {
            case 0:
                nc5.f11101a.remove((String) this.f13336c);
                this.f13335b.onCodeAutoRetrievalTimeOut(str);
                break;
        }
    }

    @Override // p000.za3
    public final void onCodeSent(String str, ya3 ya3Var) {
        int i = this.f13334a;
        za3 za3Var = this.f13335b;
        switch (i) {
            case 0:
                za3Var.onCodeSent(str, ya3Var);
                break;
            default:
                String str2 = (String) ((FirebaseAuth) this.f13336c).f2661g.f11635d;
                lh0.m7228k(str2);
                ((PhoneNumberVerificationStreamHandler$onListen$callbacks$1) za3Var).onVerificationCompleted(wa3.m10965l(str, str2));
                break;
        }
    }

    @Override // p000.za3
    public final void onVerificationCompleted(wa3 wa3Var) {
        int i = this.f13334a;
        za3 za3Var = this.f13335b;
        switch (i) {
            case 0:
                nc5.f11101a.remove((String) this.f13336c);
                za3Var.onVerificationCompleted(wa3Var);
                break;
            default:
                ((PhoneNumberVerificationStreamHandler$onListen$callbacks$1) za3Var).onVerificationCompleted(wa3Var);
                break;
        }
    }

    @Override // p000.za3
    public final void onVerificationFailed(a11 a11Var) {
        int i = this.f13334a;
        za3 za3Var = this.f13335b;
        switch (i) {
            case 0:
                nc5.f11101a.remove((String) this.f13336c);
                za3Var.onVerificationFailed(a11Var);
                break;
            default:
                ((PhoneNumberVerificationStreamHandler$onListen$callbacks$1) za3Var).onVerificationFailed(a11Var);
                break;
        }
    }

    public pc5(FirebaseAuth firebaseAuth, PhoneNumberVerificationStreamHandler$onListen$callbacks$1 phoneNumberVerificationStreamHandler$onListen$callbacks$1) {
        this.f13335b = phoneNumberVerificationStreamHandler$onListen$callbacks$1;
        this.f13336c = firebaseAuth;
    }

    /* JADX INFO: renamed from: a */
    private final void m8828a(String str) {
    }
}
