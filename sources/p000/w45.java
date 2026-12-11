package p000;

import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class w45 implements ee1, fe1 {

    /* JADX INFO: renamed from: a */
    public final C2826t9 f18060a;

    /* JADX INFO: renamed from: b */
    public final boolean f18061b;

    /* JADX INFO: renamed from: c */
    public h35 f18062c;

    public w45(C2826t9 c2826t9, boolean z) {
        this.f18060a = c2826t9;
        this.f18061b = z;
    }

    @Override // p000.fe1
    /* JADX INFO: renamed from: b */
    public final void mo3602b(n60 n60Var) {
        C2826t9 c2826t9 = this.f18060a;
        boolean z = this.f18061b;
        lh0.m7229l(this.f18062c, "Callbacks must be attached to a ClientConnectionHelper instance before connecting the client.");
        h35 h35Var = this.f18062c;
        h35Var.f6322a.lock();
        try {
            h35Var.f6332v.mo3525q(n60Var, c2826t9, z);
        } finally {
            h35Var.f6322a.unlock();
        }
    }

    @Override // p000.ee1
    /* JADX INFO: renamed from: c */
    public final void mo3371c(int i) {
        lh0.m7229l(this.f18062c, "Callbacks must be attached to a ClientConnectionHelper instance before connecting the client.");
        this.f18062c.mo3371c(i);
    }

    @Override // p000.ee1
    /* JADX INFO: renamed from: u */
    public final void mo3372u(Bundle bundle) {
        lh0.m7229l(this.f18062c, "Callbacks must be attached to a ClientConnectionHelper instance before connecting the client.");
        this.f18062c.mo3372u(bundle);
    }
}
