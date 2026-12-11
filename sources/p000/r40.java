package p000;

import android.view.View;
import android.view.Window;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class r40 implements c72 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f14561a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f14562b;

    public /* synthetic */ r40(Object obj, int i) {
        this.f14561a = i;
        this.f14562b = obj;
    }

    @Override // p000.c72
    /* JADX INFO: renamed from: z */
    public final void mo128z(f72 f72Var, u62 u62Var) {
        Window window;
        View viewPeekDecorView;
        int i = this.f14561a;
        Object obj = this.f14562b;
        switch (i) {
            case 0:
                d50 d50Var = (d50) obj;
                if (u62Var == u62.ON_STOP && (window = d50Var.getWindow()) != null && (viewPeekDecorView = window.peekDecorView()) != null) {
                    viewPeekDecorView.cancelPendingInputEvents();
                    break;
                }
                break;
            case 1:
                d50.m2903f((d50) obj, f72Var, u62Var);
                break;
            default:
                ot3 ot3Var = (ot3) obj;
                if (u62Var == u62.ON_START) {
                    ot3Var.f12910h = true;
                } else if (u62Var == u62.ON_STOP) {
                    ot3Var.f12910h = false;
                }
                break;
        }
    }
}
