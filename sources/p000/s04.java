package p000;

import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class s04 extends u04 {

    /* JADX INFO: renamed from: h */
    public static final RectF f15110h = new RectF();

    /* JADX INFO: renamed from: b */
    public final float f15111b;

    /* JADX INFO: renamed from: c */
    public final float f15112c;

    /* JADX INFO: renamed from: d */
    public final float f15113d;

    /* JADX INFO: renamed from: e */
    public final float f15114e;

    /* JADX INFO: renamed from: f */
    public float f15115f;

    /* JADX INFO: renamed from: g */
    public float f15116g;

    public s04(float f, float f2, float f3, float f4) {
        this.f15111b = f;
        this.f15112c = f2;
        this.f15113d = f3;
        this.f15114e = f4;
    }

    @Override // p000.u04
    /* JADX INFO: renamed from: a */
    public final void mo9710a(Matrix matrix, Path path) {
        Matrix matrix2 = this.f16656a;
        matrix.invert(matrix2);
        path.transform(matrix2);
        float f = this.f15113d;
        float f2 = this.f15114e;
        RectF rectF = f15110h;
        rectF.set(this.f15111b, this.f15112c, f, f2);
        path.arcTo(rectF, this.f15115f, this.f15116g, false);
        path.transform(matrix);
    }
}
