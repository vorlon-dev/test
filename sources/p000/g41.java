package p000;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import io.flutter.plugins.firebase.auth.FlutterFirebaseAuthUser;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class g41 implements OnCompleteListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f5605a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ n91 f5606b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ m21 f5607c;

    public /* synthetic */ g41(m21 m21Var, n91 n91Var) {
        this.f5605a = 0;
        this.f5607c = m21Var;
        this.f5606b = n91Var;
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        int i = this.f5605a;
        m21 m21Var = this.f5607c;
        n91 n91Var = this.f5606b;
        switch (i) {
            case 0:
                FlutterFirebaseAuthUser.reloadAfterUserUpdate$lambda$0(m21Var, n91Var, task);
                break;
            case 1:
                FlutterFirebaseAuthUser.reloadAfterUserUpdate$lambda$0$0(n91Var, m21Var, task);
                break;
            default:
                FlutterFirebaseAuthUser.reload$lambda$0(n91Var, m21Var, task);
                break;
        }
    }

    public /* synthetic */ g41(n91 n91Var, m21 m21Var, int i) {
        this.f5605a = i;
        this.f5606b = n91Var;
        this.f5607c = m21Var;
    }
}
