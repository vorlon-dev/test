package androidx.media3.exoplayer.drm;

import androidx.media3.common.util.Consumer;

/* JADX INFO: renamed from: androidx.media3.exoplayer.drm.b */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0204b implements Consumer {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f733a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f734b;

    public /* synthetic */ C0204b(Object obj, int i) {
        this.f733a = i;
        this.f734b = obj;
    }

    @Override // androidx.media3.common.util.Consumer
    public final void accept(Object obj) {
        int i = this.f733a;
        Object obj2 = this.f734b;
        switch (i) {
            case 0:
                ((DrmSessionEventListener.EventDispatcher) obj).drmKeysLoaded((KeyRequestInfo) obj2);
                break;
            default:
                DefaultDrmSession.lambda$onError$2((Exception) obj2, (DrmSessionEventListener.EventDispatcher) obj);
                break;
        }
    }
}
