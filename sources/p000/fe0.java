package p000;

import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class fe0 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f4966a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Bundle f4967b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ ke0 f4968c;

    public /* synthetic */ fe0(ke0 ke0Var, Bundle bundle, int i) {
        this.f4966a = i;
        this.f4968c = ke0Var;
        this.f4967b = bundle;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f4966a;
        Bundle bundle = this.f4967b;
        ke0 ke0Var = this.f4968c;
        switch (i) {
            case 0:
                ke0Var.f9135b.onUnminimized(bundle);
                break;
            case 1:
                ke0Var.f9135b.onMessageChannelReady(bundle);
                break;
            case 2:
                ke0Var.f9135b.onWarmupCompleted(bundle);
                break;
            default:
                ke0Var.f9135b.onMinimized(bundle);
                break;
        }
    }
}
