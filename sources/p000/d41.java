package p000;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import io.flutter.plugins.firebase.auth.FlutterFirebaseAuthPlugin;
import io.flutter.plugins.firebase.auth.FlutterFirebaseAuthUser;
import io.flutter.plugins.firebase.auth.FlutterFirebaseMultiFactor;
import io.flutter.plugins.firebase.auth.FlutterFirebaseTotpMultiFactor;
import io.flutter.plugins.firebase.core.FlutterFirebaseCorePlugin;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class d41 implements OnCompleteListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f3432a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ n91 f3433b;

    public /* synthetic */ d41(int i, n91 n91Var) {
        this.f3432a = i;
        this.f3433b = n91Var;
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        int i = this.f3432a;
        n91 n91Var = this.f3433b;
        switch (i) {
            case 0:
                FlutterFirebaseAuthPlugin.fetchSignInMethodsForEmail$lambda$0(n91Var, task);
                break;
            case 1:
                FlutterFirebaseAuthPlugin.checkActionCode$lambda$0(n91Var, task);
                break;
            case 2:
                FlutterFirebaseAuthPlugin.verifyPasswordResetCode$lambda$0(n91Var, task);
                break;
            case 3:
                FlutterFirebaseAuthUser.linkWithCredential$lambda$0(n91Var, task);
                break;
            case 4:
                FlutterFirebaseAuthUser.unlink$lambda$0(n91Var, task);
                break;
            case 5:
                FlutterFirebaseAuthUser.linkWithProvider$lambda$0(n91Var, task);
                break;
            case 6:
                FlutterFirebaseAuthUser.sendEmailVerification$lambda$0(n91Var, task);
                break;
            case 7:
                FlutterFirebaseAuthUser.reauthenticateWithProvider$lambda$0(n91Var, task);
                break;
            case 8:
                FlutterFirebaseAuthUser.delete$lambda$0(n91Var, task);
                break;
            case 9:
                FlutterFirebaseAuthUser.verifyBeforeUpdateEmail$lambda$0(n91Var, task);
                break;
            case 10:
                FlutterFirebaseAuthUser.reauthenticateWithCredential$lambda$0(n91Var, task);
                break;
            case 11:
                FlutterFirebaseCorePlugin.listenToResponse$lambda$0(n91Var, task);
                break;
            case 12:
                FlutterFirebaseMultiFactor.unenroll$lambda$0(n91Var, task);
                break;
            case 13:
                FlutterFirebaseMultiFactor.getSession$lambda$0(n91Var, task);
                break;
            case 14:
                FlutterFirebaseMultiFactor.resolveSignIn$lambda$0(n91Var, task);
                break;
            case 15:
                FlutterFirebaseMultiFactor.enrollTotp$lambda$0(n91Var, task);
                break;
            case 16:
                FlutterFirebaseMultiFactor.enrollPhone$lambda$0(n91Var, task);
                break;
            default:
                FlutterFirebaseTotpMultiFactor.generateSecret$lambda$0(n91Var, task);
                break;
        }
    }
}
