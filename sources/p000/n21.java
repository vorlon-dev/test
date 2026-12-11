package p000;

import com.google.firebase.firestore.core.FirestoreClient;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class n21 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f10926a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ FirestoreClient f10927b;

    public /* synthetic */ n21(FirestoreClient firestoreClient, int i) {
        this.f10926a = i;
        this.f10927b = firestoreClient;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f10926a;
        FirestoreClient firestoreClient = this.f10927b;
        switch (i) {
            case 0:
                firestoreClient.lambda$deleteAllFieldIndexes$24();
                break;
            case 1:
                firestoreClient.lambda$enableNetwork$5();
                break;
            case 2:
                firestoreClient.lambda$terminate$6();
                break;
            default:
                firestoreClient.lambda$disableNetwork$4();
                break;
        }
    }
}
