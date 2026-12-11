package p000;

import com.google.firebase.firestore.EventListener;
import com.google.firebase.firestore.core.FirestoreClient;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class o21 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f11544a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ FirestoreClient f11545b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ EventListener f11546c;

    public /* synthetic */ o21(FirestoreClient firestoreClient, EventListener eventListener, int i) {
        this.f11544a = i;
        this.f11545b = firestoreClient;
        this.f11546c = eventListener;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f11544a;
        EventListener eventListener = this.f11546c;
        FirestoreClient firestoreClient = this.f11545b;
        switch (i) {
            case 0:
                firestoreClient.lambda$addSnapshotsInSyncListener$19(eventListener);
                break;
            default:
                firestoreClient.lambda$removeSnapshotsInSyncListener$25(eventListener);
                break;
        }
    }
}
