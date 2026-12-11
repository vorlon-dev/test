package p000;

import android.view.ViewGroup;

/* JADX INFO: renamed from: oa */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC2598oa implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f11678a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ LayoutInflaterFactory2C3039ya f11679b;

    public /* synthetic */ RunnableC2598oa(LayoutInflaterFactory2C3039ya layoutInflaterFactory2C3039ya, int i) {
        this.f11678a = i;
        this.f11679b = layoutInflaterFactory2C3039ya;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ViewGroup viewGroup;
        int i = this.f11678a;
        LayoutInflaterFactory2C3039ya layoutInflaterFactory2C3039ya = this.f11679b;
        switch (i) {
            case 0:
                if ((layoutInflaterFactory2C3039ya.f19537o0 & 1) != 0) {
                    layoutInflaterFactory2C3039ya.m11565w(0);
                }
                if ((layoutInflaterFactory2C3039ya.f19537o0 & 4096) != 0) {
                    layoutInflaterFactory2C3039ya.m11565w(108);
                }
                layoutInflaterFactory2C3039ya.f19536n0 = false;
                layoutInflaterFactory2C3039ya.f19537o0 = 0;
                break;
            default:
                layoutInflaterFactory2C3039ya.f19508L.showAtLocation(layoutInflaterFactory2C3039ya.f19507K, 55, 0, 0);
                ws4 ws4Var = layoutInflaterFactory2C3039ya.f19510N;
                if (ws4Var != null) {
                    ws4Var.m11086b();
                }
                if (layoutInflaterFactory2C3039ya.f19511O && (viewGroup = layoutInflaterFactory2C3039ya.f19512P) != null && viewGroup.isLaidOut()) {
                    layoutInflaterFactory2C3039ya.f19507K.setAlpha(0.0f);
                    ws4 ws4VarM2768a = cs4.m2768a(layoutInflaterFactory2C3039ya.f19507K);
                    ws4VarM2768a.m11085a(1.0f);
                    layoutInflaterFactory2C3039ya.f19510N = ws4VarM2768a;
                    ws4VarM2768a.m11088d(new C2648pa(this, 0));
                } else {
                    layoutInflaterFactory2C3039ya.f19507K.setAlpha(1.0f);
                    layoutInflaterFactory2C3039ya.f19507K.setVisibility(0);
                }
                break;
        }
    }
}
