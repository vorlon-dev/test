package p000;

import android.app.Activity;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.TransactionOptions;
import com.google.firebase.firestore.core.AsyncEventListener;
import com.google.firebase.firestore.core.FirestoreClient;
import com.google.firebase.firestore.util.Function;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class g11 implements Function {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f5498a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f5499b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f5500c;

    public /* synthetic */ g11(int i, Object obj, Object obj2) {
        this.f5498a = i;
        this.f5499b = obj;
        this.f5500c = obj2;
    }

    @Override // com.google.firebase.firestore.util.Function
    public final Object apply(Object obj) {
        int i = this.f5498a;
        Object obj2 = this.f5500c;
        Object obj3 = this.f5499b;
        switch (i) {
            case 0:
                return FirebaseFirestore.lambda$runTransaction$3((TransactionOptions) obj3, (f11) obj2, (FirestoreClient) obj);
            default:
                return FirebaseFirestore.lambda$addSnapshotsInSyncListener$11((AsyncEventListener) obj3, (Activity) obj2, (FirestoreClient) obj);
        }
    }
}
