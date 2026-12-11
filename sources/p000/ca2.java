package p000;

import com.google.firebase.firestore.local.LocalStore;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ca2 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f2139a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ LocalStore f2140b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ List f2141c;

    public /* synthetic */ ca2(LocalStore localStore, List list, int i) {
        this.f2139a = i;
        this.f2140b = localStore;
        this.f2141c = list;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f2139a;
        List list = this.f2141c;
        LocalStore localStore = this.f2140b;
        switch (i) {
            case 0:
                localStore.lambda$notifyLocalViewChanges$7(list);
                break;
            default:
                localStore.lambda$configureFieldIndexes$15(list);
                break;
        }
    }
}
