package p000;

import com.google.firebase.firestore.local.LocalStore;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class aa2 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f175a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ LocalStore f176b;

    public /* synthetic */ aa2(LocalStore localStore, int i) {
        this.f175a = i;
        this.f176b = localStore;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f175a;
        LocalStore localStore = this.f176b;
        switch (i) {
            case 0:
                localStore.lambda$startIndexManager$0();
                break;
            case 1:
                localStore.lambda$startMutationQueue$1();
                break;
            default:
                localStore.lambda$deleteAllFieldIndexes$16();
                break;
        }
    }
}
