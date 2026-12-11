package androidx.media3.exoplayer;

import androidx.media3.common.util.BackgroundThreadStateHandler;

/* JADX INFO: renamed from: androidx.media3.exoplayer.b */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0187b implements BackgroundThreadStateHandler.StateChangeListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f709a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ SuitableOutputChecker.Callback f710b;

    public /* synthetic */ C0187b(SuitableOutputChecker.Callback callback, int i) {
        this.f709a = i;
        this.f710b = callback;
    }

    @Override // androidx.media3.common.util.BackgroundThreadStateHandler.StateChangeListener
    public final void onStateChanged(Object obj, Object obj2) {
        int i = this.f709a;
        Boolean bool = (Boolean) obj;
        Boolean bool2 = (Boolean) obj2;
        SuitableOutputChecker.Callback callback = this.f710b;
        switch (i) {
            case 0:
                DefaultSuitableOutputChecker.ImplApi23.lambda$enable$0(callback, bool, bool2);
                break;
            default:
                DefaultSuitableOutputChecker.ImplApi35.lambda$enable$0(callback, bool, bool2);
                break;
        }
    }
}
