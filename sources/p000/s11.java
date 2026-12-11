package p000;

import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.messaging.FirebaseMessaging;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class s11 implements OnSuccessListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f15119a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ FirebaseMessaging f15120b;

    public /* synthetic */ s11(FirebaseMessaging firebaseMessaging, int i) {
        this.f15119a = i;
        this.f15120b = firebaseMessaging;
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        boolean z;
        int i = this.f15119a;
        FirebaseMessaging firebaseMessaging = this.f15120b;
        switch (i) {
            case 0:
                qj4 qj4Var = (qj4) obj;
                if (!firebaseMessaging.f2896f.m10234f() || qj4Var.f14200g.m8150a() == null) {
                    return;
                }
                synchronized (qj4Var) {
                    z = qj4Var.f14199f;
                }
                if (z) {
                    return;
                }
                qj4Var.m9228c(0L);
                return;
            default:
                u00 u00Var = (u00) obj;
                if (u00Var != null) {
                    q65.m9089q(u00Var.f16650a);
                    firebaseMessaging.m2566f();
                    return;
                }
                return;
        }
    }
}
