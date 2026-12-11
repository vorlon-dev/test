package p000;

import android.view.View;
import android.view.WindowInsets;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public class aw4 extends zv4 {

    /* JADX INFO: renamed from: w */
    public static final fw4 f1168w = fw4.m3969c(WindowInsets.CONSUMED, null);

    public aw4(fw4 fw4Var, WindowInsets windowInsets) {
        super(fw4Var, windowInsets);
    }

    @Override // p000.yv4, p000.uv4
    /* JADX INFO: renamed from: F */
    public jx1 mo1281F(int i) {
        return jx1.m6612b(this.f17283c.getInsetsIgnoringVisibility(ew4.m3468a(i)));
    }

    @Override // p000.yv4, p000.uv4, p000.cw4
    /* JADX INFO: renamed from: h */
    public jx1 mo1282h(int i) {
        return jx1.m6612b(this.f17283c.getInsets(ew4.m3468a(i)));
    }

    @Override // p000.yv4, p000.uv4, p000.cw4
    /* JADX INFO: renamed from: s */
    public boolean mo1284s(int i) {
        return this.f17283c.isVisible(ew4.m3468a(i));
    }

    @Override // p000.uv4, p000.cw4
    /* JADX INFO: renamed from: n */
    public void mo1283n(View view) {
    }
}
