package p000;

import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.RealtimePipeline;
import com.google.firebase.firestore.Transaction;
import com.google.firebase.firestore.core.AsyncEventListener;
import com.google.firebase.firestore.core.FirestoreClient;
import com.google.firebase.firestore.util.Function;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f11 implements Function {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f4728a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f4729b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f4730c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f4731d;

    public /* synthetic */ f11(Object obj, Object obj2, Object obj3, int i) {
        this.f4728a = i;
        this.f4729b = obj;
        this.f4730c = obj2;
        this.f4731d = obj3;
    }

    @Override // com.google.firebase.firestore.util.Function
    public final Object apply(Object obj) {
        int i = this.f4728a;
        Object obj2 = this.f4731d;
        Object obj3 = this.f4730c;
        Object obj4 = this.f4729b;
        switch (i) {
            case 0:
                return ((FirebaseFirestore) obj4).lambda$runTransaction$2((Executor) obj3, (Transaction.Function) obj2, (com.google.firebase.firestore.core.Transaction) obj);
            default:
                return RealtimePipeline.addSnapshotListener$lambda$3((RealtimePipeline) obj4, (RealtimePipeline.ListenOptions) obj3, (AsyncEventListener) obj2, (FirestoreClient) obj);
        }
    }
}
