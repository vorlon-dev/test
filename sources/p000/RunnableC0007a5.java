package p000;

import androidx.appcompat.widget.ActionBarOverlayLayout;

/* JADX INFO: renamed from: a5 */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC0007a5 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f85a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ActionBarOverlayLayout f86b;

    public /* synthetic */ RunnableC0007a5(ActionBarOverlayLayout actionBarOverlayLayout, int i) {
        this.f85a = i;
        this.f86b = actionBarOverlayLayout;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f85a;
        ActionBarOverlayLayout actionBarOverlayLayout = this.f86b;
        switch (i) {
            case 0:
                actionBarOverlayLayout.m450b();
                actionBarOverlayLayout.f528L = actionBarOverlayLayout.f537d.animate().translationY(0.0f).setListener(actionBarOverlayLayout.f529M);
                break;
            default:
                actionBarOverlayLayout.m450b();
                actionBarOverlayLayout.f528L = actionBarOverlayLayout.f537d.animate().translationY(-actionBarOverlayLayout.f537d.getHeight()).setListener(actionBarOverlayLayout.f529M);
                break;
        }
    }
}
