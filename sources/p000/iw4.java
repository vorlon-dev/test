package p000;

import android.view.View;
import android.view.Window;
import android.view.WindowInsetsController;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public class iw4 extends pd6 {

    /* JADX INFO: renamed from: k */
    public final WindowInsetsController f7577k;

    /* JADX INFO: renamed from: l */
    public final Window f7578l;

    public iw4(Window window) {
        this.f7577k = window.getInsetsController();
        this.f7578l = window;
    }

    @Override // p000.pd6
    /* JADX INFO: renamed from: O */
    public void mo4731O(boolean z) {
        m5791i0(16, 16, z);
    }

    @Override // p000.pd6
    /* JADX INFO: renamed from: P */
    public void mo4344P(boolean z) {
        m5791i0(8192, 8, z);
    }

    /* JADX INFO: renamed from: i0 */
    public final void m5791i0(int i, int i2, boolean z) {
        Window window = this.f7578l;
        if (window == null) {
            WindowInsetsController windowInsetsController = this.f7577k;
            if (z) {
                windowInsetsController.setSystemBarsAppearance(i2, i2);
                return;
            } else {
                windowInsetsController.setSystemBarsAppearance(0, i2);
                return;
            }
        }
        if (z) {
            View decorView = window.getDecorView();
            decorView.setSystemUiVisibility(i | decorView.getSystemUiVisibility());
        } else {
            View decorView2 = window.getDecorView();
            decorView2.setSystemUiVisibility((~i) & decorView2.getSystemUiVisibility());
        }
    }
}
