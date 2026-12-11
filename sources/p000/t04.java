package p000;

import android.graphics.Matrix;
import android.graphics.Path;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class t04 extends u04 {

    /* JADX INFO: renamed from: b */
    public float f15787b;

    /* JADX INFO: renamed from: c */
    public float f15788c;

    @Override // p000.u04
    /* JADX INFO: renamed from: a */
    public final void mo9710a(Matrix matrix, Path path) {
        Matrix matrix2 = this.f16656a;
        matrix.invert(matrix2);
        path.transform(matrix2);
        path.lineTo(this.f15787b, this.f15788c);
        path.transform(matrix);
    }
}
