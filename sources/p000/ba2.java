package p000;

import androidx.media3.common.Format;
import androidx.media3.exoplayer.drm.OfflineLicenseHelper;
import com.google.firebase.firestore.bundle.NamedQuery;
import com.google.firebase.firestore.local.LocalStore;
import com.google.firebase.firestore.local.TargetData;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ba2 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f1402a = 1;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f1403b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f1404c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f1405d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Object f1406e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ Object f1407f;

    public /* synthetic */ ba2(OfflineLicenseHelper offlineLicenseHelper, int i, byte[] bArr, a04 a04Var, Format format) {
        this.f1404c = offlineLicenseHelper;
        this.f1403b = i;
        this.f1405d = bArr;
        this.f1406e = a04Var;
        this.f1407f = format;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f1402a;
        Object obj = this.f1407f;
        Object obj2 = this.f1406e;
        Object obj3 = this.f1405d;
        int i2 = this.f1403b;
        Object obj4 = this.f1404c;
        switch (i) {
            case 0:
                ((LocalStore) obj4).lambda$saveNamedQuery$12((NamedQuery) obj3, (TargetData) obj2, i2, (bs1) obj);
                break;
            default:
                ((OfflineLicenseHelper) obj4).lambda$acquireFirstSessionOnHandlerThread$2(i2, (byte[]) obj3, (a04) obj2, (Format) obj);
                break;
        }
    }

    public /* synthetic */ ba2(LocalStore localStore, NamedQuery namedQuery, TargetData targetData, int i, bs1 bs1Var) {
        this.f1404c = localStore;
        this.f1405d = namedQuery;
        this.f1406e = targetData;
        this.f1403b = i;
        this.f1407f = bs1Var;
    }
}
