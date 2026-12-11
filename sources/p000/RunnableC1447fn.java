package p000;

import androidx.media3.common.util.BackgroundThreadStateHandler;

/* JADX INFO: renamed from: fn */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC1447fn implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f5142a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ BackgroundThreadStateHandler f5143b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f5144c;

    public /* synthetic */ RunnableC1447fn(BackgroundThreadStateHandler backgroundThreadStateHandler, Object obj, int i) {
        this.f5142a = i;
        this.f5143b = backgroundThreadStateHandler;
        this.f5144c = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f5142a;
        Object obj = this.f5144c;
        BackgroundThreadStateHandler backgroundThreadStateHandler = this.f5143b;
        switch (i) {
            case 0:
                backgroundThreadStateHandler.lambda$setStateInBackground$2(obj);
                break;
            default:
                backgroundThreadStateHandler.lambda$updateStateAsync$0(obj);
                break;
        }
    }
}
