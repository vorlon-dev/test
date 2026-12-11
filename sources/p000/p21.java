package p000;

import com.google.firebase.firestore.core.FirestoreClient;
import com.google.firebase.firestore.core.QueryListener;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class p21 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f13089a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ FirestoreClient f13090b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ QueryListener f13091c;

    public /* synthetic */ p21(FirestoreClient firestoreClient, QueryListener queryListener, int i) {
        this.f13089a = i;
        this.f13090b = firestoreClient;
        this.f13091c = queryListener;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f13089a;
        QueryListener queryListener = this.f13091c;
        FirestoreClient firestoreClient = this.f13090b;
        switch (i) {
            case 0:
                firestoreClient.lambda$stopListening$8(queryListener);
                break;
            default:
                firestoreClient.lambda$listen$7(queryListener);
                break;
        }
    }
}
