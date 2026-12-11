package p000;

import com.google.firebase.firestore.core.FirestoreClient;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ua3 implements n70 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f16860a;

    public /* synthetic */ ua3(int i) {
        this.f16860a = i;
    }

    @Override // p000.n70
    public final void accept(Object obj) {
        FirestoreClient firestoreClient = (FirestoreClient) obj;
        switch (this.f16860a) {
            case 0:
                firestoreClient.setIndexAutoCreationEnabled(true);
                break;
            case 1:
                firestoreClient.setIndexAutoCreationEnabled(false);
                break;
            default:
                firestoreClient.deleteAllFieldIndexes();
                break;
        }
    }
}
