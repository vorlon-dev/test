package p000;

import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.firestore.DocumentReference;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.EventListener;
import com.google.firebase.firestore.FirebaseFirestoreException;
import com.google.firebase.firestore.Query;
import com.google.firebase.firestore.QuerySnapshot;
import com.google.firebase.firestore.RealtimePipeline;
import com.google.firebase.firestore.Source;
import com.google.firebase.firestore.core.ViewSnapshot;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class yn0 implements EventListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f19879a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f19880b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f19881c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f19882d;

    public /* synthetic */ yn0(Object obj, Object obj2, Object obj3, int i) {
        this.f19879a = i;
        this.f19880b = obj;
        this.f19881c = obj2;
        this.f19882d = obj3;
    }

    @Override // com.google.firebase.firestore.EventListener
    public final void onEvent(Object obj, FirebaseFirestoreException firebaseFirestoreException) {
        int i = this.f19879a;
        Object obj2 = this.f19882d;
        Object obj3 = this.f19881c;
        Object obj4 = this.f19880b;
        switch (i) {
            case 0:
                DocumentReference.lambda$getViaSnapshotListener$5((TaskCompletionSource) obj4, (TaskCompletionSource) obj3, (Source) obj2, (DocumentSnapshot) obj, firebaseFirestoreException);
                break;
            case 1:
                Query.lambda$getViaSnapshotListener$2((TaskCompletionSource) obj4, (TaskCompletionSource) obj3, (Source) obj2, (QuerySnapshot) obj, firebaseFirestoreException);
                break;
            default:
                RealtimePipeline.addSnapshotListener$lambda$1((EventListener) obj4, (RealtimePipeline) obj3, (RealtimePipeline.ListenOptions) obj2, (ViewSnapshot) obj, firebaseFirestoreException);
                break;
        }
    }
}
