package p000;

import android.view.View;
import android.view.WindowInsets;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public class yv4 extends xv4 {

    /* JADX INFO: renamed from: v */
    public static final fw4 f20048v = fw4.m3969c(WindowInsets.CONSUMED, null);

    public yv4(fw4 fw4Var, WindowInsets windowInsets) {
        super(fw4Var, windowInsets);
    }

    @Override // p000.uv4
    /* JADX INFO: renamed from: F */
    public jx1 mo1281F(int i) {
        return jx1.m6612b(this.f17283c.getInsetsIgnoringVisibility(dw4.m3227a(i)));
    }

    @Override // p000.uv4, p000.cw4
    /* JADX INFO: renamed from: h */
    public jx1 mo1282h(int i) {
        return jx1.m6612b(this.f17283c.getInsets(dw4.m3227a(i)));
    }

    @Override // p000.uv4, p000.cw4
    /* JADX INFO: renamed from: s */
    public boolean mo1284s(int i) {
        return this.f17283c.isVisible(dw4.m3227a(i));
    }

    @Override // p000.uv4, p000.cw4
    /* JADX INFO: renamed from: d */
    public final void mo2807d(View view) {
    }
}
