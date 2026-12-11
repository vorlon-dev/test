package p000;

import androidx.work.impl.WorkDatabase;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.Transaction;
import com.google.firebase.firestore.TransactionOptions;
import com.google.firebase.firestore.core.FirestoreClient;
import com.google.firebase.firestore.util.Function;
import java.util.ArrayList;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ol0 implements Callable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f12759a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f12760b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f12761c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f12762d;

    public /* synthetic */ ol0(Object obj, Object obj2, Object obj3, int i) {
        this.f12759a = i;
        this.f12760b = obj;
        this.f12761c = obj2;
        this.f12762d = obj3;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        int i = this.f12759a;
        Object obj = this.f12762d;
        Object obj2 = this.f12761c;
        Object obj3 = this.f12760b;
        switch (i) {
            case 0:
                return ((pl0) obj3).f13519a.submit(new RunnableC2780s6(25, (Callable) obj2, (r55) obj));
            case 1:
                return ((FirebaseFirestore) obj3).lambda$runTransaction$1((Transaction.Function) obj2, (com.google.firebase.firestore.core.Transaction) obj);
            case 2:
                return ((FirestoreClient) obj3).lambda$transaction$13((TransactionOptions) obj2, (Function) obj);
            default:
                String str = (String) obj;
                WorkDatabase workDatabase = ((lg3) obj3).f9902e;
                ((ArrayList) obj2).addAll(workDatabase.mo1178u().m11132w(str));
                return workDatabase.mo1177t().m10526h(str);
        }
    }
}
