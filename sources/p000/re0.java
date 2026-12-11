package p000;

import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class re0 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f14709a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ zr0 f14710b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ boolean f14711c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Bundle f14712d;

    public /* synthetic */ re0(zr0 zr0Var, boolean z, Bundle bundle, int i) {
        this.f14709a = i;
        this.f14710b = zr0Var;
        this.f14711c = z;
        this.f14712d = bundle;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f14709a;
        Bundle bundle = this.f14712d;
        boolean z = this.f14711c;
        zr0 zr0Var = this.f14710b;
        switch (i) {
            case 0:
                zr0Var.onSessionEnded(z, bundle);
                break;
            default:
                zr0Var.onVerticalScrollEvent(z, bundle);
                break;
        }
    }
}
