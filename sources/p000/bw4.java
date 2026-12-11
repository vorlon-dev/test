package p000;

import android.graphics.Rect;
import android.view.WindowInsets;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class bw4 extends aw4 {
    public bw4(fw4 fw4Var, WindowInsets windowInsets) {
        super(fw4Var, windowInsets);
    }

    @Override // p000.uv4, p000.cw4
    /* JADX INFO: renamed from: e */
    public List<Rect> mo1667e(int i) {
        return this.f17283c.getBoundingRects(ew4.m3468a(i));
    }

    @Override // p000.uv4, p000.cw4
    /* JADX INFO: renamed from: f */
    public List<Rect> mo1668f(int i) {
        return this.f17283c.getBoundingRectsIgnoringVisibility(ew4.m3468a(i));
    }

    @Override // p000.uv4, p000.cw4
    /* JADX INFO: renamed from: o */
    public void mo1669o() {
    }
}
