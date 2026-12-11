package p000;

import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.util.AsyncQueue;
import com.google.firebase.firestore.util.Function;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d11 implements Function {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f3363a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ FirebaseFirestore f3364b;

    public /* synthetic */ d11(FirebaseFirestore firebaseFirestore, int i) {
        this.f3363a = i;
        this.f3364b = firebaseFirestore;
    }

    @Override // com.google.firebase.firestore.util.Function
    public final Object apply(Object obj) {
        int i = this.f3363a;
        FirebaseFirestore firebaseFirestore = this.f3364b;
        switch (i) {
            case 0:
                return firebaseFirestore.newClient((AsyncQueue) obj);
            default:
                return firebaseFirestore.clearPersistence((Executor) obj);
        }
    }
}
