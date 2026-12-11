package p000;

import com.google.firebase.firestore.DocumentReference;
import com.google.firebase.firestore.ListenerRegistration;
import com.google.firebase.firestore.Query;
import com.google.firebase.firestore.RealtimePipeline;
import com.google.firebase.firestore.core.AsyncEventListener;
import com.google.firebase.firestore.core.FirestoreClient;
import com.google.firebase.firestore.core.QueryListener;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class zn0 implements ListenerRegistration {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f20645a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AsyncEventListener f20646b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ FirestoreClient f20647c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ QueryListener f20648d;

    public /* synthetic */ zn0(AsyncEventListener asyncEventListener, FirestoreClient firestoreClient, QueryListener queryListener, int i) {
        this.f20645a = i;
        this.f20646b = asyncEventListener;
        this.f20647c = firestoreClient;
        this.f20648d = queryListener;
    }

    @Override // com.google.firebase.firestore.ListenerRegistration
    public final void remove() {
        int i = this.f20645a;
        QueryListener queryListener = this.f20648d;
        FirestoreClient firestoreClient = this.f20647c;
        AsyncEventListener asyncEventListener = this.f20646b;
        switch (i) {
            case 0:
                DocumentReference.lambda$addSnapshotListenerInternal$7(asyncEventListener, firestoreClient, queryListener);
                break;
            case 1:
                Query.lambda$addSnapshotListenerInternal$4(asyncEventListener, firestoreClient, queryListener);
                break;
            default:
                RealtimePipeline.addSnapshotListener$lambda$3$lambda$2(asyncEventListener, firestoreClient, queryListener);
                break;
        }
    }
}
