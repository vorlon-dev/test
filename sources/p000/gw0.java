package p000;

import android.view.View;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class gw0 extends ok4 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f6210a;

    /* JADX INFO: renamed from: b */
    public Object f6211b;

    public /* synthetic */ gw0(Object obj, int i) {
        this.f6210a = i;
        this.f6211b = obj;
    }

    @Override // p000.ok4, p000.mk4
    /* JADX INFO: renamed from: a */
    public void mo4343a(nk4 nk4Var) {
        switch (this.f6210a) {
            case 2:
                sk4 sk4Var = (sk4) this.f6211b;
                if (!sk4Var.f15510N) {
                    sk4Var.m7771F();
                    sk4Var.f15510N = true;
                }
                break;
        }
    }

    @Override // p000.mk4
    /* JADX INFO: renamed from: c */
    public final void mo4340c(nk4 nk4Var) {
        switch (this.f6210a) {
            case 0:
                View view = (View) this.f6211b;
                ft4 ft4Var = bt4.f1727a;
                ft4Var.mo3449U(view, 1.0f);
                ft4Var.getClass();
                nk4Var.m7786w(this);
                break;
            case 1:
                ((nk4) this.f6211b).mo7789z();
                nk4Var.m7786w(this);
                break;
            default:
                sk4 sk4Var = (sk4) this.f6211b;
                int i = sk4Var.f15509M - 1;
                sk4Var.f15509M = i;
                if (i == 0) {
                    sk4Var.f15510N = false;
                    sk4Var.m7781n();
                }
                nk4Var.m7786w(this);
                break;
        }
    }

    public /* synthetic */ gw0() {
        this.f6210a = 2;
    }
}
