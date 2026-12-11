package p000;

import android.graphics.Matrix;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class gt4 extends ft4 {
    @Override // p000.et4
    /* JADX INFO: renamed from: T */
    public final float mo3448T(View view) {
        return view.getTransitionAlpha();
    }

    @Override // p000.et4
    /* JADX INFO: renamed from: U */
    public final void mo3449U(View view, float f) {
        view.setTransitionAlpha(f);
    }

    @Override // p000.ft4
    /* JADX INFO: renamed from: V */
    public final void mo3884V(View view, int i, int i2, int i3, int i4) {
        view.setLeftTopRightBottom(i, i2, i3, i4);
    }

    @Override // p000.ft4
    /* JADX INFO: renamed from: W */
    public final void mo3885W(View view, int i) {
        view.setTransitionVisibility(i);
    }

    @Override // p000.ft4
    /* JADX INFO: renamed from: X */
    public final void mo3886X(View view, Matrix matrix) {
        view.transformMatrixToGlobal(matrix);
    }

    @Override // p000.ft4
    /* JADX INFO: renamed from: Y */
    public final void mo3887Y(ViewGroup viewGroup, Matrix matrix) {
        viewGroup.transformMatrixToLocal(matrix);
    }
}
