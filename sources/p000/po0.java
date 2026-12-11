package p000;

import androidx.media3.exoplayer.drm.DrmSessionEventListener;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class po0 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f13554a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ DrmSessionEventListener.EventDispatcher f13555b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ DrmSessionEventListener f13556c;

    public /* synthetic */ po0(DrmSessionEventListener.EventDispatcher eventDispatcher, DrmSessionEventListener drmSessionEventListener, int i) {
        this.f13554a = i;
        this.f13555b = eventDispatcher;
        this.f13556c = drmSessionEventListener;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f13554a;
        DrmSessionEventListener drmSessionEventListener = this.f13556c;
        DrmSessionEventListener.EventDispatcher eventDispatcher = this.f13555b;
        switch (i) {
            case 0:
                eventDispatcher.lambda$drmKeysRemoved$4(drmSessionEventListener);
                break;
            case 1:
                eventDispatcher.lambda$drmKeysRestored$3(drmSessionEventListener);
                break;
            default:
                eventDispatcher.lambda$drmSessionReleased$5(drmSessionEventListener);
                break;
        }
    }
}
