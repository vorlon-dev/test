package p000;

import android.view.View;
import android.view.Window;
import androidx.media3.common.C0104C;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public class gw4 extends pd6 {

    /* JADX INFO: renamed from: k */
    public final Window f6218k;

    public gw4(Window window) {
        this.f6218k = window;
    }

    @Override // p000.pd6
    /* JADX INFO: renamed from: P */
    public final void mo4344P(boolean z) {
        Window window = this.f6218k;
        if (!z) {
            View decorView = window.getDecorView();
            decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() & (-8193));
        } else {
            window.clearFlags(C0104C.BUFFER_FLAG_NOT_DEPENDED_ON);
            window.addFlags(Integer.MIN_VALUE);
            View decorView2 = window.getDecorView();
            decorView2.setSystemUiVisibility(decorView2.getSystemUiVisibility() | 8192);
        }
    }
}
