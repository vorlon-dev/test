package p000;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import io.flutter.plugins.firebase.auth.FlutterFirebaseAuthPlugin;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class c41 implements OnCompleteListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f2032a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ FlutterFirebaseAuthPlugin f2033b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ n91 f2034c;

    public /* synthetic */ c41(FlutterFirebaseAuthPlugin flutterFirebaseAuthPlugin, n91 n91Var, int i) {
        this.f2032a = i;
        this.f2033b = flutterFirebaseAuthPlugin;
        this.f2034c = n91Var;
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        int i = this.f2032a;
        n91 n91Var = this.f2034c;
        FlutterFirebaseAuthPlugin flutterFirebaseAuthPlugin = this.f2033b;
        switch (i) {
            case 0:
                FlutterFirebaseAuthPlugin.signInWithEmailAndPassword$lambda$0(flutterFirebaseAuthPlugin, n91Var, task);
                break;
            case 1:
                FlutterFirebaseAuthPlugin.applyActionCode$lambda$0(flutterFirebaseAuthPlugin, n91Var, task);
                break;
            case 2:
                FlutterFirebaseAuthPlugin.sendPasswordResetEmail$lambda$0(flutterFirebaseAuthPlugin, n91Var, task);
                break;
            case 3:
                FlutterFirebaseAuthPlugin.sendSignInLinkToEmail$lambda$0(flutterFirebaseAuthPlugin, n91Var, task);
                break;
            case 4:
                FlutterFirebaseAuthPlugin.signInWithCredential$lambda$0(flutterFirebaseAuthPlugin, n91Var, task);
                break;
            case 5:
                FlutterFirebaseAuthPlugin.signInAnonymously$lambda$0(flutterFirebaseAuthPlugin, n91Var, task);
                break;
            case 6:
                FlutterFirebaseAuthPlugin.createUserWithEmailAndPassword$lambda$0(flutterFirebaseAuthPlugin, n91Var, task);
                break;
            case 7:
                FlutterFirebaseAuthPlugin.revokeAccessToken$lambda$0(flutterFirebaseAuthPlugin, n91Var, task);
                break;
            case 8:
                FlutterFirebaseAuthPlugin.signInWithProvider$lambda$2(flutterFirebaseAuthPlugin, n91Var, task);
                break;
            case 9:
                FlutterFirebaseAuthPlugin.signInWithCustomToken$lambda$0(flutterFirebaseAuthPlugin, n91Var, task);
                break;
            case 10:
                FlutterFirebaseAuthPlugin.signInWithEmailLink$lambda$0(flutterFirebaseAuthPlugin, n91Var, task);
                break;
            case 11:
                FlutterFirebaseAuthPlugin.initializeRecaptchaConfig$lambda$0(flutterFirebaseAuthPlugin, n91Var, task);
                break;
            default:
                FlutterFirebaseAuthPlugin.confirmPasswordReset$lambda$0(flutterFirebaseAuthPlugin, n91Var, task);
                break;
        }
    }
}
