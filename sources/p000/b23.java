package p000;

import androidx.media3.exoplayer.drm.DrmSession;
import androidx.media3.exoplayer.drm.OfflineLicenseHelper;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b23 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f1262a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ OfflineLicenseHelper f1263b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ DrmSession f1264c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ a04 f1265d;

    public /* synthetic */ b23(a04 a04Var, DrmSession drmSession, OfflineLicenseHelper offlineLicenseHelper) {
        this.f1262a = 1;
        this.f1263b = offlineLicenseHelper;
        this.f1264c = drmSession;
        this.f1265d = a04Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f1262a;
        DrmSession drmSession = this.f1264c;
        a04 a04Var = this.f1265d;
        OfflineLicenseHelper offlineLicenseHelper = this.f1263b;
        switch (i) {
            case 0:
                offlineLicenseHelper.lambda$getLicenseDurationRemainingSec$0(a04Var, drmSession);
                break;
            case 1:
                offlineLicenseHelper.lambda$acquireFirstSessionOnHandlerThread$3(drmSession, a04Var);
                break;
            default:
                offlineLicenseHelper.m901xfae744aa(a04Var, drmSession);
                break;
        }
    }

    public /* synthetic */ b23(OfflineLicenseHelper offlineLicenseHelper, a04 a04Var, DrmSession drmSession, int i) {
        this.f1262a = i;
        this.f1263b = offlineLicenseHelper;
        this.f1265d = a04Var;
        this.f1264c = drmSession;
    }
}
