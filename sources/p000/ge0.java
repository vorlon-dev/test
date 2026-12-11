package p000;

import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class ge0 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f5816a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f5817b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Bundle f5818c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ ke0 f5819d;

    public /* synthetic */ ge0(ke0 ke0Var, String str, Bundle bundle, int i) {
        this.f5816a = i;
        this.f5819d = ke0Var;
        this.f5817b = str;
        this.f5818c = bundle;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f5816a;
        Bundle bundle = this.f5818c;
        String str = this.f5817b;
        ke0 ke0Var = this.f5819d;
        switch (i) {
            case 0:
                ke0Var.f9135b.extraCallback(str, bundle);
                break;
            default:
                ke0Var.f9135b.onPostMessage(str, bundle);
                break;
        }
    }
}
