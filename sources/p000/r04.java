package p000;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class r04 extends v04 {

    /* JADX INFO: renamed from: c */
    public final t04 f14501c;

    /* JADX INFO: renamed from: d */
    public final float f14502d;

    /* JADX INFO: renamed from: e */
    public final float f14503e;

    public r04(t04 t04Var, float f, float f2) {
        this.f14501c = t04Var;
        this.f14502d = f;
        this.f14503e = f2;
    }

    @Override // p000.v04
    /* JADX INFO: renamed from: a */
    public final void mo8715a(Matrix matrix, k04 k04Var, int i, Canvas canvas) {
        t04 t04Var = this.f14501c;
        float f = t04Var.f15788c;
        float f2 = this.f14503e;
        float f3 = t04Var.f15787b;
        float f4 = this.f14502d;
        RectF rectF = new RectF(0.0f, 0.0f, (float) Math.hypot(f - f2, f3 - f4), 0.0f);
        Matrix matrix2 = this.f17394a;
        matrix2.set(matrix);
        matrix2.preTranslate(f4, f2);
        matrix2.preRotate(m9434b());
        k04Var.getClass();
        rectF.bottom += i;
        rectF.offset(0.0f, -i);
        int i2 = k04Var.f8832c;
        int[] iArr = k04.f8826i;
        iArr[0] = i2;
        iArr[1] = k04Var.f8831b;
        iArr[2] = k04Var.f8830a;
        Paint paint = (Paint) k04Var.f8835f;
        float f5 = rectF.left;
        paint.setShader(new LinearGradient(f5, rectF.top, f5, rectF.bottom, iArr, k04.f8827j, Shader.TileMode.CLAMP));
        canvas.save();
        canvas.concat(matrix2);
        canvas.drawRect(rectF, paint);
        canvas.restore();
    }

    /* JADX INFO: renamed from: b */
    public final float m9434b() {
        t04 t04Var = this.f14501c;
        return (float) Math.toDegrees(Math.atan((t04Var.f15788c - this.f14503e) / (t04Var.f15787b - this.f14502d)));
    }
}
